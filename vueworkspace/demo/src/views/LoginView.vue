<template>
  <div>
    <el-form  ref="LoginFormRef" :model="loginForm" class="LoginContainer">
      <h3 class="LoginTitle">系统登录</h3>
      <el-form-item prop="uid">
        <el-input type="text" auto-complete="false" v-model="loginForm.uid" placeholder="请输入用户账号"></el-input>
      </el-form-item>
      <el-form-item prop="password">
        <el-input type="password" auto-complete="false" v-model="loginForm.password" placeholder="请输入密码"></el-input>
      </el-form-item>
      <el-button type="primary" style="width: 100%" @click="submitLogin">登录</el-button>
    </el-form>
  </div>
</template>
<script setup>

import { ElMessageBox } from 'element-plus'
import { ElButton } from 'element-plus';
import { reactive, ref } from 'vue'
import axios from 'axios'
import router from '@/router';

const  loginForm = reactive( {
        phone: "",  password: "" });
const  LoginFormRef =ref({});

//提交验证请求
const submitLogin = () => {
   axios.post('/api/webvue/login',loginForm )
   .then(res => {
      let result=res.data.msg;
      if(result=="200"){
        sessionStorage.setItem("username",res.data.username);
        sessionStorage.setItem("userid",res.data.userid);
        ElMessageBox('成功登录，欢迎使用');
        router.push('/test');
      }
      else{
        ElMessageBox('失败，重新登录');
      }
    })
   }


</script>
<script>
export default {
  name: 'LoginView'
 }

</script>


<style>
.LoginContainer {
  border-radius: 15px;
  background-clip: border-box;
  margin: 180px auto;
  width: 350px;
  padding: 15px 35px 15px 35px;
  background: #fff;
  border: 1px solid #eaeaea;
  box-shadow: 8 8 25px #cac6c6;
}

.LoginTitle {
  margin: 8px auto 48px auto;
  text-align: center;
}

.LoginRemember {
  text-align: left;
  margin: 8px 8px 15px 8px;
}

</style>