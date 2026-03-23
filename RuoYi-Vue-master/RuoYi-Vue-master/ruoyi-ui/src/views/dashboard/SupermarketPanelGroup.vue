<template>
  <div class="supermarket-panel-group">
    <el-row :gutter="16">
      <!-- 今日销售额 -->
      <el-col :xs="12" :sm="6" :lg="6">
        <el-card class="panel-card">
          <div class="panel-content">
            <p class="panel-title">今日销售额</p>
            <h3 class="panel-value">¥ 128,560</h3>
            <p class="panel-desc"><i class="el-icon-arrow-up text-success"></i> 12.5% 较昨日</p>
          </div>
          <div class="panel-icon bg-primary"><i class="el-icon-money"></i></div>
        </el-card>
      </el-col>
      <!-- 今日订单数 -->
      <el-col :xs="12" :sm="6" :lg="6">
        <el-card class="panel-card">
          <div class="panel-content">
            <p class="panel-title">今日订单数</p>
            <h3 class="panel-value">896</h3>
            <p class="panel-desc"><i class="el-icon-arrow-up text-success"></i> 8.2% 较昨日</p>
          </div>
          <div class="panel-icon bg-success"><i class="el-icon-s-order"></i></div>
        </el-card>
      </el-col>
      <!-- 库存预警数 -->
      <el-col :xs="12" :sm="6" :lg="6">
        <el-card class="panel-card">
          <div class="panel-content">
            <p class="panel-title">库存预警数</p>
            <h3 class="panel-value">18</h3>
            <p class="panel-desc"><i class="el-icon-arrow-down text-warning"></i> 5.3% 较昨日</p>
          </div>
          <div class="panel-icon bg-warning"><i class="el-icon-warning"></i></div>
        </el-card>
      </el-col>
      <!-- 今日新会员 -->
      <el-col :xs="12" :sm="6" :lg="6">
        <el-card class="panel-card">
          <div class="panel-content">
            <p class="panel-title">今日新会员</p>
            <h3 class="panel-value">68</h3>
            <p class="panel-desc"><i class="el-icon-arrow-up text-success"></i> 15.8% 较昨日</p>
          </div>
          <div class="panel-icon bg-info"><i class="el-icon-user-plus"></i></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 趋势图切换按钮 -->
    <el-row style="margin-top: 20px;">
      <el-button-group>
        <el-button @click="handleClick('sales')" type="primary">商品销量</el-button>
        <el-button @click="handleClick('orderAmount')">订单金额</el-button>
        <el-button @click="handleClick('newMember')">新会员</el-button>
        <el-button @click="handleClick('inventoryTurnover')">库存周转率</el-button>
      </el-button-group>
    </el-row>
  </div>
</template>

<script>
export default {
  name: 'SupermarketPanelGroup',
  methods: {
    handleClick(type) {
      this.$emit('handleSetLineChartData', type)
    }
  }
}
</script>

<style scoped>
.supermarket-panel-group {
  margin-bottom: 32px;
}
.panel-card {
  position: relative;
  overflow: hidden;
  height: 120px;
}
.panel-content {
  padding-right: 60px;
}
.panel-title {
  font-size: 14px;
  color: #666;
  margin: 0;
}
.panel-value {
  font-size: 24px;
  color: #333;
  margin: 10px 0;
}
.panel-desc {
  font-size: 12px;
  color: #999;
}
.panel-icon {
  position: absolute;
  top: 0;
  right: 0;
  width: 60px;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 24px;
}
.bg-primary {
  background-color: #409eff;
}
.bg-success {
  background-color: #67c23a;
}
.bg-warning {
  background-color: #e6a23c;
}
.bg-info {
  background-color: #909399;
}
.text-success {
  color: #67c23a;
}
.text-warning {
  color: #e6a23c;
}
</style>
