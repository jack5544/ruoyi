<template>
  <div class="app-container">
    <!-- 筛选条件 -->
    <el-form :inline="true" style="margin-bottom: 20px;">
      <el-form-item label="银行">
        <el-select v-model="queryParams.bankId" placeholder="请选择银行" clearable style="width: 200px;" @change="handleQuery">
          <el-option v-for="bank in bankList" :key="bank.id" :label="bank.bankName" :value="bank.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="日期范围">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          value-format="yyyy-MM-dd"
          @change="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" @click="handleQuery">查询</el-button>
      </el-form-item>
    </el-form>

    <!-- Tab切换 -->
    <el-tabs v-model="activeTab" @tab-click="handleQuery">
      <!-- 每日明细 -->
      <el-tab-pane label="每日明细" name="daily">
        <el-table v-loading="loading" :data="dailyList" border show-summary :summary-method="getDailySummaries">
          <el-table-column label="日期" prop="transDate" width="120">
            <template slot-scope="scope">
              <el-button type="text" @click="showDetail(scope.row.transDate)">{{ scope.row.transDate }}</el-button>
            </template>
          </el-table-column>
          <el-table-column label="收入" prop="totalIncome" align="right">
            <template slot-scope="scope">
              <span style="color: #67C23A;">{{ formatMoney(scope.row.filteredIncome != null ? scope.row.filteredIncome : scope.row.totalIncome) }}</span>
              <el-button type="text" icon="el-icon-search" size="mini" style="margin-left: 4px; padding: 0;"
                @click="openFilter(scope.$index, 'daily', 'income', scope.row.transDate, scope.row.transDate)" />
              <el-tag v-if="scope.row._keywordIncome" size="mini" closable type="info" style="margin-left: 4px;"
                @close="clearRowFilter(scope.$index, 'daily', 'income')">{{ scope.row._keywordIncome }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="支出" prop="totalExpense" align="right">
            <template slot-scope="scope">
              <span style="color: #F56C6C;">{{ formatMoney(scope.row.filteredExpense != null ? scope.row.filteredExpense : scope.row.totalExpense) }}</span>
              <el-button type="text" icon="el-icon-search" size="mini" style="margin-left: 4px; padding: 0;"
                @click="openFilter(scope.$index, 'daily', 'expense', scope.row.transDate, scope.row.transDate)" />
              <el-tag v-if="scope.row._keywordExpense" size="mini" closable type="info" style="margin-left: 4px;"
                @close="clearRowFilter(scope.$index, 'daily', 'expense')">{{ scope.row._keywordExpense }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="期末余额" prop="endBalance" align="right">
            <template slot-scope="scope">
              <span :style="{ color: getDisplayBalance(scope.row) >= 0 ? '#67C23A' : '#F56C6C' }">
                {{ formatMoney(getDisplayBalance(scope.row)) }}
              </span>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <!-- 周汇总 -->
      <el-tab-pane label="周汇总" name="weekly">
        <el-table v-loading="loading" :data="weeklyList" border>
          <el-table-column label="周起始" prop="weekStart" width="120" />
          <el-table-column label="周结束" prop="weekEnd" width="120" />
          <el-table-column label="总收入" prop="totalIncome" align="right">
            <template slot-scope="scope">
              <span style="color: #67C23A;">{{ formatMoney(scope.row.filteredIncome != null ? scope.row.filteredIncome : scope.row.totalIncome) }}</span>
              <el-button type="text" icon="el-icon-search" size="mini" style="margin-left: 4px; padding: 0;"
                @click="openFilter(scope.$index, 'weekly', 'income', scope.row.weekStart, scope.row.weekEnd)" />
              <el-tag v-if="scope.row._keywordIncome" size="mini" closable type="info" style="margin-left: 4px;"
                @close="clearRowFilter(scope.$index, 'weekly', 'income')">{{ scope.row._keywordIncome }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="总支出" prop="totalExpense" align="right">
            <template slot-scope="scope">
              <span style="color: #F56C6C;">{{ formatMoney(scope.row.filteredExpense != null ? scope.row.filteredExpense : scope.row.totalExpense) }}</span>
              <el-button type="text" icon="el-icon-search" size="mini" style="margin-left: 4px; padding: 0;"
                @click="openFilter(scope.$index, 'weekly', 'expense', scope.row.weekStart, scope.row.weekEnd)" />
              <el-tag v-if="scope.row._keywordExpense" size="mini" closable type="info" style="margin-left: 4px;"
                @close="clearRowFilter(scope.$index, 'weekly', 'expense')">{{ scope.row._keywordExpense }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="净额" prop="netAmount" align="right">
            <template slot-scope="scope">
              <span :style="{ color: getDisplayBalance(scope.row) >= 0 ? '#67C23A' : '#F56C6C' }">
                {{ formatMoney(getDisplayBalance(scope.row)) }}
              </span>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <!-- 自定义日期汇总 -->
      <el-tab-pane label="自定义汇总" name="custom">
        <el-form :inline="true" style="margin-bottom: 15px;">
          <el-form-item label="自定义范围">
            <el-date-picker
              v-model="customDateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="yyyy-MM-dd"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" @click="loadCustom">查询</el-button>
          </el-form-item>
        </el-form>
        <el-table v-loading="loading" :data="customList" border>
          <el-table-column label="起始日期" prop="transDate" width="120">
            <template slot-scope="scope">{{ customDateRange ? customDateRange[0] : '' }}</template>
          </el-table-column>
          <el-table-column label="结束日期" width="120">
            <template slot-scope="scope">{{ customDateRange ? customDateRange[1] : '' }}</template>
          </el-table-column>
          <el-table-column label="总收入" prop="totalIncome" align="right">
            <template slot-scope="scope">
              <span style="color: #67C23A;">{{ formatMoney(scope.row.filteredIncome != null ? scope.row.filteredIncome : scope.row.totalIncome) }}</span>
              <el-button type="text" icon="el-icon-search" size="mini" style="margin-left: 4px; padding: 0;"
                @click="openFilter(scope.$index, 'custom', 'income', customDateRange[0], customDateRange[1])" />
              <el-tag v-if="scope.row._keywordIncome" size="mini" closable type="info" style="margin-left: 4px;"
                @close="clearRowFilter(scope.$index, 'custom', 'income')">{{ scope.row._keywordIncome }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="总支出" prop="totalExpense" align="right">
            <template slot-scope="scope">
              <span style="color: #F56C6C;">{{ formatMoney(scope.row.filteredExpense != null ? scope.row.filteredExpense : scope.row.totalExpense) }}</span>
              <el-button type="text" icon="el-icon-search" size="mini" style="margin-left: 4px; padding: 0;"
                @click="openFilter(scope.$index, 'custom', 'expense', customDateRange[0], customDateRange[1])" />
              <el-tag v-if="scope.row._keywordExpense" size="mini" closable type="info" style="margin-left: 4px;"
                @close="clearRowFilter(scope.$index, 'custom', 'expense')">{{ scope.row._keywordExpense }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="净额" align="right">
            <template slot-scope="scope">
              <span :style="{ color: getDisplayBalance(scope.row) >= 0 ? '#67C23A' : '#F56C6C' }">
                {{ formatMoney(getDisplayBalance(scope.row)) }}
              </span>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>
    </el-tabs>

    <!-- 摘要筛选弹窗 -->
    <el-dialog title="按摘要筛选收支" :visible.sync="filterOpen" width="400px" append-to-body>
      <el-form label-width="80px">
        <el-form-item label="摘要关键字">
          <el-input v-model="filterKeyword" placeholder="输入摘要关键字" clearable @keyup.enter.native="confirmFilter" />
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="filterOpen = false">取消</el-button>
        <el-button type="primary" @click="confirmFilter">确定</el-button>
      </div>
    </el-dialog>

    <!-- 某天明细弹窗 -->
    <el-dialog :title="'流水明细 — ' + detailDate" :visible.sync="detailOpen" width="900px" append-to-body>
      <el-table :data="detailList" border max-height="500">
        <el-table-column label="日期" prop="transDate" width="110">
          <template slot-scope="scope">{{ scope.row.transDate }}</template>
        </el-table-column>
        <el-table-column label="收入" prop="income" align="right" width="130">
          <template slot-scope="scope">
            <span v-if="scope.row.income > 0" style="color: #67C23A;">{{ formatMoney(scope.row.income) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="支出" prop="expense" align="right" width="130">
          <template slot-scope="scope">
            <span v-if="scope.row.expense > 0" style="color: #F56C6C;">{{ formatMoney(scope.row.expense) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="余额" prop="balance" align="right" width="130">
          <template slot-scope="scope">{{ formatMoney(scope.row.balance) }}</template>
        </el-table-column>
        <el-table-column label="对方户名" prop="counterpart" min-width="160" show-overflow-tooltip />
        <el-table-column label="摘要" prop="summary" min-width="140" show-overflow-tooltip />
      </el-table>
    </el-dialog>
  </div>
</template>

<script>
import { selectBankList } from '@/api/fund/bankInfo'
import { getDailySummary, getWeeklySummary, getTransactionDetail, getSummaryByKeyword } from '@/api/fund/bankTransaction'

export default {
  name: 'BankAnalysis',
  data() {
    return {
      bankList: [],
      loading: false,
      activeTab: 'daily',
      queryParams: {
        bankId: undefined
      },
      dateRange: [],
      dailyList: [],
      weeklyList: [],
      customList: [],
      customDateRange: [],
      // 明细弹窗
      detailOpen: false,
      detailDate: '',
      detailList: [],
      // 摘要筛选弹窗
      filterOpen: false,
      filterKeyword: '',
      filterRowIndex: null,
      filterTabType: null,
      filterField: null,
      filterStartDate: null,
      filterEndDate: null
    }
  },
  created() {
    this.loadBankList()
    const end = new Date()
    const start = new Date()
    start.setDate(start.getDate() - 7)
    this.dateRange = [this.fmtDate(start), this.fmtDate(end)]
  },
  methods: {
    loadBankList() {
      selectBankList().then(res => {
        this.bankList = res.data
      })
    },
    handleQuery() {
      if (!this.queryParams.bankId || !this.dateRange || this.dateRange.length < 2) return
      if (this.activeTab === 'daily') {
        this.loadDaily()
      } else if (this.activeTab === 'weekly') {
        this.loadWeekly()
      }
    },
    loadDaily() {
      this.loading = true
      getDailySummary({
        bankId: this.queryParams.bankId,
        startDate: this.dateRange[0],
        endDate: this.dateRange[1]
      }).then(res => {
        this.dailyList = (res.data || []).map(row => ({
          ...row,
          filteredIncome: null,
          filteredExpense: null,
          _keywordIncome: null,
          _keywordExpense: null
        }))
        this.loading = false
      }).catch(() => { this.loading = false })
    },
    loadWeekly() {
      this.loading = true
      getWeeklySummary({
        bankId: this.queryParams.bankId,
        startDate: this.dateRange[0],
        endDate: this.dateRange[1]
      }).then(res => {
        this.weeklyList = (res.data || []).map(row => ({
          ...row,
          filteredIncome: null,
          filteredExpense: null,
          _keywordIncome: null,
          _keywordExpense: null
        }))
        this.loading = false
      }).catch(() => { this.loading = false })
    },

    // 自定义日期汇总
    loadCustom() {
      if (!this.queryParams.bankId) {
        this.$message.warning('请先选择银行')
        return
      }
      if (!this.customDateRange || this.customDateRange.length < 2) {
        this.$message.warning('请选择自定义日期范围')
        return
      }
      this.loading = true
      getDailySummary({
        bankId: this.queryParams.bankId,
        startDate: this.customDateRange[0],
        endDate: this.customDateRange[1]
      }).then(res => {
        const rows = res.data || []
        // 汇总成一行
        let totalIncome = 0, totalExpense = 0
        rows.forEach(r => {
          totalIncome += Number(r.totalIncome) || 0
          totalExpense += Number(r.totalExpense) || 0
        })
        this.customList = [{
          totalIncome,
          totalExpense,
          filteredIncome: null,
          filteredExpense: null,
          _keywordIncome: null,
          _keywordExpense: null
        }]
        this.loading = false
      }).catch(() => { this.loading = false })
    },

    // 打开摘要筛选弹窗
    openFilter(rowIndex, tabType, field, startDate, endDate) {
      this.filterRowIndex = rowIndex
      this.filterTabType = tabType
      this.filterField = field
      this.filterStartDate = startDate
      this.filterEndDate = endDate
      this.filterKeyword = ''
      this.filterOpen = true
    },

    // 确认筛选
    confirmFilter() {
      if (!this.filterKeyword) {
        this.$message.warning('请输入摘要关键字')
        return
      }
      getSummaryByKeyword({
        bankId: this.queryParams.bankId,
        startDate: this.filterStartDate,
        endDate: this.filterEndDate,
        summary: this.filterKeyword
      }).then(res => {
        const result = res.data
        const list = this.filterTabType === 'daily' ? this.dailyList : this.filterTabType === 'weekly' ? this.weeklyList : this.customList
        if (this.filterField === 'income') {
          this.$set(list[this.filterRowIndex], 'filteredIncome', result.totalIncome)
          this.$set(list[this.filterRowIndex], '_keywordIncome', this.filterKeyword)
        } else {
          this.$set(list[this.filterRowIndex], 'filteredExpense', result.totalExpense)
          this.$set(list[this.filterRowIndex], '_keywordExpense', this.filterKeyword)
        }
        this.filterOpen = false
      })
    },

    // 清除某行的筛选
    clearRowFilter(rowIndex, tabType, field) {
      const list = tabType === 'daily' ? this.dailyList : tabType === 'weekly' ? this.weeklyList : this.customList
      if (field === 'income') {
        this.$set(list[rowIndex], 'filteredIncome', null)
        this.$set(list[rowIndex], '_keywordIncome', null)
      } else {
        this.$set(list[rowIndex], 'filteredExpense', null)
        this.$set(list[rowIndex], '_keywordExpense', null)
      }
    },

    showDetail(transDate) {
      this.detailDate = transDate
      getTransactionDetail({
        bankId: this.queryParams.bankId,
        transDate: transDate
      }).then(res => {
        this.detailList = res.data || []
        this.detailOpen = true
      })
    },
    getDailySummaries(param) {
      const { columns, data } = param
      const sums = []
      columns.forEach((column, index) => {
        if (index === 0) {
          sums[index] = '合计'
          return
        }
        if (column.property === 'totalIncome') {
          const values = data.map(item => this.getDisplayIncome(item))
          sums[index] = this.formatMoney(values.reduce((a, b) => a + b, 0))
        } else if (column.property === 'totalExpense') {
          const values = data.map(item => this.getDisplayExpense(item))
          sums[index] = this.formatMoney(values.reduce((a, b) => a + b, 0))
        } else {
          sums[index] = ''
        }
      })
      return sums
    },
    getDisplayIncome(row) {
      return Number(row.filteredIncome != null ? row.filteredIncome : row.totalIncome) || 0
    },
    getDisplayExpense(row) {
      return Number(row.filteredExpense != null ? row.filteredExpense : row.totalExpense) || 0
    },
    getDisplayBalance(row) {
      return this.getDisplayIncome(row) - this.getDisplayExpense(row)
    },
    formatMoney(val) {
      if (val == null || val === '') return '-'
      return Number(val).toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
    },
    fmtDate(d) {
      const y = d.getFullYear()
      const m = String(d.getMonth() + 1).padStart(2, '0')
      const day = String(d.getDate()).padStart(2, '0')
      return `${y}-${m}-${day}`
    }
  }
}
</script>
