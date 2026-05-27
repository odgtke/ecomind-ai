<template>
  <div class="dashboard">
    <!-- KPI 卡片 -->
    <el-row :gutter="20">
      <el-col
        :xs="24" :sm="12" :md="12" :lg="6"
        v-for="item in kpiList" :key="item.title"
      >
        <div class="kpi-card">
          <div class="kpi-title">{{ item.title }}</div>
          <div class="kpi-value" :style="{ color: item.color }">
            {{ item.value }}
            <span class="kpi-unit">{{ item.unit }}</span>
          </div>
          <div class="kpi-trend" :class="item.trendType">
            <el-icon v-if="item.trendType === 'up'"><ArrowUp /></el-icon>
            <el-icon v-else-if="item.trendType === 'down'"><ArrowDown /></el-icon>
            <el-icon v-else><Minus /></el-icon>
            <span>{{ Math.abs(item.trend) }}%</span>
            <span class="kpi-trend-label">较上月</span>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="mt-5">
      <el-col :xs="24" :lg="16">
        <el-card shadow="never" class="chart-card">
          <template #header>
            <div class="card-header">
              <span>碳排放趋势</span>
              <el-radio-group v-model="trendPeriod" size="small">
                <el-radio-button label="week">本周</el-radio-button>
                <el-radio-button label="month">本月</el-radio-button>
                <el-radio-button label="year">本年</el-radio-button>
              </el-radio-group>
            </div>
          </template>
          <v-chart class="chart-container" :option="trendChartOption" autoresize />
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="8">
        <el-card shadow="never" class="chart-card">
          <template #header>
            <div class="card-header">
              <span>排放结构</span>
            </div>
          </template>
          <v-chart class="chart-container" :option="pieChartOption" autoresize />
        </el-card>
      </el-col>
    </el-row>

    <!-- 底部区域 -->
    <el-row :gutter="20" class="mt-5">
      <el-col :xs="24" :lg="12">
        <el-card shadow="never" class="chart-card">
          <template #header>
            <div class="card-header">
              <span>减排目标进度</span>
            </div>
          </template>
          <v-chart class="chart-container" :option="progressChartOption" autoresize />
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="12">
        <el-card shadow="never">
          <template #header>
            <div class="card-header">
              <span>近期告警</span>
              <el-button link type="primary" size="small">查看全部</el-button>
            </div>
          </template>
          <div class="alert-list">
            <div
              v-for="(alert, index) in alertList" :key="index"
              class="alert-item"
            >
              <div class="alert-icon" :class="alert.level">
                <el-icon v-if="alert.level === 'danger'"><WarningFilled /></el-icon>
                <el-icon v-else-if="alert.level === 'warning'"><Warning /></el-icon>
                <el-icon v-else><InfoFilled /></el-icon>
              </div>
              <div class="alert-content">
                <div class="alert-title">{{ alert.title }}</div>
                <div class="alert-time">{{ alert.time }}</div>
              </div>
              <el-tag :type="alert.level === 'danger' ? 'danger' : alert.level" size="small">
                {{ alert.levelText }}
              </el-tag>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import { LineChart, PieChart, BarChart } from 'echarts/charts'
import {
  GridComponent, TooltipComponent, LegendComponent,
  TitleComponent, DatasetComponent
} from 'echarts/components'
import VChart from 'vue-echarts'
import { ArrowUp, ArrowDown, Minus, WarningFilled, Warning, InfoFilled } from '@element-plus/icons-vue'
import type { KpiData } from '@/types'

use([
  CanvasRenderer, LineChart, PieChart, BarChart,
  GridComponent, TooltipComponent, LegendComponent,
  TitleComponent, DatasetComponent
])

const trendPeriod = ref('month')

const kpiList = ref<KpiData[]>([
  { title: '总碳排放量', value: '12,458.3', unit: 'tCO₂e', trend: 5.2, trendType: 'down', color: '#10B981' },
  { title: '减排进度', value: '23.5', unit: '%', trend: 2.1, trendType: 'up', color: '#22C55E' },
  { title: '能耗强度', value: '0.45', unit: 'tCO₂e/万元', trend: 1.8, trendType: 'down', color: '#F59E0B' },
  { title: '合规报告', value: '8', unit: '份', trend: 0, trendType: 'neutral', color: '#3B82F6' }
])

const trendChartOption = computed(() => ({
  tooltip: { trigger: 'axis' },
  legend: { data: ['实际排放', '目标排放'], bottom: 0 },
  grid: { left: '3%', right: '4%', bottom: '12%', top: '8%', containLabel: true },
  xAxis: {
    type: 'category',
    data: ['1月', '2月', '3月', '4月', '5月', '6月'],
    axisLine: { lineStyle: { color: '#E2E8F0' } },
    axisLabel: { color: '#64748B' }
  },
  yAxis: {
    type: 'value',
    axisLine: { show: false },
    splitLine: { lineStyle: { color: '#F1F5F9' } },
    axisLabel: { color: '#64748B' }
  },
  series: [
    {
      name: '实际排放',
      type: 'line',
      smooth: true,
      data: [1200, 1180, 1150, 1120, 1080, 1050],
      itemStyle: { color: '#22C55E' },
      areaStyle: {
        color: {
          type: 'linear',
          x: 0, y: 0, x2: 0, y2: 1,
          colorStops: [
            { offset: 0, color: 'rgba(34, 197, 94, 0.2)' },
            { offset: 1, color: 'rgba(34, 197, 94, 0.02)' }
          ]
        }
      }
    },
    {
      name: '目标排放',
      type: 'line',
      smooth: true,
      data: [1250, 1200, 1150, 1100, 1050, 1000],
      itemStyle: { color: '#3B82F6' },
      lineStyle: { type: 'dashed' }
    }
  ]
}))

const pieChartOption = computed(() => ({
  tooltip: { trigger: 'item' },
  legend: { orient: 'vertical', left: 'left', top: 'center' },
  series: [
    {
      type: 'pie',
      radius: ['40%', '70%'],
      center: ['65%', '50%'],
      avoidLabelOverlap: false,
      itemStyle: { borderRadius: 6, borderColor: '#fff', borderWidth: 2 },
      label: { show: false },
      data: [
        { value: 3500, name: '范围一（直接）', itemStyle: { color: '#22C55E' } },
        { value: 4800, name: '范围二（间接）', itemStyle: { color: '#3B82F6' } },
        { value: 2600, name: '范围三（价值链）', itemStyle: { color: '#F59E0B' } },
        { value: 1500, name: '其他', itemStyle: { color: '#8B5CF6' } }
      ]
    }
  ]
}))

const progressChartOption = computed(() => ({
  tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
  grid: { left: '3%', right: '4%', bottom: '3%', top: '3%', containLabel: true },
  xAxis: {
    type: 'value',
    max: 100,
    axisLabel: { formatter: '{value}%', color: '#64748B' },
    splitLine: { lineStyle: { color: '#F1F5F9' } }
  },
  yAxis: {
    type: 'category',
    data: ['制造中心', '研发中心', '物流中心', '办公区域', '数据中心'],
    axisLine: { show: false },
    axisTick: { show: false },
    axisLabel: { color: '#475569' }
  },
  series: [
    {
      type: 'bar',
      data: [
        { value: 78, itemStyle: { color: '#22C55E', borderRadius: [0, 4, 4, 0] } },
        { value: 65, itemStyle: { color: '#3B82F6', borderRadius: [0, 4, 4, 0] } },
        { value: 45, itemStyle: { color: '#F59E0B', borderRadius: [0, 4, 4, 0] } },
        { value: 92, itemStyle: { color: '#10B981', borderRadius: [0, 4, 4, 0] } },
        { value: 35, itemStyle: { color: '#EF4444', borderRadius: [0, 4, 4, 0] } }
      ],
      barWidth: 20,
      label: {
        show: true,
        position: 'right',
        formatter: '{c}%',
        color: '#475569'
      }
    }
  ]
}))

const alertList = [
  { title: '制造中心碳排放超标 12%', time: '10分钟前', level: 'danger', levelText: '紧急' },
  { title: '数据中心能耗异常波动', time: '30分钟前', level: 'warning', levelText: '警告' },
  { title: 'Q2 减排目标即将到期', time: '2小时前', level: 'info', levelText: '提醒' },
  { title: '供应商B碳评级下降至C级', time: '昨天', level: 'warning', levelText: '警告' }
]
</script>

<style scoped lang="scss">
@use '@/styles/variables.scss' as *;

.dashboard {
  padding-bottom: 24px;
}

.mt-5 {
  margin-top: 20px;
}

.kpi-card {
  background: #fff;
  border-radius: $radius-lg;
  border: 1px solid $slate-200;
  padding: 20px;
  transition: all 0.2s ease;
  margin-bottom: 20px;

  &:hover {
    transform: translateY(-2px);
    box-shadow: $shadow-lg;
    border-color: $slate-300;
  }

  .kpi-title {
    font-size: 14px;
    color: $slate-500;
    margin-bottom: 12px;
  }

  .kpi-value {
    font-size: 28px;
    font-weight: 700;
    line-height: 1.2;
    margin-bottom: 8px;
  }

  .kpi-unit {
    font-size: 14px;
    font-weight: 400;
    color: $slate-400;
    margin-left: 4px;
  }

  .kpi-trend {
    font-size: 13px;
    display: inline-flex;
    align-items: center;
    gap: 4px;
    padding: 4px 8px;
    border-radius: $radius-sm;
    font-weight: 500;

    &.up {
      color: $danger;
      background: #FEF2F2;
    }

    &.down {
      color: $success;
      background: #F0FDF4;
    }

    &.neutral {
      color: $slate-500;
      background: $slate-100;
    }

    .kpi-trend-label {
      font-weight: 400;
      color: $slate-400;
      margin-left: 4px;
    }
  }
}

.chart-card {
  border-radius: $radius-lg;
  border: 1px solid $slate-200;

  :deep(.el-card__header) {
    padding: 16px 20px;
    border-bottom: 1px solid $slate-100;
  }

  :deep(.el-card__body) {
    padding: 16px 20px 20px;
  }
}

.alert-list {
  .alert-item {
    display: flex;
    align-items: center;
    gap: 12px;
    padding: 12px 0;
    border-bottom: 1px solid $slate-100;

    &:last-child {
      border-bottom: none;
    }

    .alert-icon {
      width: 36px;
      height: 36px;
      border-radius: 50%;
      display: flex;
      align-items: center;
      justify-content: center;
      flex-shrink: 0;

      &.danger {
        background: #FEF2F2;
        color: #EF4444;
      }

      &.warning {
        background: #FFFBEB;
        color: #F59E0B;
      }

      &.info {
        background: #EFF6FF;
        color: #3B82F6;
      }
    }

    .alert-content {
      flex: 1;
      min-width: 0;

      .alert-title {
        font-size: 14px;
        color: $slate-800;
        margin-bottom: 4px;
      }

      .alert-time {
        font-size: 12px;
        color: $slate-400;
      }
    }
  }
}
</style>
