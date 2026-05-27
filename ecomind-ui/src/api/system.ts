import request from '@/utils/request'

// 用户管理
export function listUser(query: any) {
  return request({ url: '/system/user/list', method: 'get', params: query })
}
export function getUser(userId: number) {
  return request({ url: `/system/user/${userId}`, method: 'get' })
}
export function addUser(data: any) {
  return request({ url: '/system/user', method: 'post', data })
}
export function updateUser(data: any) {
  return request({ url: '/system/user', method: 'put', data })
}
export function delUser(userIds: number[]) {
  return request({ url: `/system/user/${userIds.join(',')}`, method: 'delete' })
}
export function resetUserPwd(data: any) {
  return request({ url: '/system/user/resetPwd', method: 'put', data })
}
export function changeUserStatus(data: any) {
  return request({ url: '/system/user/changeStatus', method: 'put', data })
}

// 角色管理
export function listRole(query: any) {
  return request({ url: '/system/role/list', method: 'get', params: query })
}
export function getRole(roleId: number) {
  return request({ url: `/system/role/${roleId}`, method: 'get' })
}
export function addRole(data: any) {
  return request({ url: '/system/role', method: 'post', data })
}
export function updateRole(data: any) {
  return request({ url: '/system/role', method: 'put', data })
}
export function delRole(roleIds: number[]) {
  return request({ url: `/system/role/${roleIds.join(',')}`, method: 'delete' })
}
export function optionSelect() {
  return request({ url: '/system/role/optionselect', method: 'get' })
}

// 菜单管理
export function listMenu(query: any) {
  return request({ url: '/system/menu/list', method: 'get', params: query })
}
export function getMenu(menuId: number) {
  return request({ url: `/system/menu/${menuId}`, method: 'get' })
}
export function addMenu(data: any) {
  return request({ url: '/system/menu', method: 'post', data })
}
export function updateMenu(data: any) {
  return request({ url: '/system/menu', method: 'put', data })
}
export function delMenu(menuId: number) {
  return request({ url: `/system/menu/${menuId}`, method: 'delete' })
}
export function treeselect() {
  return request({ url: '/system/menu/treeselect', method: 'get' })
}
export function roleMenuTreeselect(roleId: number) {
  return request({ url: `/system/menu/roleMenuTreeselect/${roleId}`, method: 'get' })
}

// 部门管理
export function listDept(query: any) {
  return request({ url: '/system/dept/list', method: 'get', params: query })
}
export function getDept(deptId: number) {
  return request({ url: `/system/dept/${deptId}`, method: 'get' })
}
export function addDept(data: any) {
  return request({ url: '/system/dept', method: 'post', data })
}
export function updateDept(data: any) {
  return request({ url: '/system/dept', method: 'put', data })
}
export function delDept(deptId: number) {
  return request({ url: `/system/dept/${deptId}`, method: 'delete' })
}
export function deptTreeselect() {
  return request({ url: '/system/dept/treeselect', method: 'get' })
}

// 岗位管理
export function listPost(query: any) {
  return request({ url: '/system/post/list', method: 'get', params: query })
}
export function getPost(postId: number) {
  return request({ url: `/system/post/${postId}`, method: 'get' })
}
export function addPost(data: any) {
  return request({ url: '/system/post', method: 'post', data })
}
export function updatePost(data: any) {
  return request({ url: '/system/post', method: 'put', data })
}
export function delPost(postIds: number[]) {
  return request({ url: `/system/post/${postIds.join(',')}`, method: 'delete' })
}

// 字典类型
export function listDictType(query: any) {
  return request({ url: '/system/dict/type/list', method: 'get', params: query })
}
export function getDictType(dictId: number) {
  return request({ url: `/system/dict/type/${dictId}`, method: 'get' })
}
export function addDictType(data: any) {
  return request({ url: '/system/dict/type', method: 'post', data })
}
export function updateDictType(data: any) {
  return request({ url: '/system/dict/type', method: 'put', data })
}
export function delDictType(dictIds: number[]) {
  return request({ url: `/system/dict/type/${dictIds.join(',')}`, method: 'delete' })
}

// 字典数据
export function listDictData(query: any) {
  return request({ url: '/system/dict/data/list', method: 'get', params: query })
}
export function getDictData(dictCode: number) {
  return request({ url: `/system/dict/data/${dictCode}`, method: 'get' })
}
export function getDicts(dictType: string) {
  return request({ url: `/system/dict/data/type/${dictType}`, method: 'get' })
}
export function addDictData(data: any) {
  return request({ url: '/system/dict/data', method: 'post', data })
}
export function updateDictData(data: any) {
  return request({ url: '/system/dict/data', method: 'put', data })
}
export function delDictData(dictCodes: number[]) {
  return request({ url: `/system/dict/data/${dictCodes.join(',')}`, method: 'delete' })
}

// 参数配置
export function listConfig(query: any) {
  return request({ url: '/system/config/list', method: 'get', params: query })
}
export function getConfig(configId: number) {
  return request({ url: `/system/config/${configId}`, method: 'get' })
}
export function addConfig(data: any) {
  return request({ url: '/system/config', method: 'post', data })
}
export function updateConfig(data: any) {
  return request({ url: '/system/config', method: 'put', data })
}
export function delConfig(configIds: number[]) {
  return request({ url: `/system/config/${configIds.join(',')}`, method: 'delete' })
}
