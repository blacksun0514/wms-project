<template>
  <div class="warehouse-manage">
    <div class="page-header">
      <h2>仓库管理</h2>
    </div>
    <el-card class="search-card">
      <el-form :model="searchForm" inline class="search-form">
        <el-form-item label="仓库名称">
          <el-input v-model="searchForm.warehouseName" placeholder="请输入仓库名称" clearable />
        </el-form-item>
        <el-form-item label="仓库类型">
          <el-select v-model="searchForm.typeId" placeholder="请选择类型" clearable>
            <el-option label="原材料仓" :value="1" />
            <el-option label="成品仓" :value="2" />
            <el-option label="半成品仓" :value="3" />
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
          <span>仓库列表</span>
          <el-button type="primary" @click="handleCreate">新增仓库</el-button>
        </div>
      </template>
      <el-table :data="tableData" border stripe class="data-table">
        <el-table-column prop="warehouseId" label="ID" width="80" />
        <el-table-column prop="warehouseName" label="仓库名称" />
        <el-table-column prop="typeId" label="仓库类型" width="120" />
        <el-table-column prop="maxCapacity" label="最大容量" width="120" />
        <el-table-column label="操作" width="180">
          <template #default="scope">
            <el-button type="primary" text size="small" @click="handleView(scope.row)">查看</el-button>
            <el-button type="success" text size="small" @click="handleEdit(scope.row)">编辑</el-button>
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
    <el-dialog v-model="createDialogVisible" title="新增仓库" width="500px">
      <el-form :model="createForm" :rules="createRules" ref="createFormRef" label-width="100px">
        <el-form-item label="仓库名称" prop="warehouseName">
          <el-input v-model="createForm.warehouseName" placeholder="请输入仓库名称" />
        </el-form-item>
        <el-form-item label="仓库类型" prop="typeId">
          <el-select v-model="createForm.typeId" placeholder="请选择仓库类型">
            <el-option label="原材料仓" :value="1" />
            <el-option label="成品仓" :value="2" />
            <el-option label="半成品仓" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="最大容量" prop="maxCapacity">
          <el-input-number v-model="createForm.maxCapacity" :min="1" />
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
import { getWarehouseList, createWarehouse, updateWarehouse, deleteWarehouse } from '../api/warehouse'

const searchForm = reactive({
  warehouseName: '',
  typeId: ''
})

const pagination = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

const tableData = ref([])

const createDialogVisible = ref(false)
const createFormRef = ref(null)
const createForm = reactive({
  warehouseName: '',
  typeId: null,
  maxCapacity: 0
})

const createRules = {
  warehouseName: [{ required: true, message: '请输入仓库名称', trigger: 'blur' }],
  typeId: [{ required: true, message: '请选择仓库类型', trigger: 'change' }],
  maxCapacity: [{ required: true, message: '请输入最大容量', trigger: 'blur' }]
}

const fetchData = async () => {
  try {
    const response = await getWarehouseList({
      ...searchForm,
      pageNum: pagination.pageNum,
      pageSize: pagination.pageSize
    })
    if (response.code === 200) {
      tableData.value = response.data.records
      pagination.total = response.data.total
    }
  } catch (error) {
    ElMessage.error('获取仓库列表失败')
  }
}

const handleSearch = () => {
  pagination.pageNum = 1
  fetchData()
}

const resetSearch = () => {
  searchForm.warehouseName = ''
  searchForm.typeId = ''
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
  ElMessage.info(`查看仓库: ${row.warehouseName}`)
}

const handleCreate = () => {
  createForm.warehouseName = ''
  createForm.typeId = null
  createForm.maxCapacity = 0
  createDialogVisible.value = true
}

const submitCreate = async () => {
  if (!createFormRef.value) return
  await createFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        const response = await createWarehouse(createForm)
        if (response.code === 200) {
          ElMessage.success('创建成功')
          createDialogVisible.value = false
          fetchData()
        } else {
          ElMessage.error(response.message || '创建失败')
        }
      } catch (error) {
        ElMessage.error('创建失败')
      }
    }
  })
}

const handleEdit = async (row) => {
  createForm.warehouseName = row.warehouseName
  createForm.typeId = row.typeId
  createForm.maxCapacity = row.maxCapacity
  createDialogVisible.value = true
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定删除仓库「${row.warehouseName}」吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    const response = await deleteWarehouse(row.warehouseId)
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
})
</script>

<style scoped>
.warehouse-manage {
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