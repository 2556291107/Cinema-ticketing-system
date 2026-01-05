<!--  eslint-disable  -->
<template>
  <div>
    <el-container>

      <!-- 侧边栏 -->
      <el-aside style="width: 200px; min-height: 100vh; background-color: #001529;">
        <div style="height: 60px; color: white; display: flex; align-items: center; justify-content: center;">
          <img src="@/assets/Logo01.png" alt="" style="width: 40px; height: 40px;">
          <span style="margin-left: 5px; font-size: 20px;">Star影院</span>
        </div>

        <el-menu router background-color="#001529" text-color="rgba(255, 255, 255, 0.65)" active-text-color="#fff" style="border: none" :default-active="$route.path">
          <el-menu-item index="/test">系统首页</el-menu-item>
          <el-menu-item index="/TicketManage">电影票管理</el-menu-item>
          <el-menu-item index="/usermanage">用户管理</el-menu-item>
          <el-menu-item index="/TicketBuyMain">购买首页</el-menu-item>
          <el-menu-item index="/TicketCart">购物车</el-menu-item>
          <el-menu-item index="/TicketOrderQuery">订单查询</el-menu-item>

        </el-menu>

      </el-aside>

      <el-container>

        <!-- 头部区域 -->
        <el-header>
          <el-breadcrumb :separator-class="el-icon-arrow-right" style="margin-left: 20px;">
            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item :to="{ path: '/TicketManage' }">订单查询</el-breadcrumb-item>
          </el-breadcrumb>

          <div style="flex: 1; width: 0; display: flex; align-items: center; justify-content: flex-end">
            <el-dropdown placement="bottom">
              <div style="display: flex; align-items: center; cursor: default;">
                <img src="@/assets/Logo01.png" alt="" style="width: 45px; height: 45px;">
                <span>管理员</span>
              </div>
            </el-dropdown>
          </div>
        </el-header>

<!-- 主体部分 -->
<el-main>
    <el-tabs type="border-card">
      <el-tab-pane label="订单查询">
  <div>
        <el-form :inline="true" class="fl" model="orderPara">
          <el-row>
          <el-form-item label="收货者姓名" >
            <el-input v-model="orderPara.receiver" />
          </el-form-item>
        
          <el-form-item label="收货电话" >
            <el-input v-model="orderPara.cphone" />
          </el-form-item>
        
          <el-form-item label="电影名称" >
            <el-input v-model="orderPara.ticname" />
          </el-form-item>
        
          <el-form-item label="导演" >
            <el-input v-model="orderPara.director" />
          </el-form-item>
        </el-row>
        <el-row>
          <!-- <el-form-item label="电影类型"  style="width: 300px" >
                <el-select style="width: 200px"  v-model="orderPara.tid">
                    <el-option label="任意" value="0" />
              <el-option v-for="item in ticketTypess " :key="item.tid" :label="item.tname" :value="item.tid" />
                           </el-select>
             </el-form-item> -->
  
         <el-form-item label="开始时间" >
            <el-input v-model="orderPara.begin" />
          </el-form-item>
          <el-form-item label="结束时间" >
            <el-input v-model="orderPara.end" />
          </el-form-item>
  
                <el-form-item>
                      <el-button type="primary" @click="getTicketOrders()">查询</el-button>
                  </el-form-item>
        </el-row>
        </el-form>
      </div>
      <div>
    <el-table :data="tableData" border :key="itemKey" align="center">
      <el-table-column type="index" :index="getIndex" label="序号" width="90" header-align="center"></el-table-column>
      <el-table-column prop="uname" label="用户名" width="80" header-align="center"></el-table-column>
          <el-table-column prop="ticname" label="电影名称" width="260" header-align="center"></el-table-column>
          <el-table-column prop="director" label="导演" width="80" header-align="center"></el-table-column>     
          <el-table-column prop="receiver" label="收货人" width="100"   header-align="center"></el-table-column> 
          <el-table-column prop="cphone" label="收货人电话" width="180"   header-align="center"></el-table-column> 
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
  

  </el-main>
      </el-container>
    </el-container>
  </div>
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
  const ticketTypess = ref([])
  let itemKey = ref(0)
  const pageSize= 5;
  
  const updateFormVisible = ref(false);
  const orderPara = reactive({
    pageno:1,
    ticname:'',
    tid:"0",
  });
  
  
  //组件初始化
//   onMounted(() => {
//     getTicketTypes()
   
//   })
  //加载图书分类信息
//   const getTicketTypes = ()=> {
//      axios.get('/api/webvue/ticketTypeGetServlet')
//     .then(function (response) {
//       var obj=response.data;
//       ticketTypess.value=obj;
//     })
//     .catch(function (error) {
//       ElMessage.error(error)
//     });
//   }
  
  
  //加载订单信息
  const getTicketOrders = () => {
     orderPara.pageno=currentPage.value;
     axios.post('/api/webvue/ticketOrderQuery',orderPara )
      .then(res => {
        tableData.value =  res.data.ticketorders;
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
      getTicketOrders()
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
    name: 'TicketOrderQueryView'
   }
  </script>


<style>
.el-menu-item:hover{
  color: #fff;
}

.el-menu-item.is-active{
  background-color: #1890ff;
  border-radius: 5px;
  margin: 4px;
}

.el-menu-item{
  height: 50px;
  line-height: 40px;
}

.el-header{
  box-shadow: 2px 0 6px rgba(0, 21, 41,.35);
  display: flex;
  align-items: center;
}
</style>