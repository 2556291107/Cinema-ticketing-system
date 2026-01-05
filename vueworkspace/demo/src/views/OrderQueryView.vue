<!--  eslint-disable  -->
<template>
  <el-tabs type="border-card">
    <el-tab-pane label="订单查询">
<div>
      <el-form :inline="true" class="fl" model="orderPara">
        <el-row>
        <el-form-item label="收货者姓名" >
          <el-input v-model="orderPara.receiver" />
        </el-form-item>
      
        <el-form-item label="收货电话" >
          <el-input v-model="orderPara.phone" />
        </el-form-item>
      
        <el-form-item label="书名" >
          <el-input v-model="orderPara.bname" />
        </el-form-item>
      
        <el-form-item label="作者" >
          <el-input v-model="orderPara.author" />
        </el-form-item>
      </el-row>
      <el-row>
        <el-form-item label="图书类型"  style="width: 300px" >
      		<el-select style="width: 200px"  v-model="orderPara.bclass">
      			<el-option label="任意" value="0" />
            <el-option v-for="item in bookTypes " :key="item.tcode" :label="item.tname" :value="item.tcode" />
			 			</el-select>
		   </el-form-item>

       <el-form-item label="开始时间" >
          <el-input v-model="orderPara.begin" />
        </el-form-item>
        <el-form-item label="结束时间" >
          <el-input v-model="orderPara.end" />
        </el-form-item>

			  <el-form-item>
					<el-button type="primary" @click="getOrders()">查询</el-button>
				</el-form-item>
      </el-row>
      </el-form>
    </div>
    <div>
  <el-table :data="tableData" border :key="itemKey" align="center">
    <el-table-column type="index" :index="getIndex" label="序号" width="90" header-align="center"></el-table-column>
    <el-table-column prop="uname" label="用户名" width="80" header-align="center"></el-table-column>
        <el-table-column prop="bname" label="书名" width="260" header-align="center"></el-table-column>
        <el-table-column prop="author" label="作者" width="80" header-align="center"></el-table-column>     
        <el-table-column prop="receiver" label="收货人" width="100"   header-align="center"></el-table-column> 
        <el-table-column prop="phone" label="收货人电话" width="180"   header-align="center"></el-table-column> 
        <el-table-column prop="tname" label="分类" width="120" header-align="center"></el-table-column>
        <el-table-column prop="price" label="价格" width="100" align="right" header-align="center"></el-table-column>
        <el-table-column prop="amount" label="金额" width="120"   align="right" header-align="center"></el-table-column>     
       <el-table-column prop="otime.time" label="下单时间"   :formatter="formatTime" header-align="center"  align="center" />
       
</el-table>
</div>
<div>
        <el-pagination background
           @current-change="handleCurrentChange" 
           layout="total, prev, pager, next"
           v-model:currentPage="currentPage"
           :page-size="1" :total="total" />
    </div>
  </el-tab-pane>
  </el-tabs>

</template>


<script setup>
/*  eslint-disable  */
import { buttonGroupContextKey, ElMessage } from 'element-plus'
import { ElButton, ElDialog } from 'element-plus';
import { onMounted, reactive, ref } from 'vue'

import axios from 'axios'
const tableData =ref([]);

//reactive只能是对象或数组，但修改时不能直接赋值

const editFormRef = reactive({})

const detailData = ref({})
let total = ref(0)
let currentPage = ref(1)   
const bookTypes = ref([])
let itemKey = ref(0)
const pageSize= 5;

const updateFormVisible = ref(false);
const orderPara = reactive({
  pageno:1,
  bname:'',
  bclass:"0",
});


//组件初始化
onMounted(() => {
  getBookTypes()
 
})
//加载图书分类信息
const getBookTypes = ()=> {
   axios.get('/api/webvue/bookTypeGet')
  .then(function (response) {
    var obj=response.data;
    bookTypes.value=obj;
  })
  .catch(function (error) {
    ElMessage.error(error)
  });
}


//加载订单信息
const getOrders = () => {
   orderPara.pageno=currentPage.value;
   axios.post('/api/webvue/orderQuery',orderPara )
    .then(res => {
      tableData.value =  res.data.orders;
      itemKey.value = Math.random(); //刷新表格数据
      total.value = res.data.total;
   })
  .catch((error) => {
      ElMessage.error(error)
  });
}
 

//页码变换
const handleCurrentChange = (val) => {
    currentPage.value = val
    getOrders()
}

//编辑
const handleEdit = (row) => {
  detailData.value = row;
  updateFormVisible.value = true;
 }
//修改取消与重置表单
const updateCancel  = (formEl) => {
  if (!formEl) return
  formEl.resetFields();
  updateFormVisible.value = false
}


function getIndex(index){
  return (currentPage.value - 1)*pageSize + index+1;
}

function formatTime(row) {
   let timestamp=row.otime.time;
   let date = new Date(timestamp);
   let year = date.getFullYear();
   let month = ("0" + (date.getMonth() + 1)).slice(-2);
   let day = ("0" + date.getDate()).slice(-2);
   let hour = ("0" + date.getHours()).slice(-2);
   let minute = ("0" + date.getMinutes()).slice(-2);
   let second = ("0" + date.getSeconds()).slice(-2);
   let formattedTime = year + "-" + month + "-" + day + " " + hour + ":" + minute + ":" + second;
   return formattedTime;
}
const cancelEvent = () => {
}
</script>

<script>

export default {
  name: 'OrderQueryView'
 }
</script>