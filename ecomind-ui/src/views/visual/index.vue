<template>
  <div class="visual-page">
    <!-- 顶部标题 -->
    <div class="visual-header">
      <div class="header-decoration left"></div>
      <div class="header-content">
        <h1>碳排放实时监控大屏</h1>
        <p class="update-time">
          <el-icon class="pulse-icon"><CircleCheckFilled /></el-icon>
          数据实时刷新中 · {{ currentTime }}
        </p>
      </div>
      <div class="header-decoration right"></div>
    </div>

    <!-- 顶部 KPI -->
    <el-row :gutter="16" class="visual-kpi-row">
      <el-col :xs="12" :sm="6" v-for="item in kpiData" :key="item.label">
        <div class="visual-kpi">
          <div class="kpi-icon" :style="{ background: item.bgColor, color: item.color }">
            <el-icon :size="24"><component :is="item.icon" /></el-icon>
          </div>
          <div class="kpi-info">
            <div class="kpi-value" :style="{ color: item.color }">{{ item.value }}</div>
            <div class="kpi-label">{{ item.label }}</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 中间图表区 -->
    <el-row :gutter="16" class="visual-chart-row">
      <el-col :xs="24" :lg="8">
        <div class="visual-panel">
          <div class="panel-title">
            <span class="title-dot" style="background: #22C55E;"></span>
            实时碳排监控
          </div>
          <v-chart class="panel-chart" :option="realtimeOption" autoresize />
        </div>
      </el-col>
      <el-col :xs="24" :lg="8">
        <div class="visual-panel">
          <div class="panel-title">
            <span class="title-dot" style="background: #3B82F6;"></span>
            排放源占比
          </div>
          <v-chart class="panel-chart" :option="sourceOption" autoresize />
        </div>
      </el-col>
      <el-col :xs="24" :lg="8">
        <div class="visual-panel">
          <div class="panel-title">
            <span class="title-dot" style="background: #F59E0B;"></span>
            减排目标达成率
          </div>
          <v-chart class="panel-chart" :option="targetOption" autoresize />
        </div>
      </el-col>
    </el-row>

    <!-- 底部区域 -->
    <el-row :gutter="16" class="visual-bottom-row">
      <el-col :xs="24" :lg="16">
        <div class="visual-panel">
          <div class="panel-title">
            <span class="title-dot" style="background: #10B981;"></span>
            分区域碳排放热力图
          </div>
          <v-chart class="panel-chart large" :option="heatmapOption" autoresize />
        </div>
      </el-col>
      <el-col :xs="24" :lg="8">
        <div class="visual-panel">
          <div class="panel-title">
            <span class="title-dot" style="background: #8B5CF6;"></span>
            实时告警
          </div>
          <div class="alert-list">
            <div
              v-for="(alert, index) in alerts"
              :key="index"
              class="alert-item"
              :class="alert.level"
            >
              <div class="alert-time">{{ alert.time }}</div>
              <div class="alert-text">{{ alert.text }}</div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import {
  LineChart, PieChart, BarChart, GaugeChart, HeatmapChart
} from 'echarts/charts'
import {
  GridComponent, TooltipComponent, LegendComponent,
  TitleComponent, DatasetComponent, VisualMapComponent
} from 'echarts/components'
import VChart from 'vue-echarts'
import {
  CircleCheckFilled
} from '@element-plus/icons-vue'

use([
  CanvasRenderer, LineChart, PieChart, BarChart, GaugeChart, HeatmapChart,
  GridComponent, TooltipComponent, LegendComponent,
  TitleComponent, DatasetComponent, VisualMapComponent
])

const currentTime = ref('')
let timer: ReturnType<typeof setInterval>

const updateTime = () => {
  const now = new Date()
  currentTime.value = now.toLocaleString('zh-CN', {
    year: 'numeric', month: '2-digit', day: '2-digit',
    hour: '2-digit', minute: '2-digit', second: '2-digit'
  })
}

onMounted(() => {
  updateTime()
  timer = setInterval(updateTime, 1000)
})

onUnmounted(() => {
  clearInterval(timer)
})

const kpiData = [
  { label: '实时排放(tCO₂e/h)', value: '128.5', icon: 'TrendCharts', color: '#22C55E', bgColor: 'rgba(34, 197, 94, 0.15)' },
  { label: '今日累计(tCO₂e)', value: '2,856', icon: 'Coin', color: '#3B82F6', bgColor: 'rgba(59, 130, 246, 0.15)' },
  { label: '活跃监测点', value: '36', icon: 'OfficeBuilding', color: '#F59E0B', bgColor: 'rgba(245, 158, 11, 0.15)' },
  { label: '异常告警', value: '2', icon: 'FirstAidKit', color: '#EF4444', bgColor: 'rgba(239, 68, 68, 0.15)' }
]

const realtimeOption = ref({
  grid: { top: 10, right: 10, bottom: 20, left: 40 },
  xAxis: {
    type: 'category',
    data: ['08:00', '10:00', '12:00', '14:00', '16:00', '18:00', '20:00'],
    axisLine: { lineStyle: { color: '#1E4976' } },
    axisLabel: { color: '#90CAF9', fontSize: 11 }
  },
  yAxis: {
    type: 'value',
    splitLine: { lineStyle: { color: '#1E4976' } },
    axisLabel: { color: '#90CAF9', fontSize: 11 }
  },
  series: [{
    type: 'line',
    smooth: true,
    data: [95, 118, 142, 128, 135, 148, 128],
    itemStyle: { color: '#22C55E' },
    areaStyle: {
      color: {
        type: 'linear', x: 0, y: 0, x2: 0, y2: 1,
        colorStops: [
          { offset: 0, color: 'rgba(34, 197, 94, 0.4)' },
          { offset: 1, color: 'rgba(34, 197, 94, 0.02)' }
        ]
      }
    }
  }]
})

const sourceOption = ref({
  tooltip: { trigger: 'item' },
  legend: { top: 'center', left: '0', orient: 'vertical', textStyle: { color: '#90CAF9', fontSize: 11 } },
  series: [{
    type: 'pie',
    radius: ['45%', '70%'],
    center: ['65%', '50%'],
    itemStyle: { borderRadius: 4, borderColor: '#132f4c', borderWidth: 2 },
    label: { show: false },
    data: [
      { value: 35, name: '电力', itemStyle: { color: '#22C55E' } },
      { value: 25, name: '燃料', itemStyle: { color: '#3B82F6' } },
      { value: 20, name: '工艺', itemStyle: { color: '#F59E0B' } },
      { value: 12, name: '运输', itemStyle: { color: '#8B5CF6' } },
      { value: 8, name: '其他', itemStyle: { color: '#EC4899' } }
    ]
  }]
})

const targetOption = ref({
  series: [
    {
      type: 'gauge',
      startAngle: 200,
      endAngle: -20,
      min: 0,
      max: 100,
      splitNumber: 10,
      radius: '90%',
      center: ['50%', '55%'],
      itemStyle: { color: '#22C55E' },
      progress: { show: true, width: 12 },
      pointer: { show: false },
      axisLine: { lineStyle: { width: 12, color: [[1, '#1E4976']] } },
      axisTick: { show: false },
      splitLine: { length: 8, lineStyle: { width: 1, color: '#1E4976' } },
      axisLabel: { distance: 12, color: '#90CAF9', fontSize: 10 },
      title: { show: true, offsetCenter: [0, '30%'], fontSize: 12, color: '#90CAF9' },
      detail: {
        valueAnimation: true,
        fontSize: 28,
        fontWeight: 'bold',
        offsetCenter: [0, '-10%'],
        color: '#22C55E',
        formatter: '{value}%'
      },
      data: [{ value: 78.5, name: '年度减排目标' }]
    }
  ]
})

const heatmapOption = ref({
  tooltip: { position: 'top' },
  grid: { top: 10, right: 20, bottom: 30, left: 60 },
  xAxis: {
    type: 'category',
    data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日'],
    axisLine: { lineStyle: { color: '#1E4976' } },
    axisLabel: { color: '#90CAF9' }
  },
  yAxis: {
    type: 'category',
    data: ['制造中心', '研发中心', '物流中心', '办公区', '数据中心'],
    axisLine: { lineStyle: { color: '#1E4976' } },
    axisLabel: { color: '#90CAF9' }
  },
  visualMap: {
    min: 0,
    max: 100,
    calculable: true,
    orient: 'horizontal',
    left: 'center',
    bottom: 0,
    inRange: { color: ['#0a1929', '#1e3a5f', '#3B82F6', '#F59E0B', '#EF4444'] },
    textStyle: { color: '#90CAF9' }
  },
  series: [{
    type: 'heatmap',
    data: [
      [0, 0, 85], [0, 1, 45], [0, 2, 62], [0, 3, 30], [0, 4, 95],
      [1, 0, 78], [1, 1, 50], [1, 2, 55], [1, 3, 28], [1, 4, 88],
      [2, 0, 92], [2, 1, 42], [2, 2, 70], [2, 3, 35], [2, 4, 100],
      [3, 0, 80], [3, 1, 48], [3, 2, 58], [3, 3, 32], [3, 4, 90],
      [4, 0, 88], [4, 1, 55], [4, 2, 65], [4, 3, 38], [4, 4, 85],
      [5, 0, 60], [5, 1, 30], [5, 2, 40], [5, 3, 20], [5, 4, 70],
      [6, 0, 55], [6, 1, 25], [6, 2, 35], [6, 3, 15], [6, 4, 65]
    ],
    label: { show: true, color: '#fff', fontSize: 10 },
    itemStyle: { borderColor: '#132f4c', borderWidth: 1 }
  }]
})

const alerts = [
  { time: '14:32:05', text: '制造中心A区排放浓度超过阈值 15%', level: 'danger' },
  { time: '14:28:12', text: '数据中心PUE值异常升高至 1.85', level: 'warning' },
  { time: '14:15:33', text: '物流中心柴油消耗量较昨日增加 8%', level: 'warning' },
  { time: '13:55:18', text: '系统检测到新的排放源接入', level: 'info' },
  { time: '13:42:07', text: '办公区空调能耗优化建议已生成', level: 'info' },
  { time: '13:20:45', text: '制造中心B区减排目标提前达成', level: 'success' }
]
</script>

<style scoped lang="scss">
@use '@/styles/variables.scss' as *;

.visual-page {
  background: #0a1929;
  min-height: calc(100vh - 60px);
  margin: -24px;
  padding: 20px;
  color: #fff;
}

.visual-header {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
  position: relative;

  .header-decoration {
    flex: 1;
    height: 2px;
    background: linear-gradient(90deg, transparent, #22C55E, transparent);
    opacity: 0.6;

    &.left {
      margin-right: 20px;
    }

    &.right {
      margin-left: 20px;
    }
  }

  .header-content {
    text-align: center;

    h1 {
      font-size: 26px;
      font-weight: 700;
      margin: 0 0 6px;
      letter-spacing: 2px;
      background: linear-gradient(90deg, #4ADE80, #22C55E, #16A34A);
      -webkit-background-clip: text;
      -webkit-text-fill-color: transparent;
    }

    .update-time {
      font-size: 13px;
      color: #90CAF9;
      margin: 0;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 6px;

      .pulse-icon {
        color: #22C55E;
        animation: pulse 2s ease-in-out infinite;
      }
    }
  }
}

@keyframes pulse {
  0%, 100% { opacity: 1; }
  50% { opacity: 0.4; }
}

.visual-kpi-row {
  margin-bottom: 16px;

  .visual-kpi {
    background: #132f4c;
    border: 1px solid #1e4976;
    border-radius: $radius-lg;
    padding: 16px 20px;
    display: flex;
    align-items: center;
    gap: 14px;
    transition: all 0.3s ease;

    &:hover {
      border-color: #22C55E;
      box-shadow: 0 0 16px rgba(34, 197, 94, 0.15);
    }

    .kpi-icon {
      width: 44px;
      height: 44px;
      border-radius: 10px;
      display: flex;
      align-items: center;
      justify-content: center;
    }

    .kpi-info {
      .kpi-value {
        font-size: 22px;
        font-weight: 700;
        line-height: 1.2;
      }

      .kpi-label {
        font-size: 12px;
        color: #90CAF9;
        margin-top: 4px;
      }
    }
  }
}

.visual-chart-row,
.visual-bottom-row {
  margin-bottom: 16px;
}

.visual-panel {
  background: #132f4c;
  border: 1px solid #1e4976;
  border-radius: $radius-lg;
  padding: 16px;
  height: 100%;

  .panel-title {
    font-size: 15px;
    font-weight: 600;
    color: #E2E8F0;
    margin-bottom: 12px;
    display: flex;
    align-items: center;
    gap: 8px;

    .title-dot {
      width: 8px;
      height: 8px;
      border-radius: 50%;
      display: inline-block;
    }
  }

  .panel-chart {
    width: 100%;
    height: 220px;

    &.large {
      height: 280px;
    }
  }
}

.alert-list {
  .alert-item {
    padding: 10px 0;
    border-bottom: 1px solid #1e4976;
    font-size: 13px;

    &:last-child {
      border-bottom: none;
    }

    .alert-time {
      color: #64748B;
      font-size: 12px;
      margin-bottom: 4px;
      font-family: monospace;
    }

    .alert-text {
      color: #E2E8F0;
      line-height: 1.5;
    }

    &.danger .alert-text {
      color: #FCA5A5;
    }

    &.warning .alert-text {
      color: #FCD34D;
    }

    &.success .alert-text {
      color: #86EFAC;
    }
  }
}

@media (max-width: 768px) {
  .visual-page {
    margin: -16px;
    padding: 12px;
  }

  .visual-header h1 {
    font-size: 18px;
  }

  .visual-kpi {
    margin-bottom: 12px;
  }
}
</style>
