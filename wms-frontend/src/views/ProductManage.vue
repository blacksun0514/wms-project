<template>
  <div class="product-manage">
    <div class="page-header">
      <h2>产品参数管理</h2>
    </div>
    <el-card class="search-card">
      <el-form :model="searchForm" inline class="search-form">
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
          <span>产品参数列表</span>
          <el-button type="primary" @click="handleCreate">新增产品参数</el-button>
        </div>
      </template>
      <el-table :data="tableData" border stripe class="data-table">
        <el-table-column prop="productCode" label="产品图号" width="180" />
        <el-table-column prop="minStock" label="最低库存(低储)" width="150" />
        <el-table-column prop="maxStock" label="最高库存(高储)" width="150" />
        <el-table-column prop="storeDeadline" label="最大存储天数" width="150" />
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
    <el-dialog v-model="createDialogVisible" title="新增产品参数" width="500px">
      <el-form :model="createForm" :rules="createRules" ref="createFormRef" label-width="120px">
        <el-form-item label="产品图号" prop="productCode">
          <el-input v-model="createForm.productCode" placeholder="请输入产品图号" />
        </el-form-item>
        <el-form-item label="最低库存(低储)" prop="minStock">
          <el-input-number v-model="createForm.minStock" :min="0" />
        </el-form-item>
        <el-form-item label="最高库存(高储)" prop="maxStock">
          <el-input-number v-model="createForm.maxStock" :min="0" />
        </el-form-item>
        <el-form-item label="最大存储天数" prop="storeDeadline">
          <el-input-number v-model="createForm.storeDeadline" :min="1" />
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
import { getProductList, createProduct, updateProduct, deleteProduct } from '../api/product'

const searchForm = reactive({
  productCode: ''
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
  productCode: '',
  minStock: 0,
  maxStock: 0,
  storeDeadline: 30
})

const createRules = {
  productCode: [{ required: true, message: '请输入产品图号', trigger: 'blur' }],
  minStock: [{ required: true, message: '请输入最低库存', trigger: 'blur' }],
  maxStock: [{ required: true, message: '请输入最高库存', trigger: 'blur' }],
  storeDeadline: [{ required: true, message: '请输入最大存储天数', trigger: 'blur' }]
}

const fetchData = async () => {
  try {
    const response = await getProductList({
      ...searchForm,
      pageNum: pagination.pageNum,
      pageSize: pagination.pageSize
    })
    if (response.code === 200) {
      tableData.value = response.data.records
      pagination.total = response.data.total
    }
  } catch (error) {
    ElMessage.error('获取产品参数列表失败')
  }
}

const handleSearch = () => {
  pagination.pageNum = 1
  fetchData()
}

const resetSearch = () => {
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
  ElMessage.info(`查看产品参数: ${row.productCode}`)
}

const handleCreate = () => {
  createForm.productCode = ''
  createForm.minStock = 0
  createForm.maxStock = 0
  createForm.storeDeadline = 30
  createDialogVisible.value = true
}

const submitCreate = async () => {
  if (!createFormRef.value) return
  await createFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        const response = await createProduct(createForm)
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

const handleEdit = (row) => {
  createForm.productCode = row.productCode
  createForm.minStock = row.minStock
  createForm.maxStock = row.maxStock
  createForm.storeDeadline = row.storeDeadline
  createDialogVisible.value = true
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定删除产品参数「${row.productCode}」吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    const response = await deleteProduct(row.productCode)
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
.product-manage {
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