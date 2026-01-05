<template>
<div id="app">
  <el-menu
    :default-active="activeIndex"
    class="el-menu-demo"
    mode="horizontal"
    background-color="#545c64"
    text-color="#fff"
    active-text-color="#ffd04b"
    router
    >
    <el-menu-item index="/">首页</el-menu-item>
    <el-sub-menu index="2">
      <template #title>客户管理</template>
      <el-menu-item index="/customer" >增加客户</el-menu-item>
      <el-menu-item index="2-2">计划2</el-menu-item>
      <el-menu-item index="2-3">计划3</el-menu-item>
      <el-sub-menu index="2-4">
        <template #title>计划4</template>
        <el-menu-item index="2-4-1">任务1</el-menu-item>
        <el-menu-item index="2-4-2">任务2</el-menu-item>
        <el-menu-item index="2-4-3">任务3</el-menu-item>
      </el-sub-menu>
    </el-sub-menu>
    <el-menu-item index="/about" >关于</el-menu-item>
    <el-menu-item index="4">联系</el-menu-item>
  </el-menu>
  </div>
<div>
 <router-view />
</div>
</template>

<script setup>
import { ref } from 'vue'
const activeIndex = ref('1')
</script>


<style>
.el-menu-vertical-demo {
  width: 200px;
}
</style>