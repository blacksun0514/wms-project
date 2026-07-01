<template>
  <div class="inventory-manage">
    <div class="page-header">
      <h2>库存管理</h2>
    </div>
    <el-card class="search-card">
      <el-form :model="searchForm" inline class="search-form">
        <el-form-item label="产品图号">
          <el-input v-model="searchForm.productCode" placeholder="请输入产品图号" clearable />
        </el-form-item>
        <el-form-item label="仓库">
          <el-select v-model="searchForm.warehouseId" placeholder="请选择仓库" clearable>
            <el-option v-for="warehouse in warehouseList" :key="warehouse.warehouseId" :label="warehouse.warehouseName" :value="warehouse.warehouseId" />
          </el-select>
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
          <span>库存列表</span>
        </div>
      </template>
      <el-table :data="tableData" border stripe class="data-table">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="productCode" label="产品图号" width="150" />
        <el-table-column prop="batchNo" label="批次号" width="150" />
        <el-table-column prop="warehouseId" label="仓库ID" width="100" />
        <el-table-column prop="stockNum" label="库存数量" width="120" />
        <el-table-column prop="unitPrice" label="入库单价" width="120" />
        <el-table-column prop="stockTime" label="入库时间" width="180" />
        <el-table-column prop="updateTime" label="更新时间" width="180" />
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
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getInventoryList } from '../api/inventory'
import { getWarehouseList } from '../api/warehouse'

const searchForm = reactive({
  productCode: '',
  warehouseId: ''
})

const pagination = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

const tableData = ref([])
const warehouseList = ref([])

const fetchData = async () => {
  try {
    const response = await getInventoryList({
      ...searchForm,
      pageNum: pagination.pageNum,
      pageSize: pagination.pageSize
    })
    if (response.code === 200) {
      tableData.value = response.data.records
      pagination.total = response.data.total
    }
  } catch (error) {
    ElMessage.error('获取库存列表失败')
  }
}

const fetchWarehouses = async () => {
  try {
    const response = await getWarehouseList({ pageSize: 100 })
    if (response.code === 200) {
      warehouseList.value = response.data.records || []
    }
  } catch (error) {
    console.error('获取仓库列表失败', error)
  }
}

const handleSearch = () => {
  pagination.pageNum = 1
  fetchData()
}

const resetSearch = () => {
  searchForm.productCode = ''
  searchForm.warehouseId = ''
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

onMounted(() => {
  fetchData()
  fetchWarehouses()
})
</script>

<style scoped>
.inventory-manage {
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