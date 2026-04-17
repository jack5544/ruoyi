<template>
  <div class="app-container">
    <el-row :gutter="20">
      <!-- Traveloka 平台：票款利润表上传 -->
      <el-col :span="12">
        <el-card class="upload-card">
          <div slot="header" class="clearfix">
            <span>Traveloka｜票款利润表上传</span>
          </div>
          <el-upload
            class="upload-demo"
            drag
            :action="uploadAction"
            :http-request="handleTicketProfitUpload"
            :before-upload="beforeUpload"
            :on-success="handleTicketProfitSuccess"
            :on-error="handleUploadError"
            :show-file-list="true"
            :limit="1"
            accept=".xlsx,.xls"
          >
            <i class="el-icon-upload"></i>
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div class="el-upload__tip" slot="tip">Traveloka 模板｜只能上传 xlsx/xls 文件，且不超过 50MB</div>
          </el-upload>

          <!-- 进度条显示 -->
          <div v-if="ticketProfitTask && ticketProfitTask.status !== 'completed' && ticketProfitTask.status !== 'failed'" class="upload-progress">
            <el-divider></el-divider>
            <p><strong>处理进度：</strong></p>
            <el-progress :percentage="ticketProfitTask.progress" :status="ticketProfitTask.status === 'processing' ? 'success' : ''"></el-progress>
            <p style="margin-top: 10px; color: #909399;">{{ getStatusText(ticketProfitTask.status) }}</p>
          </div>

          <!-- 结果显示 -->
          <div v-if="ticketProfitResult" class="upload-result">
            <el-divider></el-divider>
            <p><strong>上传结果：</strong></p>
            <p>总共上传：{{ ticketProfitResult.totalCount }} 条</p>
            <p>成功入库：{{ ticketProfitResult.insertCount }} 条</p>
            <p>清洗删除：{{ ticketProfitResult.cleanCount }} 条</p>
            <p>最终保留：{{ ticketProfitResult.finalCount }} 条</p>
          </div>
        </el-card>
      </el-col>

      <!-- Traveloka 平台：改签利润表上传 -->
      <el-col :span="12">
        <el-card class="upload-card">
          <div slot="header" class="clearfix">
            <span>Traveloka｜改签利润表上传</span>
          </div>
          <el-upload
            class="upload-demo"
            drag
            :action="uploadAction"
            :http-request="handleFlightChangeUpload"
            :before-upload="beforeUpload"
            :on-success="handleFlightChangeSuccess"
            :on-error="handleUploadError"
            :show-file-list="true"
            :limit="1"
            accept=".xlsx,.xls"
          >
            <i class="el-icon-upload"></i>
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div class="el-upload__tip" slot="tip">Traveloka 模板｜只能上传 xlsx/xls 文件，且不超过 50MB</div>
          </el-upload>

          <!-- 进度条显示 -->
          <div v-if="flightChangeTask && flightChangeTask.status !== 'completed' && flightChangeTask.status !== 'failed'" class="upload-progress">
            <el-divider></el-divider>
            <p><strong>处理进度：</strong></p>
            <el-progress :percentage="flightChangeTask.progress" :status="flightChangeTask.status === 'processing' ? 'success' : ''"></el-progress>
            <p style="margin-top: 10px; color: #909399;">{{ getStatusText(flightChangeTask.status) }}</p>
          </div>

          <!-- 结果显示 -->
          <div v-if="flightChangeResult" class="upload-result">
            <el-divider></el-divider>
            <p><strong>上传结果：</strong></p>
            <p>总共上传：{{ flightChangeResult.totalCount }} 条</p>
            <p>成功入库：{{ flightChangeResult.insertCount }} 条</p>
            <p>清洗删除：{{ flightChangeResult.cleanCount }} 条</p>
            <p>最终保留：{{ flightChangeResult.finalCount }} 条</p>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- Traveloka 平台：辅营利润表上传 -->
      <el-col :span="12">
        <el-card class="upload-card">
          <div slot="header" class="clearfix">
            <span>Traveloka｜辅营利润表上传</span>
          </div>
          <el-upload
            class="upload-demo"
            drag
            :action="uploadAction"
            :http-request="handleExtraProfitUpload"
            :before-upload="beforeUpload"
            :on-success="handleExtraProfitSuccess"
            :on-error="handleUploadError"
            :show-file-list="true"
            :limit="1"
            accept=".xlsx,.xls"
          >
            <i class="el-icon-upload"></i>
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div class="el-upload__tip" slot="tip">Traveloka 模板｜只能上传 xlsx/xls 文件，且不超过 50MB</div>
          </el-upload>

          <!-- 进度条显示 -->
          <div v-if="extraProfitTask && extraProfitTask.status !== 'completed' && extraProfitTask.status !== 'failed'" class="upload-progress">
            <el-divider></el-divider>
            <p><strong>处理进度：</strong></p>
            <el-progress :percentage="extraProfitTask.progress" :status="extraProfitTask.status === 'processing' ? 'success' : ''"></el-progress>
            <p style="margin-top: 10px; color: #909399;">{{ getStatusText(extraProfitTask.status) }}</p>
          </div>

          <!-- 结果显示 -->
          <div v-if="extraProfitResult" class="upload-result">
            <el-divider></el-divider>
            <p><strong>上传结果：</strong></p>
            <p>总共上传：{{ extraProfitResult.totalCount }} 条</p>
            <p>成功入库：{{ extraProfitResult.insertCount }} 条</p>
            <p>清洗删除：{{ extraProfitResult.cleanCount }} 条</p>
            <p>最终保留：{{ extraProfitResult.finalCount }} 条</p>
          </div>
        </el-card>
      </el-col>

      <!-- Traveloka 平台：账单表上传 -->
      <el-col :span="12">
        <el-card class="upload-card">
          <div slot="header" class="clearfix">
            <span>Traveloka｜账单表上传</span>
          </div>
          <el-upload
            class="upload-demo"
            drag
            :action="uploadAction"
            :http-request="handleBillsUpload"
            :before-upload="beforeUpload"
            :on-success="handleBillsSuccess"
            :on-error="handleUploadError"
            :show-file-list="true"
            :limit="1"
            accept=".xlsx,.xls"
          >
            <i class="el-icon-upload"></i>
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div class="el-upload__tip" slot="tip">Traveloka 模板｜只能上传 xlsx/xls 文件，且不超过 50MB</div>
          </el-upload>

          <!-- 进度条显示 -->
          <div v-if="billsTask && billsTask.status !== 'completed' && billsTask.status !== 'failed'" class="upload-progress">
            <el-divider></el-divider>
            <p><strong>处理进度：</strong></p>
            <el-progress :percentage="billsTask.progress" :status="billsTask.status === 'processing' ? 'success' : ''"></el-progress>
            <p style="margin-top: 10px; color: #909399;">{{ getStatusText(billsTask.status) }}</p>
          </div>

          <!-- 结果显示 -->
          <div v-if="billsResult" class="upload-result">
            <el-divider></el-divider>
            <p><strong>上传结果：</strong></p>
            <p>总共上传：{{ billsResult.totalCount }} 条</p>
            <p>成功入库：{{ billsResult.insertCount }} 条</p>
            <p>一进一出订单：{{ billsResult.inOutCount }} 条</p>
            <p>删除零金额订单：{{ billsResult.deleteCount }} 条</p>

          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 报表查询按钮 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="24">
        <el-card>
          <div slot="header" class="clearfix">
            <span>Traveloka｜报表查询</span>
          </div>
          <el-button type="primary" icon="el-icon-download" @click="handleInOutReport">下载一进一出报表</el-button>
          <el-button type="success" icon="el-icon-download" @click="handleMultiPRReport" style="margin-left: 10px;">下载多P多R报表</el-button>
          <el-button type="info" icon="el-icon-download" @click="handleAllBillsReport" style="margin-left: 10px;">下载全部账单</el-button>
          <!-- 新增：对账报表按钮 -->
          <el-divider></el-divider>
          <div style="margin-top: 15px;">
            <div slot="header" class="clearfix">
              <span>Traveloka｜对账报表</span>
            </div>

            <!-- 票款利润表 -->
            <el-button type="primary" icon="el-icon-download" @click="handleTicketProfitMatched">票款匹配成功</el-button>
            <el-button type="warning" icon="el-icon-download" @click="handleTicketProfitUnmatched" style="margin-left: 10px;">票款匹配失败</el-button>

            <!-- 辅营利润表 -->
            <el-button type="primary" icon="el-icon-download" @click="handleExtraProfitMatched" style="margin-left: 10px;">辅营匹配成功</el-button>
            <el-button type="warning" icon="el-icon-download" @click="handleExtraProfitUnmatched" style="margin-left: 10px;">辅营匹配失败</el-button>

            <!-- 改签利润表 -->
            <el-button type="primary" icon="el-icon-download" @click="handleFlightChangeMatched" style="margin-left: 10px;">改签匹配成功</el-button>
            <el-button type="warning" icon="el-icon-download" @click="handleFlightChangeUnmatched" style="margin-left: 10px;">改签匹配失败</el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import {
  uploadTicketProfit,
  uploadFlightChange,
  uploadExtraProfit,
  uploadBills,
  downloadMultiPRReport,
  downloadInOutReport,
  getTaskProgress,
  downloadAllBills,
  downloadTicketProfitMatched,
  downloadTicketProfitUnmatched,
  downloadExtraProfitMatched,
  downloadExtraProfitUnmatched,
  downloadFlightChangeMatched,
  downloadFlightChangeUnmatched
} from '@/api/finance/upload'

export default {
  name: 'FinanceUpload',
  data() {
    return {
      uploadAction: '',

      // 任务ID
      ticketProfitTaskId: null,
      flightChangeTaskId: null,
      extraProfitTaskId: null,
      billsTaskId: null,

      // 任务状态和进度
      ticketProfitTask: null,
      flightChangeTask: null,
      extraProfitTask: null,
      billsTask: null,

      // 轮询定时器
      ticketProfitTimer: null,
      flightChangeTimer: null,
      extraProfitTimer: null,
      billsTimer: null,

      // 结果
      ticketProfitResult: null,
      flightChangeResult: null,
      extraProfitResult: null,
      billsResult: null
    }
  },

  beforeDestroy() {
    // 组件销毁时清除所有定时器
    this.clearAllTimers()
  },

  methods: {
    // 上传前校验
    beforeUpload(file) {
      const isExcel = file.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' ||
        file.type === 'application/vnd.ms-excel'
      const isLt50M = file.size / 1024 / 1024 < 50

      if (!isExcel) {
        this.$message.error('只能上传 Excel 文件!')
        return false
      }
      if (!isLt50M) {
        this.$message.error('上传文件大小不能超过 50MB!')
        return false
      }
      return true
    },

    // ========== 票款利润表 ==========
    handleTicketProfitUpload(params) {
      const loading = this.$loading({
        lock: true,
        text: '正在上传文件...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      uploadTicketProfit(params.file).then(response => {
        loading.close()
        this.$message.success('文件上传成功，正在处理中...')

        const taskId = response.data.taskId
        this.ticketProfitTaskId = taskId
        this.ticketProfitResult = null  // 清空之前的结果
        this.startPollingTicketProfit(taskId)
      }).catch(() => {
        loading.close()
        this.$message.error('票款利润表上传失败')
      })
    },

    startPollingTicketProfit(taskId) {
      if (this.ticketProfitTimer) {
        clearInterval(this.ticketProfitTimer)
      }

      this.queryTicketProfitProgress(taskId)

      this.ticketProfitTimer = setInterval(() => {
        this.queryTicketProfitProgress(taskId)
      }, 2000)
    },

    queryTicketProfitProgress(taskId) {
      getTaskProgress(taskId).then(response => {
        const task = response.data

        this.ticketProfitTask = task

        if (task.status === 'completed' || task.status === 'failed') {
          clearInterval(this.ticketProfitTimer)
          this.ticketProfitTimer = null

          if (task.status === 'completed') {
            this.$message.success('票款利润表处理完成！')
            this.ticketProfitResult = {
              totalCount: task.totalCount,
              insertCount: task.insertCount,
              cleanCount: task.cleanCount,
              finalCount: task.finalCount
            }
          } else {
            this.$message.error('票款利润表处理失败：' + task.errorMsg)
          }
        }
      }).catch(error => {
        console.error('查询任务进度失败', error)
      })
    },

    handleTicketProfitSuccess(response, file, fileList) {
      // 保留兼容
    },

    // ========== 改签利润表 ==========
    handleFlightChangeUpload(params) {
      const loading = this.$loading({
        lock: true,
        text: '正在上传文件...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      uploadFlightChange(params.file).then(response => {
        loading.close()
        this.$message.success('文件上传成功，正在处理中...')

        const taskId = response.data.taskId
        this.flightChangeTaskId = taskId
        this.flightChangeResult = null
        this.startPollingFlightChange(taskId)
      }).catch(() => {
        loading.close()
        this.$message.error('改签利润表上传失败')
      })
    },

    startPollingFlightChange(taskId) {
      if (this.flightChangeTimer) {
        clearInterval(this.flightChangeTimer)
      }

      this.queryFlightChangeProgress(taskId)

      this.flightChangeTimer = setInterval(() => {
        this.queryFlightChangeProgress(taskId)
      }, 2000)
    },

    queryFlightChangeProgress(taskId) {
      getTaskProgress(taskId).then(response => {
        const task = response.data
        this.flightChangeTask = task

        if (task.status === 'completed' || task.status === 'failed') {
          clearInterval(this.flightChangeTimer)
          this.flightChangeTimer = null

          if (task.status === 'completed') {
            this.$message.success('改签利润表处理完成！')
            this.flightChangeResult = {
              totalCount: task.totalCount,
              insertCount: task.insertCount,
              cleanCount: task.cleanCount,
              finalCount: task.finalCount
            }
          } else {
            this.$message.error('改签利润表处理失败：' + task.errorMsg)
          }
        }
      }).catch(error => {
        console.error('查询任务进度失败', error)
      })
    },

    handleFlightChangeSuccess(response, file, fileList) {
      // 保留兼容
    },

    // ========== 辅营利润表 ==========
    handleExtraProfitUpload(params) {
      const loading = this.$loading({
        lock: true,
        text: '正在上传文件...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      uploadExtraProfit(params.file).then(response => {
        loading.close()
        this.$message.success('文件上传成功，正在处理中...')

        const taskId = response.data.taskId
        this.extraProfitTaskId = taskId
        this.extraProfitResult = null
        this.startPollingExtraProfit(taskId)
      }).catch(() => {
        loading.close()
        this.$message.error('辅营利润表上传失败')
      })
    },

    startPollingExtraProfit(taskId) {
      if (this.extraProfitTimer) {
        clearInterval(this.extraProfitTimer)
      }

      this.queryExtraProfitProgress(taskId)

      this.extraProfitTimer = setInterval(() => {
        this.queryExtraProfitProgress(taskId)
      }, 2000)
    },

    queryExtraProfitProgress(taskId) {
      getTaskProgress(taskId).then(response => {
        const task = response.data
        this.extraProfitTask = task

        if (task.status === 'completed' || task.status === 'failed') {
          clearInterval(this.extraProfitTimer)
          this.extraProfitTimer = null

          if (task.status === 'completed') {
            this.$message.success('辅营利润表处理完成！')
            this.extraProfitResult = {
              totalCount: task.totalCount,
              insertCount: task.insertCount,
              cleanCount: task.cleanCount,
              finalCount: task.finalCount
            }
          } else {
            this.$message.error('辅营利润表处理失败：' + task.errorMsg)
          }
        }
      }).catch(error => {
        console.error('查询任务进度失败', error)
      })
    },

    handleExtraProfitSuccess(response, file, fileList) {
      // 保留兼容
    },

    // ========== 账单表 ==========
    handleBillsUpload(params) {
      const loading = this.$loading({
        lock: true,
        text: '正在上传文件...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      uploadBills(params.file).then(response => {
        loading.close()
        this.$message.success('文件上传成功，正在处理中...')

        const taskId = response.data.taskId
        this.billsTaskId = taskId
        this.billsResult = null
        this.startPollingBills(taskId)
      }).catch(() => {
        loading.close()
        this.$message.error('账单表上传失败')
      })
    },

    startPollingBills(taskId) {
      if (this.billsTimer) {
        clearInterval(this.billsTimer)
      }

      this.queryBillsProgress(taskId)

      this.billsTimer = setInterval(() => {
        this.queryBillsProgress(taskId)
      }, 2000)
    },

    queryBillsProgress(taskId) {
      getTaskProgress(taskId).then(response => {
        const task = response.data
        this.billsTask = task

        if (task.status === 'completed' || task.status === 'failed') {
          clearInterval(this.billsTimer)
          this.billsTimer = null

          if (task.status === 'completed') {
            this.$message.success('账单表处理完成！')
            this.billsResult = {
              totalCount: task.totalCount,
              insertCount: task.insertCount,
              inOutCount: task.inOutCount,  // 账单表特殊字段
              deleteCount: task.cleanCount
            }
          } else {
            this.$message.error('账单表处理失败：' + task.errorMsg)
          }
        }
      }).catch(error => {
        console.error('查询任务进度失败', error)
      })
    },

    handleBillsSuccess(response, file, fileList) {
      // 保留兼容
    },

    // ========== 工具方法 ==========
    handleUploadError(err, file, fileList) {
      this.$message.error('文件上传失败: ' + err)
    },

    getStatusText(status) {
      const statusMap = {
        'pending': '等待处理...',
        'processing': '正在处理中...',
        'completed': '处理完成',
        'failed': '处理失败'
      }
      return statusMap[status] || '未知状态'
    },

    clearAllTimers() {
      if (this.ticketProfitTimer) clearInterval(this.ticketProfitTimer)
      if (this.flightChangeTimer) clearInterval(this.flightChangeTimer)
      if (this.extraProfitTimer) clearInterval(this.extraProfitTimer)
      if (this.billsTimer) clearInterval(this.billsTimer)
    },

    // 下载一进一出报表
    handleInOutReport() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadInOutReport().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '一进一出报表_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },

    // 下载多P多R报表
    handleMultiPRReport() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadMultiPRReport().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '多P多R报表_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },
    // 下载全部账单
    handleAllBillsReport() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadAllBills().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '全部账单_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },

    // 下载票款利润表匹配成功报表
    handleTicketProfitMatched() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadTicketProfitMatched().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '票款利润表匹配成功_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },

    // 下载票款利润表匹配失败报表
    handleTicketProfitUnmatched() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadTicketProfitUnmatched().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '票款利润表匹配失败_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },

    // 下载辅营利润表匹配成功报表
    handleExtraProfitMatched() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadExtraProfitMatched().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '辅营利润表匹配成功_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },

    // 下载辅营利润表匹配失败报表
    handleExtraProfitUnmatched() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadExtraProfitUnmatched().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '辅营利润表匹配失败_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },

    // 下载改签利润表匹配成功报表
    handleFlightChangeMatched() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadFlightChangeMatched().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '改签利润表匹配成功_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },

    // 下载改签利润表匹配失败报表
    handleFlightChangeUnmatched() {
      const loading = this.$loading({
        lock: true,
        text: '正在生成报表...',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      downloadFlightChangeUnmatched().then(blob => {
        loading.close()

        const url = window.URL.createObjectURL(new Blob([blob]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', '改签利润表匹配失败_' + this.formatDate() + '.xlsx')
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)

        this.$message.success('报表下载成功')
      }).catch(() => {
        loading.close()
        this.$message.error('报表下载失败')
      })
    },

    formatDate() {
      const now = new Date()
      const year = now.getFullYear()
      const month = String(now.getMonth() + 1).padStart(2, '0')
      const day = String(now.getDate()).padStart(2, '0')
      const hour = String(now.getHours()).padStart(2, '0')
      const minute = String(now.getMinutes()).padStart(2, '0')
      const second = String(now.getSeconds()).padStart(2, '0')
      return `${year}${month}${day}${hour}${minute}${second}`
    }
  }
}
</script>

<style scoped>
.upload-card {
  min-height: 400px;
}

.upload-demo {
  text-align: center;
}

.upload-progress {
  margin-top: 20px;
  padding: 15px;
  background-color: #f0f9ff;
  border-radius: 4px;
  border: 1px solid #b3d8ff;
}

.upload-result {
  margin-top: 20px;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 4px;
  border: 1px solid #dcdfe6;
}

.upload-result p,
.upload-progress p {
  margin: 5px 0;
  color: #606266;
}

.upload-result strong,
.upload-progress strong {
  color: #303133;
}
</style>
