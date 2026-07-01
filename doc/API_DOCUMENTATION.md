# 仓库管理系统 API 接口文档

## 一、概述

本文档定义了仓库管理系统的后端 API 接口规范，所有接口均基于 RESTful 风格设计。

### 1.1 基础信息

- **API 前缀**: `/api`
- **基础 URL**: `http://localhost:8080/api`
- **统一响应格式**:

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

### 1.2 状态码说明

| 状态码 | 含义 |
| :--- | :--- |
| 200 | 请求成功 |
| 400 | 请求参数错误 |
| 401 | 未授权（登录过期或未登录） |
| 403 | 禁止访问（权限不足） |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

---

## 二、认证接口

### 2.1 用户登录

**接口说明**: 用户登录系统

**请求 URL**: `/api/auth/login`

**请求方式**: POST

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| username | String | 是 | 用户名 |
| password | String | 是 | 密码 |

**请求示例**:

```json
{
  "username": "admin",
  "password": "123456"
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "userName": "管理员"
  }
}
```

**失败响应**:

```json
{
  "code": 400,
  "message": "用户名或密码错误",
  "data": null
}
```

### 2.2 用户退出

**接口说明**: 用户退出登录

**请求 URL**: `/api/auth/logout`

**请求方式**: POST

**请求参数**: 无

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

### 2.3 获取用户信息

**接口说明**: 获取当前登录用户信息

**请求 URL**: `/api/auth/userInfo`

**请求方式**: GET

**请求参数**: 无

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "username": "admin",
    "realName": "管理员",
    "phone": "13800138000",
    "email": "admin@example.com",
    "role": "admin"
  }
}
```

---

## 三、库存管理接口

### 3.1 获取库存列表

**接口说明**: 分页获取库存列表

**请求 URL**: `/api/inventory/list`

**请求方式**: GET

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| pageNum | Integer | 否 | 页码，默认 1 |
| pageSize | Integer | 否 | 每页数量，默认 10 |
| productName | String | 否 | 商品名称（模糊搜索） |
| warehouseId | Long | 否 | 仓库ID |
| status | String | 否 | 库存状态（normal/warning/out_of_stock） |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "productName": "商品A",
        "productCode": "P001",
        "warehouseName": "一号仓库",
        "quantity": 100,
        "minStock": 10,
        "maxStock": 200,
        "status": "normal",
        "updateTime": "2024-01-01 14:30:00"
      }
    ],
    "total": 100,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

### 3.2 获取库存详情

**接口说明**: 根据ID获取库存详情

**请求 URL**: `/api/inventory/{id}`

**请求方式**: GET

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 库存ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "productId": 1,
    "productName": "商品A",
    "productCode": "P001",
    "warehouseId": 1,
    "warehouseName": "一号仓库",
    "quantity": 100,
    "minStock": 10,
    "maxStock": 200,
    "status": "normal",
    "createTime": "2024-01-01 10:00:00",
    "updateTime": "2024-01-01 14:30:00"
  }
}
```

### 3.3 修改库存

**接口说明**: 修改库存信息

**请求 URL**: `/api/inventory/{id}`

**请求方式**: PUT

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 库存ID |

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| quantity | Integer | 是 | 库存数量 |
| minStock | Integer | 是 | 最低库存 |
| maxStock | Integer | 是 | 最高库存 |
| remark | String | 否 | 备注 |

**请求示例**:

```json
{
  "quantity": 150,
  "minStock": 10,
  "maxStock": 200,
  "remark": "库存调整"
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

### 3.4 删除库存

**接口说明**: 删除库存记录

**请求 URL**: `/api/inventory/{id}`

**请求方式**: DELETE

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 库存ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

### 3.5 获取库存统计

**接口说明**: 获取库存统计数据

**请求 URL**: `/api/inventory/statistics`

**请求方式**: GET

**请求参数**: 无

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "totalInventory": 1000,
    "todayInbound": 150,
    "todayOutbound": 80,
    "warehouseCount": 5
  }
}
```

---

## 四、入库管理接口

### 4.1 获取入库单列表

**接口说明**: 分页获取入库单列表

**请求 URL**: `/api/inbound/list`

**请求方式**: GET

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| pageNum | Integer | 否 | 页码，默认 1 |
| pageSize | Integer | 否 | 每页数量，默认 10 |
| orderNo | String | 否 | 入库单号（模糊搜索） |
| warehouseId | Long | 否 | 仓库ID |
| status | String | 否 | 状态（pending/approved/completed） |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "orderNo": "RK20240101001",
        "warehouseName": "一号仓库",
        "supplierName": "供应商A",
        "totalAmount": 100,
        "totalPrice": 5000.00,
        "status": "approved",
        "createTime": "2024-01-01 14:30:00",
        "operator": "admin"
      }
    ],
    "total": 50,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

### 4.2 获取入库单详情

**接口说明**: 根据ID获取入库单详情

**请求 URL**: `/api/inbound/{id}`

**请求方式**: GET

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 入库单ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "orderNo": "RK20240101001",
    "warehouseId": 1,
    "warehouseName": "一号仓库",
    "supplierId": 1,
    "supplierName": "供应商A",
    "totalAmount": 100,
    "totalPrice": 5000.00,
    "status": "approved",
    "remark": "",
    "items": [
      {
        "productId": 1,
        "productName": "商品A",
        "quantity": 50,
        "unitPrice": 50.00
      }
    ],
    "createTime": "2024-01-01 14:30:00",
    "operator": "admin"
  }
}
```

### 4.3 创建入库单

**接口说明**: 创建新的入库单

**请求 URL**: `/api/inbound`

**请求方式**: POST

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| warehouseId | Long | 是 | 仓库ID |
| supplierId | Long | 是 | 供应商ID |
| remark | String | 否 | 备注 |
| items | Array | 是 | 入库商品列表 |

**items 数组元素结构**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| productId | Long | 是 | 商品ID |
| quantity | Integer | 是 | 数量 |
| unitPrice | BigDecimal | 是 | 单价 |

**请求示例**:

```json
{
  "warehouseId": 1,
  "supplierId": 1,
  "remark": "正常入库",
  "items": [
    {
      "productId": 1,
      "quantity": 50,
      "unitPrice": 50.00
    },
    {
      "productId": 2,
      "quantity": 30,
      "unitPrice": 100.00
    }
  ]
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "创建成功",
  "data": null
}
```

### 4.4 修改入库单

**接口说明**: 修改入库单信息

**请求 URL**: `/api/inbound/{id}`

**请求方式**: PUT

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 入库单ID |

**请求参数**: 同创建入库单

**成功响应**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

### 4.5 删除入库单

**接口说明**: 删除入库单

**请求 URL**: `/api/inbound/{id}`

**请求方式**: DELETE

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 入库单ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

### 4.6 审核入库单

**接口说明**: 审核通过入库单

**请求 URL**: `/api/inbound/{id}/approve`

**请求方式**: POST

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 入库单ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "审核成功",
  "data": null
}
```

---

## 五、出库管理接口

### 5.1 获取出库单列表

**接口说明**: 分页获取出库单列表

**请求 URL**: `/api/outbound/list`

**请求方式**: GET

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| pageNum | Integer | 否 | 页码，默认 1 |
| pageSize | Integer | 否 | 每页数量，默认 10 |
| orderNo | String | 否 | 出库单号（模糊搜索） |
| warehouseId | Long | 否 | 仓库ID |
| status | String | 否 | 状态（pending/approved/completed） |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "orderNo": "CK20240101001",
        "warehouseName": "一号仓库",
        "customerName": "客户A",
        "totalAmount": 30,
        "totalPrice": 1500.00,
        "status": "approved",
        "createTime": "2024-01-01 14:30:00",
        "operator": "admin"
      }
    ],
    "total": 50,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

### 5.2 获取出库单详情

**接口说明**: 根据ID获取出库单详情

**请求 URL**: `/api/outbound/{id}`

**请求方式**: GET

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 出库单ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "orderNo": "CK20240101001",
    "warehouseId": 1,
    "warehouseName": "一号仓库",
    "customerName": "客户A",
    "totalAmount": 30,
    "totalPrice": 1500.00,
    "status": "approved",
    "remark": "",
    "items": [
      {
        "productId": 1,
        "productName": "商品A",
        "quantity": 30,
        "unitPrice": 50.00
      }
    ],
    "createTime": "2024-01-01 14:30:00",
    "operator": "admin"
  }
}
```

### 5.3 创建出库单

**接口说明**: 创建新的出库单

**请求 URL**: `/api/outbound`

**请求方式**: POST

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| warehouseId | Long | 是 | 仓库ID |
| customerName | String | 是 | 客户名称 |
| remark | String | 否 | 备注 |
| items | Array | 是 | 出库商品列表 |

**items 数组元素结构**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| productId | Long | 是 | 商品ID |
| quantity | Integer | 是 | 数量 |
| unitPrice | BigDecimal | 是 | 单价 |

**请求示例**:

```json
{
  "warehouseId": 1,
  "customerName": "客户A",
  "remark": "正常出库",
  "items": [
    {
      "productId": 1,
      "quantity": 30,
      "unitPrice": 50.00
    }
  ]
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "创建成功",
  "data": null
}
```

### 5.4 修改出库单

**接口说明**: 修改出库单信息

**请求 URL**: `/api/outbound/{id}`

**请求方式**: PUT

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 出库单ID |

**请求参数**: 同创建出库单

**成功响应**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

### 5.5 删除出库单

**接口说明**: 删除出库单

**请求 URL**: `/api/outbound/{id}`

**请求方式**: DELETE

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 出库单ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

### 5.6 审核出库单

**接口说明**: 审核通过出库单

**请求 URL**: `/api/outbound/{id}/approve`

**请求方式**: POST

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 出库单ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "审核成功",
  "data": null
}
```

---

## 六、仓库管理接口

### 6.1 获取仓库列表

**接口说明**: 分页获取仓库列表

**请求 URL**: `/api/warehouse/list`

**请求方式**: GET

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| pageNum | Integer | 否 | 页码，默认 1 |
| pageSize | Integer | 否 | 每页数量，默认 10 |
| name | String | 否 | 仓库名称（模糊搜索） |
| status | String | 否 | 状态（enabled/disabled） |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "name": "一号仓库",
        "code": "WH001",
        "address": "北京市朝阳区xxx路",
        "capacity": 10000,
        "usedCapacity": 5000,
        "status": "enabled",
        "createTime": "2024-01-01 10:00:00"
      }
    ],
    "total": 10,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

### 6.2 获取仓库详情

**接口说明**: 根据ID获取仓库详情

**请求 URL**: `/api/warehouse/{id}`

**请求方式**: GET

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 仓库ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "name": "一号仓库",
    "code": "WH001",
    "address": "北京市朝阳区xxx路",
    "capacity": 10000,
    "usedCapacity": 5000,
    "status": "enabled",
    "remark": "",
    "createTime": "2024-01-01 10:00:00",
    "updateTime": "2024-01-01 14:30:00"
  }
}
```

### 6.3 创建仓库

**接口说明**: 创建新的仓库

**请求 URL**: `/api/warehouse`

**请求方式**: POST

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| name | String | 是 | 仓库名称 |
| code | String | 是 | 仓库编码 |
| address | String | 是 | 仓库地址 |
| capacity | Integer | 是 | 仓库容量 |
| remark | String | 否 | 备注 |

**请求示例**:

```json
{
  "name": "一号仓库",
  "code": "WH001",
  "address": "北京市朝阳区xxx路",
  "capacity": 10000,
  "remark": ""
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "创建成功",
  "data": null
}
```

### 6.4 修改仓库

**接口说明**: 修改仓库信息

**请求 URL**: `/api/warehouse/{id}`

**请求方式**: PUT

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 仓库ID |

**请求参数**: 同创建仓库

**成功响应**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

### 6.5 删除仓库

**接口说明**: 删除仓库

**请求 URL**: `/api/warehouse/{id}`

**请求方式**: DELETE

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 仓库ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

---

## 七、供应商管理接口

### 7.1 获取供应商列表

**接口说明**: 分页获取供应商列表

**请求 URL**: `/api/supplier/list`

**请求方式**: GET

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| pageNum | Integer | 否 | 页码，默认 1 |
| pageSize | Integer | 否 | 每页数量，默认 10 |
| name | String | 否 | 供应商名称（模糊搜索） |
| contact | String | 否 | 联系人（模糊搜索） |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "name": "供应商A",
        "code": "SP001",
        "contact": "张三",
        "phone": "13800138000",
        "email": "supplier@example.com",
        "address": "上海市浦东新区xxx路",
        "createTime": "2024-01-01 10:00:00"
      }
    ],
    "total": 20,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

### 7.2 获取供应商详情

**接口说明**: 根据ID获取供应商详情

**请求 URL**: `/api/supplier/{id}`

**请求方式**: GET

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 供应商ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "name": "供应商A",
    "code": "SP001",
    "contact": "张三",
    "phone": "13800138000",
    "email": "supplier@example.com",
    "address": "上海市浦东新区xxx路",
    "remark": "",
    "createTime": "2024-01-01 10:00:00",
    "updateTime": "2024-01-01 14:30:00"
  }
}
```

### 7.3 创建供应商

**接口说明**: 创建新的供应商

**请求 URL**: `/api/supplier`

**请求方式**: POST

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| name | String | 是 | 供应商名称 |
| code | String | 是 | 供应商编码 |
| contact | String | 是 | 联系人 |
| phone | String | 是 | 联系电话 |
| email | String | 否 | 邮箱 |
| address | String | 否 | 地址 |
| remark | String | 否 | 备注 |

**请求示例**:

```json
{
  "name": "供应商A",
  "code": "SP001",
  "contact": "张三",
  "phone": "13800138000",
  "email": "supplier@example.com",
  "address": "上海市浦东新区xxx路",
  "remark": ""
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "创建成功",
  "data": null
}
```

### 7.4 修改供应商

**接口说明**: 修改供应商信息

**请求 URL**: `/api/supplier/{id}`

**请求方式**: PUT

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 供应商ID |

**请求参数**: 同创建供应商

**成功响应**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

### 7.5 删除供应商

**接口说明**: 删除供应商

**请求 URL**: `/api/supplier/{id}`

**请求方式**: DELETE

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 供应商ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

---

## 八、商品管理接口

### 8.1 获取商品列表

**接口说明**: 分页获取商品列表

**请求 URL**: `/api/product/list`

**请求方式**: GET

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| pageNum | Integer | 否 | 页码，默认 1 |
| pageSize | Integer | 否 | 每页数量，默认 10 |
| name | String | 否 | 商品名称（模糊搜索） |
| code | String | 否 | 商品编码（模糊搜索） |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "name": "商品A",
        "code": "P001",
        "category": "电子产品",
        "unit": "个",
        "price": 50.00,
        "specification": "规格描述",
        "createTime": "2024-01-01 10:00:00"
      }
    ],
    "total": 100,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

### 8.2 获取商品详情

**接口说明**: 根据ID获取商品详情

**请求 URL**: `/api/product/{id}`

**请求方式**: GET

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 商品ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "name": "商品A",
    "code": "P001",
    "category": "电子产品",
    "unit": "个",
    "price": 50.00,
    "specification": "规格描述",
    "remark": "",
    "createTime": "2024-01-01 10:00:00",
    "updateTime": "2024-01-01 14:30:00"
  }
}
```

### 8.3 创建商品

**接口说明**: 创建新的商品

**请求 URL**: `/api/product`

**请求方式**: POST

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| name | String | 是 | 商品名称 |
| code | String | 是 | 商品编码 |
| category | String | 是 | 商品类别 |
| unit | String | 是 | 单位 |
| price | BigDecimal | 是 | 单价 |
| specification | String | 否 | 规格 |
| remark | String | 否 | 备注 |

**请求示例**:

```json
{
  "name": "商品A",
  "code": "P001",
  "category": "电子产品",
  "unit": "个",
  "price": 50.00,
  "specification": "规格描述",
  "remark": ""
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "创建成功",
  "data": null
}
```

### 8.4 修改商品

**接口说明**: 修改商品信息

**请求 URL**: `/api/product/{id}`

**请求方式**: PUT

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 商品ID |

**请求参数**: 同创建商品

**成功响应**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

### 8.5 删除商品

**接口说明**: 删除商品

**请求 URL**: `/api/product/{id}`

**请求方式**: DELETE

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 商品ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

---

## 九、用户管理接口

### 9.1 获取用户列表

**接口说明**: 分页获取用户列表

**请求 URL**: `/api/user/list`

**请求方式**: GET

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| pageNum | Integer | 否 | 页码，默认 1 |
| pageSize | Integer | 否 | 每页数量，默认 10 |
| username | String | 否 | 用户名（模糊搜索） |
| role | String | 否 | 角色（admin/operator） |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "username": "admin",
        "realName": "管理员",
        "phone": "13800138000",
        "email": "admin@example.com",
        "role": "admin",
        "status": "enabled",
        "createTime": "2024-01-01 10:00:00"
      }
    ],
    "total": 10,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

### 9.2 获取用户详情

**接口说明**: 根据ID获取用户详情

**请求 URL**: `/api/user/{id}`

**请求方式**: GET

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 用户ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "username": "admin",
    "realName": "管理员",
    "phone": "13800138000",
    "email": "admin@example.com",
    "role": "admin",
    "status": "enabled",
    "createTime": "2024-01-01 10:00:00",
    "updateTime": "2024-01-01 14:30:00"
  }
}
```

### 9.3 创建用户

**接口说明**: 创建新的用户

**请求 URL**: `/api/user`

**请求方式**: POST

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| username | String | 是 | 用户名 |
| password | String | 是 | 密码 |
| realName | String | 是 | 真实姓名 |
| phone | String | 否 | 手机号 |
| email | String | 否 | 邮箱 |
| role | String | 是 | 角色（admin/operator） |

**请求示例**:

```json
{
  "username": "admin",
  "password": "123456",
  "realName": "管理员",
  "phone": "13800138000",
  "email": "admin@example.com",
  "role": "admin"
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "创建成功",
  "data": null
}
```

### 9.4 修改用户

**接口说明**: 修改用户信息

**请求 URL**: `/api/user/{id}`

**请求方式**: PUT

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 用户ID |

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| username | String | 是 | 用户名 |
| password | String | 否 | 密码（不传则不修改） |
| realName | String | 是 | 真实姓名 |
| phone | String | 否 | 手机号 |
| email | String | 否 | 邮箱 |
| role | String | 是 | 角色（admin/operator） |

**成功响应**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

### 9.5 删除用户

**接口说明**: 删除用户

**请求 URL**: `/api/user/{id}`

**请求方式**: DELETE

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 用户ID |

**成功响应**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

### 9.6 重置密码

**接口说明**: 重置用户密码

**请求 URL**: `/api/user/{id}/resetPassword`

**请求方式**: POST

**路径参数**:

| 参数名 | 类型 | 说明 |
| :--- | :--- | :--- |
| id | Long | 用户ID |

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
| :--- | :--- | :--- | :--- |
| password | String | 是 | 新密码 |

**请求示例**:

```json
{
  "password": "654321"
}
```

**成功响应**:

```json
{
  "code": 200,
  "message": "重置成功",
  "data": null
}
```