<template>
  <div class="dashboard">
    <div class="page-header">
      <h2>数据看板</h2>
      <p>欢迎回来，{{ userName }}</p>
    </div>
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-header">
            <div class="stat-icon blue">
              <el-icon size="28"><Box /></el-icon>
            </div>
          </div>
          <div class="stat-body">
            <div class="stat-value">{{ statistics.totalInventory }}</div>
            <div class="stat-label">库存总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-header">
            <div class="stat-icon green">
              <el-icon size="28"><Download /></el-icon>
            </div>
          </div>
          <div class="stat-body">
            <div class="stat-value">{{ statistics.todayInbound || 0 }}</div>
            <div class="stat-label">今日入库</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-header">
            <div class="stat-icon orange">
              <el-icon size="28"><Upload /></el-icon>
            </div>
          </div>
          <div class="stat-body">
            <div class="stat-value">{{ statistics.todayOutbound || 0 }}</div>
            <div class="stat-label">今日出库</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-header">
            <div class="stat-icon red">
              <el-icon size="28"><HomeFilled /></el-icon>
            </div>
          </div>
          <div class="stat-body">
            <div class="stat-value">{{ statistics.warehouseCount || 0 }}</div>
            <div class="stat-label">仓库数量</div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" class="charts-row">
      <el-col :span="16">
        <el-card class="chart-card">
          <template #header>
            <span class="card-title">库存趋势</span>
          </template>
          <div ref="trendChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="chart-card">
          <template #header>
            <span class="card-title">库存分布</span>
          </template>
          <div ref="pieChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" class="lists-row">
      <el-col :span="12">
        <el-card class="list-card">
          <template #header>
            <span class="card-title">最近入库记录</span>
            <el-button type="text" @click="$router.push('/inbound/manage')">查看全部</el-button>
          </template>
          <div class="record-list">
            <div v-for="item in recentInbound" :key="item.orderNo" class="record-item">
              <div class="record-info">
                <div class="record-no">{{ item.productCode }}</div>
                <div class="record-time">{{ item.createTime }}</div>
              </div>
              <div class="record-amount">
                <span class="amount-value">{{ item.num }}</span>
                <span class="amount-unit">件</span>
              </div>
            </div>
            <div v-if="recentInbound.length === 0" class="empty-record">
              <el-icon size="32" color="#94a3b8"><Document /></el-icon>
              <p>暂无入库记录</p>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="list-card">
          <template #header>
            <span class="card-title">最近出库记录</span>
            <el-button type="text" @click="$router.push('/outbound/manage')">查看全部</el-button>
          </template>
          <div class="record-list">
            <div v-for="item in recentOutbound" :key="item.orderNo" class="record-item">
              <div class="record-info">
                <div class="record-no">{{ item.productCode }}</div>
                <div class="record-time">{{ item.createTime }}</div>
              </div>
              <div class="record-amount">
                <span class="amount-value">{{ item.num }}</span>
                <span class="amount-unit">件</span>
              </div>
            </div>
            <div v-if="recentOutbound.length === 0" class="empty-record">
              <el-icon size="32" color="#94a3b8"><Document /></el-icon>
              <p>暂无出库记录</p>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { Box, Download, Upload, HomeFilled, Document } from '@element-plus/icons-vue'
import { getInventoryStatistics, getInventoryList } from '../api/inventory'
import { getInboundList } from '../api/inbound'
import { getOutboundList } from '../api/outbound'

const userName = ref(localStorage.getItem('realName') || localStorage.getItem('username') || '管理员')

const statistics = ref({
  totalInventory: 0,
  todayInbound: 0,
  todayOutbound: 0,
  warehouseCount: 0
})

const recentInbound = ref([])
const recentOutbound = ref([])
const inventoryData = ref([])

const trendChartRef = ref(null)
const pieChartRef = ref(null)
let trendChart = null
let pieChart = null

const fetchStatistics = async () => {
  try {
    const response = await getInventoryStatistics()
    if (response.code === 200) {
      statistics.value = { ...statistics.value, ...response.data }
    }
  } catch (error) {
    console.error('获取统计数据失败', error)
  }
}

const fetchInventoryData = async () => {
  try {
    const response = await getInventoryList({ pageNum: 1, pageSize: 100 })
    if (response.code === 200) {
      inventoryData.value = response.data.records || []
      await nextTick()
      renderCharts()
    }
  } catch (error) {
    console.error('获取库存数据失败', error)
    await nextTick()
    renderCharts()
  }
}

const fetchRecentInbound = async () => {
  try {
    const response = await getInboundList({ pageNum: 1, pageSize: 5 })
    if (response.code === 200) {
      recentInbound.value = response.data.records || []
    }
  } catch (error) {
    console.error('获取入库记录失败', error)
  }
}

const fetchRecentOutbound = async () => {
  try {
    const response = await getOutboundList({ pageNum: 1, pageSize: 5 })
    if (response.code === 200) {
      recentOutbound.value = response.data.records || []
    }
  } catch (error) {
    console.error('获取出库记录失败', error)
  }
}

const renderCharts = () => {
  renderTrendChart()
  renderPieChart()
}

const renderTrendChart = () => {
  if (!trendChartRef.value) return
  if (trendChart) trendChart.dispose()
  trendChart = echarts.init(trendChartRef.value)

  const hasData = inventoryData.value.length > 0
  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'shadow' }
    },
    grid: { left: '3%', right: '4%', bottom: '3%', top: '15%', containLabel: true },
    xAxis: {
      type: 'category',
      data: hasData ? inventoryData.value.map(item => item.productCode || '未知') : ['暂无数据'],
      axisLabel: { rotate: 30, fontSize: 12 }
    },
    yAxis: {
      type: 'value',
      name: '库存数量',
      minInterval: 1
    },
    series: [{
      name: '库存数量',
      type: 'bar',
      data: hasData ? inventoryData.value.map(item => item.stockNum || 0) : [0],
      itemStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: '#409eff' },
          { offset: 1, color: '#79bbff' }
        ]),
        borderRadius: [4, 4, 0, 0]
      },
      barMaxWidth: 50,
      label: {
        show: true,
        position: 'top',
        color: '#333',
        fontSize: 12
      }
    }]
  }

  if (!hasData) {
    option.yAxis.max = 1
    option.series[0].label.show = false
  }

  trendChart.setOption(option)
}

const renderPieChart = () => {
  if (!pieChartRef.value) return
  if (pieChart) pieChart.dispose()
  pieChart = echarts.init(pieChartRef.value)

  const hasData = inventoryData.value.length > 0
  let pieData = []

  if (hasData) {
    const productMap = {}
    inventoryData.value.forEach(item => {
      const key = item.productCode || '未知'
      if (!productMap[key]) productMap[key] = 0
      productMap[key] += (item.stockNum || 0)
    })
    pieData = Object.entries(productMap).map(([name, value]) => ({ name, value }))
  }

  const option = {
    tooltip: {
      trigger: 'item',
      formatter: '{b}: {c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      right: 10,
      top: 'center',
      textStyle: { fontSize: 12 }
    },
    series: [{
      type: 'pie',
      radius: ['45%', '70%'],
      center: ['40%', '50%'],
      avoidLabelOverlap: false,
      itemStyle: {
        borderRadius: 4,
        borderColor: '#fff',
        borderWidth: 2
      },
      label: {
        show: hasData,
        formatter: '{b}\n{d}%'
      },
      emphasis: {
        label: { show: true, fontSize: 14, fontWeight: 'bold' }
      },
      data: hasData ? pieData : [{ name: '暂无数据', value: 1, itemStyle: { color: '#e2e8f0' } }]
    }]
  }

  if (!hasData) {
    option.series[0].label.show = false
    option.series[0].silent = true
  }

  pieChart.setOption(option)
}

const handleResize = () => {
  if (trendChart) trendChart.resize()
  if (pieChart) pieChart.resize()
}

onMounted(() => {
  fetchStatistics()
  fetchInventoryData()
  fetchRecentInbound()
  fetchRecentOutbound()
  window.addEventListener('resize', handleResize)
})
</script>

<style scoped>
.dashboard {
  padding: 0;
}

.page-header {
  margin-bottom: 24px;
}

.page-header h2 {
  font-size: 24px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 4px;
}

.page-header p {
  font-size: 14px;
  color: #64748b;
}

.stats-row {
  margin-bottom: 20px;
}

.stat-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.stat-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-icon.blue {
  background-color: #e0f2fe;
  color: #0ea5e9;
}

.stat-icon.green {
  background-color: #dcfce7;
  color: #22c55e;
}

.stat-icon.orange {
  background-color: #fff7ed;
  color: #f97316;
}

.stat-icon.red {
  background-color: #fee2e2;
  color: #ef4444;
}

.stat-value {
  font-size: 32px;
  font-weight: 700;
  color: #1e293b;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #64748b;
}

.charts-row {
  margin-bottom: 20px;
}

.chart-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.card-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
}

.chart-container {
  width: 100%;
  height: 300px;
}

.lists-row {
  margin-bottom: 20px;
}

.list-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.record-list {
  padding: 8px 0;
  max-height: 320px;
  overflow-y: auto;
}

.record-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 14px 0;
  border-bottom: 1px solid #f1f5f9;
}

.record-item:last-child {
  border-bottom: none;
}

.empty-record {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 40px 0;
  color: #94a3b8;
}

.empty-record p {
  margin-top: 8px;
  font-size: 14px;
}

.record-info {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.record-no {
  font-size: 14px;
  font-weight: 500;
  color: #1e293b;
}

.record-time {
  font-size: 12px;
  color: #94a3b8;
}

.record-amount {
  display: flex;
  align-items: baseline;
  gap: 2px;
}

.amount-value {
  font-size: 18px;
  font-weight: 600;
  color: #409eff;
}

.amount-unit {
  font-size: 12px;
  color: #64748b;
}
</style>
