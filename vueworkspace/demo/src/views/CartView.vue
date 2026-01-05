<!--  eslint-disable  -->
<template>
  <el-tabs type="border-card">
    <el-tab-pane label="购物车">
      <el-table :data="tableData" border :key="itemKey" align="center">
        <el-table-column type="index" :index="getIndex" label="序号" width="60" header-align="center"></el-table-column>
        <el-table-column prop="bname" label="书名" width="260" header-align="center"></el-table-column>
        <el-table-column prop="author" label="作者" width="120" header-align="center"></el-table-column>     
        <el-table-column prop="bid" label="书籍ID" width="80" header-align="center"></el-table-column>
        <el-table-column prop="tname" label="分类" width="100" header-align="center"></el-table-column>
        <el-table-column prop="price" label="价格" width="100" align="right" header-align="center"></el-table-column>
        <el-table-column prop="remainder" label="库存" width="100"   align="right" header-align="center"></el-table-column>     
       <el-table-column prop="intime.time" label="加入时间" width="200"  :formatter="formatTime" header-align="center"  align="center">
        </el-table-column>     
        
        <el-table-column label="操作" header-align="center" width="180"  >
          <template #default="scope">
            <el-row>
              <el-button size="small" type="sucess" @click="handleOrder(scope.row)">下单
              </el-button>
              <el-button size="small"  type="danger" @click="handleDel(scope.row)">删除
              </el-button>
            </el-row>
          </template>
        </el-table-column>
      </el-table>
      <div>
        <el-pagination background style="margin-left: 80px"
           @current-change="handleCurrentChange" 
           layout="total, prev, pager, next"
           v-model:currentPage="currentPage"
           :page-size="1" :total="total" />
      </div>
    </el-tab-pane>
  </el-tabs>

  <el-dialog title="显示书籍信息" v-model="detailFormVisible">
    <el-form :model="detailData" class="fl" ref="detailFormRef" label-position="left" label-width="120px" >
      <el-form-item label="书籍ID"  >
        <el-input v-model="detailData.bid" disabled/>
      </el-form-item>
    
      <el-form-item label="书 名" prop="bname" >
        <el-input v-model="detailData.bname" disabled />
      </el-form-item>

      <el-form-item label="ISBN" prop="isbn"  >
        <el-input v-model="detailData.isbn" disabled/>
      </el-form-item>
    

      <el-form-item label="书籍分类" prop="tname" >
        <el-input v-model="detailData.tname" disabled/>
      </el-form-item>

      <el-form-item label="作者" prop="author" >
        <el-input v-model="detailData.author" disabled/>
      </el-form-item>
      
      <el-form-item label="价格" prop="price" >
        <el-input v-model="detailData.price" disabled/>
      </el-form-item>
     
      <el-form-item label="库存" prop="remainder" >
        <el-input v-model="detailData.remainder" disabled/>
      </el-form-item>
    
      <el-form-item label="收货人" prop="receiver" >
        <el-input v-model="detailData.receiver" />
      </el-form-item>
      <el-form-item label="收货地址" prop="address" >
        <el-input v-model="detailData.address" />
      </el-form-item>

      <el-form-item label="收货人电话" prop="phone" >
        <el-input v-model="detailData.phone" />
      </el-form-item>

      <el-form-item label="数量" prop="quantity" >
        <el-input v-model="detailData.quantity" />
      </el-form-item>

      <el-form-item label="金额" prop="amount" >
        <el-input v-model="detailData.amount" />
      </el-form-item>
      

      <el-button type="sucess" @click="order(detailFormRef)">购买</el-button>
        <el-button @click="updateCancel(detailFormRef)">取消</el-button>
      
      </el-form>
  </el-dialog>

  

</template>


<script setup>
/*  eslint-disable  */
import { ElMessage, ElMessageBox } from 'element-plus'
import { ElButton, ElDialog } from 'element-plus';
import { onMounted, reactive, ref } from 'vue'

import axios from 'axios'
const tableData =ref( []);

//reactive只能是对象或数组，但修改时不能直接赋值

const detailFormRef = reactive({})

const detailData = ref({})
let total = ref(0)
let currentPage = ref(1)   
let itemKey = ref(0)
let pageSize = ref(5)

const detailFormVisible = ref(false);

//组件初始化
onMounted(() => {
  getCart();

})

function getIndex(index){
  return (currentPage.value - 1)*pageSize.value + index+1;
}

function formatTime(row) {
   let timestamp=row.intime.time;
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

//加载购物车信息
const getCart = () => {
   axios.post('/api/webvue/cartList',
  {
    uid:1,
    currentPage: currentPage.value
  })
    .then(res => {
      tableData.value =  res.data.cart;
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
    getCart();
}

//显示订单对话框
const handleOrder = (row) => {
  detailData.value = row;
  detailFormVisible.value = true;
 }
 

  //dialog 订单按钮
  const order = (formEl) => {

  //axios.post('/api/webvue/orderAdd',detailData.value )
  axios.post('/api/webvue/orderAdd',
    {uid:1,
      bid:detailData.value.bid,
      price:detailData.value.price,
      receiver:detailData.value.receiver,
      address:detailData.value.address,
      quantity:detailData.value.quantity,
      amount:detailData.value.amount,
      phone:detailData.value.phone,
    }

   )
   .then(res => {
      if (res.data.msg  == "200") {
                ElMessageBox.alert(detailData.value.bname+' 下单成功，请注意物流信息，等待收货','提示信息',
                  {
                    confirmButtonText:'确定'
                  }
                 )   
                 formEl.resetFields();
                 detailFormVisible.value = false;

        } else{
          ElMessageBox.alert(detailData.value.bname+' 下单失败','提示信息',
                  {
                    confirmButtonText:'确定'
                  }
                 )
        }
      
   })

 }
 

//修改取消与重置表单
const updateCancel  = (formEl) => {
  if (!formEl) return
  formEl.resetFields();
  detailFormVisible.value = false
}




const cancelEvent = () => {
}
</script>

<script>

export default {
  name: 'UserBuyMainView'
 }
</script>