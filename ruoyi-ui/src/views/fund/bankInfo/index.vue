<template>
  <div class="app-container">
    <!-- 搜索 -->
    <el-form :model="queryParams" ref="queryForm" :inline="true">
      <el-form-item label="银行名称" prop="bankName">
        <el-input v-model="queryParams.bankName" placeholder="请输入银行名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择" clearable>
          <el-option label="正常" value="0" />
          <el-option label="停用" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">新增</el-button>
      </el-col>
    </el-row>

    <!-- 表格 -->
    <el-table v-loading="loading" :data="bankList">
      <el-table-column label="ID" prop="id" width="60" />
      <el-table-column label="银行名称" prop="bankName" min-width="120" />
      <el-table-column label="表头行号" prop="headerRow" width="90" />
      <el-table-column label="数据起始行" prop="dataStartRow" width="100" />
      <el-table-column label="日期列" prop="dateCol" width="70" />
      <el-table-column label="日期格式" prop="dateFormat" width="140" />
      <el-table-column label="收入列" prop="incomeCol" width="70" />
      <el-table-column label="支出列" prop="expenseCol" width="70" />
      <el-table-column label="余额列" prop="balanceCol" width="70" />
      <el-table-column label="金额格式" prop="amountFormat" width="90" />
      <el-table-column label="状态" prop="status" width="70">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
            {{ scope.row.status === '0' ? '正常' : '停用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <!-- 新增/修改弹窗 -->
    <el-dialog :title="title" :visible.sync="open" width="700px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="银行名称" prop="bankName">
              <el-input v-model="form.bankName" placeholder="如：宁波银行" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status">
                <el-option label="正常" value="0" />
                <el-option label="停用" value="1" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="left">行配置（从0开始）</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="表头行号" prop="headerRow">
              <el-input-number v-model="form.headerRow" :min="0" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="数据起始行" prop="dataStartRow">
              <el-input-number v-model="form.dataStartRow" :min="0" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="left">列配置（从0开始）</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="日期列" prop="dateCol">
              <el-input-number v-model="form.dateCol" :min="0" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="日期格式" prop="dateFormat">
              <el-input v-model="form.dateFormat" placeholder="yyyy-MM-dd" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="收入列" label-width="70px">
              <el-input-number v-model="form.incomeCol" :min="0" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="支出列" label-width="70px">
              <el-input-number v-model="form.expenseCol" :min="0" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="余额列" label-width="70px">
              <el-input-number v-model="form.balanceCol" :min="0" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="对方列" label-width="70px">
              <el-input-number v-model="form.counterpartCol" :min="0" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="摘要列" label-width="70px">
              <el-input-number v-model="form.summaryCol" :min="0" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="备注列" label-width="70px">
              <el-input-number v-model="form.remarkCol" :min="0" controls-position="right" style="width: 100%;" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="left">金额配置</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="金额格式" prop="amountFormat">
              <el-select v-model="form.amountFormat">
                <el-option label="千分位逗号 (3,000.00)" value="comma" />
                <el-option label="纯数字 (3000.00)" value="plain" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="空金额表示" prop="emptyAmount">
              <el-input v-model="form.emptyAmount" placeholder="如 0.00 或空格或 --" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listBankInfo, getBankInfo, addBankInfo, updateBankInfo, delBankInfo } from '@/api/fund/bankInfo'

export default {
  name: 'BankInfo',
  data() {
    return {
      loading: true,
      total: 0,
      bankList: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        bankName: undefined,
        status: undefined
      },
      form: {},
      rules: {
        bankName: [{ required: true, message: '银行名称不能为空', trigger: 'blur' }],
        dateCol: [{ required: true, message: '日期列不能为空', trigger: 'blur' }],
        dataStartRow: [{ required: true, message: '数据起始行不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listBankInfo(this.queryParams).then(response => {
        this.bankList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    reset() {
      this.form = {
        id: undefined,
        bankName: undefined,
        headerRow: 0,
        dataStartRow: 1,
        dateCol: 0,
        dateFormat: 'yyyy-MM-dd',
        incomeCol: undefined,
        expenseCol: undefined,
        balanceCol: undefined,
        counterpartCol: undefined,
        summaryCol: undefined,
        remarkCol: undefined,
        amountFormat: 'comma',
        emptyAmount: '0.00',
        status: '0'
      }
      this.resetForm('form')
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '新增银行配置'
    },
    handleUpdate(row) {
      this.reset()
      getBankInfo(row.id).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改银行配置'
      })
    },
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          if (this.form.id != undefined) {
            updateBankInfo(this.form).then(() => {
              this.$message.success('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addBankInfo(this.form).then(() => {
              this.$message.success('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      this.$confirm('确认删除银行"' + row.bankName + '"？').then(() => {
        return delBankInfo(row.id)
      }).then(() => {
        this.getList()
        this.$message.success('删除成功')
      }).catch(() => {})
    },
    cancel() {
      this.open = false
      this.reset()
    }
  }
}
</script>
