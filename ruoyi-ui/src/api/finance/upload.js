import request from '@/utils/request'

// 上传票款利润表
export function uploadTicketProfit(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request({
    url: '/finance/upload/ticketProfit',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' },
    timeout: 600000
  })
}

// 上传改签利润表
export function uploadFlightChange(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request({
    url: '/finance/upload/flightChange',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' },
    timeout: 600000
  })
}

// 上传辅营利润表
export function uploadExtraProfit(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request({
    url: '/finance/upload/extraProfit',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' },
    timeout: 600000
  })
}

// 上传账单表
export function uploadBills(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request({
    url: '/finance/upload/bills',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' },
    timeout: 600000
  })
}

// 查询一进一出报表
export function downloadInOutReport() {
  return request({
    url: '/finance/upload/bills/inOutReport',
    method: 'get',
    responseType: 'blob'
  })
}

// 查询多P多R报表
export function downloadMultiPRReport() {
  return request({
    url: '/finance/upload/bills/multiPRReport',
    method: 'get',
    responseType: 'blob'
  })
}

// 查询任务进度
export function getTaskProgress(taskId) {
  return request({
    url: `/finance/upload/task/${taskId}`,
    method: 'get'
  })
}

// 下载全部账单
export function downloadAllBills() {
  return request({
    url: '/finance/upload/bills/allReport',
    method: 'get',
    responseType: 'blob'
  })
}

// 下载票款利润表匹配成功报表
export function downloadTicketProfitMatched() {
  return request({
    url: '/finance/upload/reconcile/ticketProfitMatched',
    method: 'get',
    responseType: 'blob'
  })
}

// 下载票款利润表匹配失败报表
export function downloadTicketProfitUnmatched() {
  return request({
    url: '/finance/upload/reconcile/ticketProfitUnmatched',
    method: 'get',
    responseType: 'blob'
  })
}

// 下载辅营利润表匹配成功报表
export function downloadExtraProfitMatched() {
  return request({
    url: '/finance/upload/reconcile/extraProfitMatched',
    method: 'get',
    responseType: 'blob'
  })
}

// 下载辅营利润表匹配失败报表
export function downloadExtraProfitUnmatched() {
  return request({
    url: '/finance/upload/reconcile/extraProfitUnmatched',
    method: 'get',
    responseType: 'blob'
  })
}

// 下载改签利润表匹配成功报表
export function downloadFlightChangeMatched() {
  return request({
    url: '/finance/upload/reconcile/flightChangeMatched',
    method: 'get',
    responseType: 'blob'
  })
}

// 下载改签利润表匹配失败报表
export function downloadFlightChangeUnmatched() {
  return request({
    url: '/finance/upload/reconcile/flightChangeUnmatched',
    method: 'get',
    responseType: 'blob'
  })
}
