<template>
  <div class="app-container">
    <el-card>
      <div slot="header"><span>银行流水上传</span></div>

      <!-- 选择银行 -->
      <el-form :inline="true" style="margin-bottom: 20px;">
        <el-form-item label="选择银行">
          <el-select v-model="selectedBankId" placeholder="请选择银行" style="width: 250px;">
            <el-option v-for="bank in bankList" :key="bank.id" :label="bank.bankName" :value="bank.id" />
          </el-select>
        </el-form-item>
      </el-form>

      <!-- 上传区域 -->
      <el-upload
        class="upload-demo"
        drag
        :action="''"
        :http-request="handleUpload"
        :before-upload="beforeUpload"
        :show-file-list="true"
        :limit="1"
        :disabled="!selectedBankId"
        accept=".xlsx,.xls"
      >
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">
          <span v-if="selectedBankId">将文件拖到此处，或<em>点击上传</em></span>
          <span v-else style="color: #909399;">请先选择银行</span>
        </div>
        <div class="el-upload__tip" slot="tip">只能上传 xlsx/xls 文件，且不超过 50MB</div>
      </el-upload>

      <!-- 进度条 -->
      <div v-if="taskInfo && taskInfo.status !== 'completed' && taskInfo.status !== 'failed'" style="margin-top: 20px; padding: 15px; background: #f0f9ff; border-radius: 4px; border: 1px solid #b3d8ff;">
        <p><strong>处理进度：</strong></p>
        <el-progress :percentage="taskInfo.progress" :status="taskInfo.status === 'processing' ? 'success' : ''"></el-progress>
        <p style="margin-top: 10px; color: #909399;">{{ statusText }}</p>
      </div>

      <!-- 结果 -->
      <div v-if="taskResult" style="margin-top: 20px; padding: 15px; background: #f5f7fa; border-radius: 4px; border: 1px solid #dcdfe6;">
        <p><strong>上传结果：</strong></p>
        <p>总共解析：{{ taskResult.totalCount }} 条</p>
        <p>成功入库：{{ taskResult.insertCount }} 条</p>
      </div>
    </el-card>

    <!-- 上传历史 -->
    <el-card style="margin-top: 20px;">
      <div slot="header">
        <span>上传历史</span>
        <el-button style="float: right; padding: 3px 0;" type="text" icon="el-icon-refresh" @click="loadHistory">刷新</el-button>
      </div>
      <el-table v-loading="historyLoading" :data="historyList" border>
        <el-table-column label="银行" prop="bankName" width="150" />
        <el-table-column label="文件名" prop="fileName" min-width="200" show-overflow-tooltip />
        <el-table-column label="状态" prop="status" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="statusTagType(scope.row.status)" size="small">{{ statusLabel(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="解析条数" prop="totalCount" width="100" align="right" />
        <el-table-column label="入库条数" prop="insertCount" width="100" align="right" />
        <el-table-column label="上传时间" prop="createTime" width="170" />
        <el-table-column label="错误信息" prop="errorMsg" min-width="150" show-overflow-tooltip />
        <el-table-column label="操作" width="80" align="center">
          <template slot-scope="scope">
            <el-button type="text" size="small" style="color: #F56C6C;" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
import { selectBankList } from '@/api/fund/bankInfo'
import { uploadBankStatement, getTaskProgress, getUploadHistory, deleteUploadRecord } from '@/api/fund/bankTransaction'

export default {
  name: 'BankUpload',
  data() {
    return {
      bankList: [],
      selectedBankId: null,
      taskId: null,
      taskInfo: null,
      taskResult: null,
      timer: null,
      historyList: [],
      historyLoading: false
    }
  },
  computed: {
    statusText() {
      if (!this.taskInfo) return ''
      const map = { pending: '等待处理...', processing: '正在处理中...', completed: '处理完成', failed: '处理失败' }
      return map[this.taskInfo.status] || '未知状态'
    }
  },
  created() {
    this.loadBankList()
    this.loadHistory()
  },
  beforeDestroy() {
    if (this.timer) clearInterval(this.timer)
  },
  methods: {
    loadBankList() {
      selectBankList().then(res => {
        this.bankList = res.data
      })
    },
    loadHistory() {
      this.historyLoading = true
      getUploadHistory().then(res => {
        this.historyList = res.data || []
        this.historyLoading = false
      }).catch(() => { this.historyLoading = false })
    },
    beforeUpload(file) {
      const isExcel = file.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' ||
        file.type === 'application/vnd.ms-excel'
      const isLt50M = file.size / 1024 / 1024 < 50
      if (!isExcel) {
        this.$message.error('只能上传 Excel 文件!')
        return false
      }
      if (!isLt50M) {
        this.$message.error('文件大小不能超过 50MB!')
        return false
      }
      return true
    },
    handleUpload(params) {
      if (!this.selectedBankId) {
        this.$message.warning('请先选择银行')
        return
      }

      const loading = this.$loading({ lock: true, text: '正在上传文件...', background: 'rgba(0, 0, 0, 0.7)' })

      uploadBankStatement(params.file, this.selectedBankId).then(response => {
        loading.close()
        if (response.code !== 200) {
          this.$message.error(response.msg)
          return
        }
        this.$message.success('文件上传成功，正在处理中...')
        this.taskId = response.data.taskId
        this.taskResult = null
        this.startPolling(this.taskId)
      }).catch(() => {
        loading.close()
        this.$message.error('上传失败')
      })
    },
    startPolling(taskId) {
      if (this.timer) clearInterval(this.timer)
      this.queryProgress(taskId)
      this.timer = setInterval(() => { this.queryProgress(taskId) }, 2000)
    },
    queryProgress(taskId) {
      getTaskProgress(taskId).then(response => {
        const task = response.data
        this.taskInfo = task
        if (task.status === 'completed' || task.status === 'failed') {
          clearInterval(this.timer)
          this.timer = null
          if (task.status === 'completed') {
            this.$message.success('银行流水处理完成！')
            this.taskResult = { totalCount: task.totalCount, insertCount: task.insertCount }
          } else {
            this.$message.error('处理失败：' + task.errorMsg)
          }
          this.loadHistory()
        }
      })
    },
    statusTagType(status) {
      const map = { completed: 'success', failed: 'danger', processing: '', pending: 'info' }
      return map[status] || 'info'
    },
    statusLabel(status) {
      const map = { completed: '完成', failed: '失败', processing: '处理中', pending: '等待中' }
      return map[status] || status
    },
    handleDelete(row) {
      this.$confirm('删除后将同时清除该批次的所有流水数据，是否继续？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteUploadRecord(row.taskId).then(() => {
          this.$message.success('删除成功')
          this.loadHistory()
        })
      }).catch(() => {})
    }
  }
}
</script>
