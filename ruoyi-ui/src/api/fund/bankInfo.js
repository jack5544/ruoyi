import request from '@/utils/request'

export function listBankInfo(query) {
  return request({ url: '/fund/bankInfo/list', method: 'get', params: query })
}

export function getBankInfo(id) {
  return request({ url: '/fund/bankInfo/' + id, method: 'get' })
}

export function addBankInfo(data) {
  return request({ url: '/fund/bankInfo', method: 'post', data })
}

export function updateBankInfo(data) {
  return request({ url: '/fund/bankInfo', method: 'put', data })
}

export function delBankInfo(ids) {
  return request({ url: '/fund/bankInfo/' + ids, method: 'delete' })
}

export function selectBankList() {
  return request({ url: '/fund/bankInfo/selectList', method: 'get' })
}
