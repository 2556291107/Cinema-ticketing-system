<template>
<div>
  <div align="left" style="width: 80">
  <el-button type="primary" @click="onSubmit"   >刷新</el-button>
  </div>
  <el-table :data="tableData"  highlight-current-row stripe border  height="250"  align="center" style="width: 100%" @current-change="handleCurrentChange">
  <el-table-column type="index" width="50" />
    <el-table-column prop="uid" label="uid"   />
    <el-table-column prop="uname" label="姓名"   />
    <el-table-column prop="gender" label="性别"  />
    <el-table-column prop="dname" label="部门"  />
    
    <el-table-column prop="uaddress" label="住址"   />
    
    <el-table-column prop="hobby" label="爱好"  />
    <el-table-column prop="tconame" label="通信运营商"  />
    <el-table-column prop="phone" label="手机"    />
    <el-table-column prop="uaddress" label="住址"   />
    
  </el-table>
   
</div>
</template>

<script  setup>
import { onMounted,ref } from 'vue';
import axios from 'axios'
const tableData =ref( []);



onMounted(() => {
  axios.get('/api/webvue/userList')
  .then(function (response) {
    //var obj=response.data;
   var obj=response.data.users;
    tableData.value=obj;
    var total=response.data.total;
    console.log(total); 
    
  })
  .catch(function (error) {
    console.log(error);
  });
});

const onSubmit = () => {
  axios.get('/api/webvue/userList')
  .then(function (response) {
    var obj=response.data;
    tableData.value=obj;
  })
  .catch(function (error) {
    console.log(error);
  });
 }

</script>

<script>
export default {
  name: 'UserListiew'
 }
</script>
