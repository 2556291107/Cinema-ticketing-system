<!--  eslint-disable  -->
<template>
  <div>
    <el-form :model="form" label-width="120px">
      <el-form-item label="活动名称">
        <el-input v-model="form.name" />
      </el-form-item>
      <el-form-item label="活动区域">
        <el-select v-model="form.region" placeholder="请选择您的区域">
          <el-option value="shanghai" label="上海" />
          <el-option value="beijing" label="北京" />
        </el-select>
      </el-form-item>

      <el-form-item label="性别">
        <el-radio-group v-model="form.gender">
          <el-radio name="gender" value="男">男</el-radio>
          <el-radio name="gender" value="女">女</el-radio>
        </el-radio-group>
      </el-form-item>

      <el-form-item label="活动时间">
        <el-col :span="11">
          <el-date-picker
            v-model="form.date1"
            type="date"
            placeholder="选择一个日期"
            style="width: 100%"
          />
        </el-col>
        <el-col :span="2" class="text-center">
          <span class="text-gray-500">-</span>
        </el-col>
        <el-col :span="11">
          <el-time-picker
            v-model="form.date2"
            placeholder="选择一个时间"
            style="width: 100%"
          />
        </el-col>
      </el-form-item>
      
      <el-form-item label="即时交付">
        <el-switch v-model="form.delivery" />
      </el-form-item>

        <el-form-item label="活动类型">
          <el-checkbox-group v-model="form.type">
          <el-checkbox value="1" name="type"  label="在线活动a" />
          <el-checkbox value="2" name="type"  label="在线活动b" />
          <el-checkbox value="3" name="type"  label="在线活动c" />
          <el-checkbox value="4" name="type"  label="在线活动d" />
         </el-checkbox-group>
      </el-form-item>

     <el-form-item label="所属部门" prop="did" style="width: 300px" >
        <el-select v-model="form.did" placeholder="所属部门">
         <el-option v-for="item in depts" :key="item.did" :label="item.dname" :value="item.did" />
        </el-select>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="onSubmit">创建</el-button>
        <el-button>取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
/*  eslint-disable  */
import { ElMessage } from 'element-plus'
import { onMounted, reactive, ref } from 'vue'
import axios from 'axios'

let depts = ref([]);
const  form = reactive({
  
  name: "",
  region: "",
  date1: "",
  date2: "",
  delivery: false,
  did:"",
  type: [],
  resource: "",
  gender: "",
  desc: "",

});


onMounted(() => {
  getDepts()
  
})
// do not use same name with ref


const onSubmit = () => {
  const res= '{"name":"John", "region":30, "resource":"New York","desc":"result"}'
  var obj =JSON.parse(res);
  form.value=obj;
  var x="1,2,4";
  var arr=x.split(",")
  form.type=arr;
  form.gender='女'
  form.region='beijing'

  
};
const getDepts = ()=> {
   axios.get('/api/webvue/deptGetAll')
  .then(function (response) {
    var obj=response.data;
    depts.value=obj;
    console.log(obj)
  })
  .catch(function (error) {
    ElMessage.error(error)
  });
}

</script>

<script>
// @ is an alias to /src
//import HelloWorld from '@/components/HelloWorld.vue'

export default {
  name: 'CustomerView'
 }
</script>
