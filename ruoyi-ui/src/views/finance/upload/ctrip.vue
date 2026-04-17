<template>
  <div class="app-container">
    <el-alert
      title="携程平台文件上传（建设中）"
      type="warning"
      :closable="false"
      show-icon
      description="该页面已在菜单中开通（menu_id=1102，component=finance/upload/ctrip）。后端携程平台的数据库与SQL正在建设中：等你把携程的表结构/解析入库/对账SQL完善后，我再把这里的上传与报表按钮接到对应接口。"
    />

    <el-row :gutter="20" style="margin-top: 16px;">
      <el-col :span="12">
        <el-card class="upload-card">
          <div slot="header" class="clearfix">
            <span>携程｜票款利润表上传</span>
          </div>
          <el-button type="primary" disabled>待接入</el-button>
        </el-card>
      </el-col>

      <el-col :span="12">
        <el-card class="upload-card">
          <div slot="header" class="clearfix">
            <span>携程｜改签利润表上传</span>
          </div>
          <el-button type="primary" disabled>待接入</el-button>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card class="upload-card">
          <div slot="header" class="clearfix">
            <span>携程｜辅营利润表上传</span>
          </div>
          <el-button type="primary" disabled>待接入</el-button>
        </el-card>
      </el-col>

      <el-col :span="12">
        <el-card class="upload-card">
          <div slot="header" class="clearfix">
            <span>携程｜账单表上传</span>
          </div>
          <el-button type="primary" disabled>待接入</el-button>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="24">
        <el-card>
          <div slot="header" class="clearfix">
            <span>携程｜报表与对账</span>
          </div>
          <el-button type="primary" disabled icon="el-icon-download">下载报表（待接入）</el-button>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: 'FinanceUploadCtrip'
}
</script>

<style scoped>
.upload-card {
  min-height: 120px;
}
</style>
