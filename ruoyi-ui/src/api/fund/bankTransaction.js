import request from '@/utils/request'

export function uploadBankStatement(file, bankId) {
  const formData = new FormData()
  formData.append('file', file)
  formData.append('bankId', bankId)
  return request({
    url: '/fund/bankTransaction/upload',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' },
    timeout: 600000
  })
}

export function getTaskProgress(taskId) {
  return request({
    url: `/finance/upload/task/${taskId}`,
    method: 'get'
  })
}

export function getDailySummary(params) {
  return request({ url: '/fund/bankTransaction/dailySummary', method: 'get', params })
}

export function getWeeklySummary(params) {
  return request({ url: '/fund/bankTransaction/weeklySummary', method: 'get', params })
}

export function getTransactionDetail(params) {
  return request({ url: '/fund/bankTransaction/detail', method: 'get', params })
}

export function listBankTransaction(query) {
  return request({ url: '/fund/bankTransaction/list', method: 'get', params: query })
}

export function getSummaryByKeyword(params) {
  return request({ url: '/fund/bankTransaction/summaryByKeyword', method: 'get', params })
}

export function getUploadHistory() {
  return request({ url: '/fund/bankTransaction/uploadHistory', method: 'get' })
}

export function deleteUploadRecord(taskId) {
  return request({ url: '/fund/bankTransaction/upload/' + taskId, method: 'delete' })
}
