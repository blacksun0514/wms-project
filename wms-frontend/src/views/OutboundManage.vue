<template>
  <div class="outbound-manage">
    <div class="page-header">
      <h2>出库管理</h2>
    </div>
    <el-card class="search-card">
      <el-form :model="searchForm" inline class="search-form">
        <el-form-item label="出库单号">
          <el-input v-model="searchForm.orderNo" placeholder="请输入出库单号" clearable />
        </el-form-item>
        <el-form-item label="仓库">
          <el-select v-model="searchForm.warehouseId" placeholder="请选择仓库" clearable>
            <el-option v-for="warehouse in warehouseList" :key="warehouse.warehouseId" :label="warehouse.warehouseName" :value="warehouse.warehouseId" />
          </el-select>
        </el-form-item>
        <el-form-item label="产品图号">
          <el-input v-model="searchForm.productCode" placeholder="请输入产品图号" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
    <el-card class="table-card">
      <template #header>
        <div class="table-header">
          <span>出库单列表</span>
          <el-button type="primary" @click="handleCreate">新增出库单</el-button>
        </div>
      </template>
      <el-table :data="tableData" border stripe class="data-table">
        <el-table-column prop="orderNo" label="出库单号" width="180" />
        <el-table-column prop="warehouseId" label="仓库ID" width="100" />
        <el-table-column prop="productCode" label="产品图号" width="150" />
        <el-table-column prop="num" label="出库数量" width="120" />
        <el-table-column prop="price" label="出库单价" width="120" />
        <el-table-column prop="batchNo" label="对应入库批次" width="150" />
        <el-table-column prop="outType" label="出库类型" width="120">
          <template #default="scope">
            <el-tag :type="scope.row.outType === '领料出库' ? 'primary' : 'success'">
              {{ scope.row.outType }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="updateTime" label="更新时间" width="180" />
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button type="primary" text size="small" @click="handleView(scope.row)">查看</el-button>
            <el-button type="danger" text size="small" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        v-model:current-page="pagination.pageNum"
        v-model:page-size="pagination.pageSize"
        :total="pagination.total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        class="pagination"
      />
    </el-card>
    <el-dialog v-model="createDialogVisible" title="新增出库单" width="500px">
      <el-form :model="createForm" :rules="createRules" ref="createFormRef" label-width="100px">
        <el-form-item label="仓库" prop="warehouseId">
          <el-select v-model="createForm.warehouseId" placeholder="请选择仓库">
            <el-option v-for="warehouse in warehouseList" :key="warehouse.warehouseId" :label="warehouse.warehouseName" :value="warehouse.warehouseId" />
          </el-select>
        </el-form-item>
        <el-form-item label="产品图号" prop="productCode">
          <el-select v-model="createForm.productCode" placeholder="请选择产品">
            <el-option v-for="product in productList" :key="product.productCode" :label="product.productCode" :value="product.productCode" />
          </el-select>
        </el-form-item>
        <el-form-item label="出库数量" prop="num">
          <el-input-number v-model="createForm.num" :min="1" />
        </el-form-item>
        <el-form-item label="出库单价" prop="price">
          <el-input-number v-model="createForm.price" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="出库类型" prop="outType">
          <el-select v-model="createForm.outType" placeholder="请选择出库类型">
            <el-option label="领料出库" value="领料出库" />
            <el-option label="销售出库" value="销售出库" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="createDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitCreate">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getOutboundList, createOutbound, deleteOutbound } from '../api/outbound'
import { getWarehouseList } from '../api/warehouse'
import { getProductList } from '../api/product'

const searchForm = reactive({
  orderNo: '',
  warehouseId: '',
  productCode: ''
})

const pagination = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

const tableData = ref([])
const warehouseList = ref([])
const productList = ref([])

const createDialogVisible = ref(false)
const createFormRef = ref(null)
const createForm = reactive({
  warehouseId: '',
  productCode: '',
  num: 0,
  price: 0,
  outType: '领料出库'
})

const createRules = {
  warehouseId: [{ required: true, message: '请选择仓库', trigger: 'change' }],
  productCode: [{ required: true, message: '请选择产品', trigger: 'change' }],
  num: [{ required: true, message: '请输入出库数量', trigger: 'blur' }],
  price: [{ required: true, message: '请输入出库单价', trigger: 'blur' }],
  outType: [{ required: true, message: '请选择出库类型', trigger: 'change' }]
}

const fetchData = async () => {
  try {
    const response = await getOutboundList({
      ...searchForm,
      pageNum: pagination.pageNum,
      pageSize: pagination.pageSize
    })
    if (response.code === 200) {
      tableData.value = response.data.records
      pagination.total = response.data.total
    }
  } catch (error) {
    ElMessage.error('获取出库单列表失败')
  }
}

const fetchWarehouses = async () => {
  try {
    const response = await getWarehouseList({ pageSize: 100 })
    warehouseList.value = response.data.records || []
  } catch (error) {
    console.error('获取仓库列表失败', error)
  }
}

const fetchProducts = async () => {
  try {
    const response = await getProductList({ pageSize: 200 })
    productList.value = response.data.records || []
  } catch (error) {
    console.error('获取商品列表失败', error)
  }
}

const handleSearch = () => {
  pagination.pageNum = 1
  fetchData()
}

const resetSearch = () => {
  searchForm.orderNo = ''
  searchForm.warehouseId = ''
  searchForm.productCode = ''
  pagination.pageNum = 1
  fetchData()
}

const handleSizeChange = (size) => {
  pagination.pageSize = size
  fetchData()
}

const handleCurrentChange = (page) => {
  pagination.pageNum = page
  fetchData()
}

const handleView = (row) => {
  ElMessage.info(`查看出库单: ${row.orderNo}`)
}

const handleCreate = () => {
  createForm.warehouseId = ''
  createForm.productCode = ''
  createForm.num = 0
  createForm.price = 0
  createForm.outType = '领料出库'
  createDialogVisible.value = true
}

const submitCreate = async () => {
  if (!createFormRef.value) return
  await createFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        const response = await createOutbound(createForm)
        if (response.code === 200) {
          ElMessage.success('创建成功')
          createDialogVisible.value = false
          fetchData()
        } else {
          ElMessage.error(response.message || '创建失败')
        }
      } catch (error) {
        ElMessage.error(error.message || '创建失败')
      }
    }
  })
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定删除出库单「${row.orderNo}」吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    const response = await deleteOutbound(row.orderNo)
    if (response.code === 200) {
      ElMessage.success('删除成功')
      fetchData()
    } else {
      ElMessage.error(response.message || '删除失败')
    }
  } catch (error) {
    ElMessage.info('已取消删除')
  }
}

onMounted(() => {
  fetchData()
  fetchWarehouses()
  fetchProducts()
})
</script>

<style scoped>
.outbound-manage {
  padding: 0;
}

.page-header {
  margin-bottom: 24px;
}

.page-header h2 {
  font-size: 24px;
  font-weight: 600;
  color: #1e293b;
}

.search-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 20px;
}

.search-form {
  padding: 16px 0;
}

.table-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.table-header span {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
}

.data-table {
  margin-top: 16px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>