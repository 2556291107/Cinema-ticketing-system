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
            <el-breadcrumb-item :to="{ path: '/TicketManage' }">购物车</el-breadcrumb-item>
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
      <el-tab-pane label="购物车">
        <el-table :data="tableData" border :key="itemKey" align="center">
          <el-table-column type="index" :index="getIndex" label="序号" width="60" header-align="center"></el-table-column>
          <el-table-column prop="ticname" label="电影名称" width="260" header-align="center"></el-table-column>
          <el-table-column prop="director" label="导演" width="120" header-align="center"></el-table-column>     
          <el-table-column prop="ticid" label="电影票ID" width="80" header-align="center"></el-table-column>
          <el-table-column prop="tname" label="分类" width="100" header-align="center"></el-table-column>
          <el-table-column prop="price" label="价格" width="100" align="right" header-align="center"></el-table-column>    
         <el-table-column prop="intime.time" label="加入时间" width="200"  :formatter="formatTime" header-align="center"  align="center">
          </el-table-column>     
          
          <el-table-column label="操作" header-align="center" width="180"  >
            <template #default="scope">
              <el-row>
                <el-button size="small" type="sucess" @click="handleOrder(scope.row)">下单
                </el-button>
                <el-popconfirm confirm-button-text="是" cancel-button-text="否" :icon="InfoFilled" icon-color="#626AEF"
                  title="真的删除吗？" @confirm="confirmEvent(scope.row, scope.$index)" @cancel="cancelEvent">
                  <template #reference>
                  <el-button size="small"  type="danger">删除
                  </el-button>
                  </template>
                </el-popconfirm>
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
  
    <el-dialog title="显示电影票信息" v-model="detailFormVisible">
      <el-form :model="detailData" class="fl" ref="detailFormRef" label-position="left" label-width="120px" >
        <el-form-item label="电影票ID"  >
          <el-input v-model="detailData.ticid" disabled/>
        </el-form-item>
      
        <el-form-item label="电影名称" prop="ticname" >
          <el-input v-model="detailData.ticname" disabled />
        </el-form-item>

        <el-form-item label="电影分类" prop="tname" >
          <el-input v-model="detailData.tname" disabled/>
        </el-form-item>
  
        <el-form-item label="导演" prop="director" >
          <el-input v-model="detailData.director" disabled/>
        </el-form-item>
        
        <el-form-item label="价格" prop="price" >
          <el-input v-model="detailData.price" disabled/>
        </el-form-item>
      
        <el-form-item label="收货人" prop="receiver" >
          <el-input v-model="detailData.receiver" />
        </el-form-item>
  
        <el-form-item label="收货人电话" prop="cphone" >
          <el-input v-model="detailData.cphone" />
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
  
  </el-main>
      </el-container>
    </el-container>
  </div>
  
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
    getTicketCart();
  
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
  const getTicketCart = () => {
     axios.post('/api/webvue/ticketCartList',
    {
      uid:1,
      currentPage: currentPage.value
    })
      .then(res => {
        tableData.value =  res.data.ticketcart;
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
      getTicketCart();
  }
  
  //显示订单对话框
  const handleOrder = (row) => {
    detailData.value = row;
    detailFormVisible.value = true;
   }
   
  
    //dialog 订单按钮
    const order = (formEl) => {
  
    //axios.post('/api/webvue/ticketOrderAdd',detailData.value )
    axios.post('/api/webvue/ticketOrderAdd',
      {uid:1,
        ticid:detailData.value.ticid,
        price:detailData.value.price,
        receiver:detailData.value.receiver,
        quantity:detailData.value.quantity,
        amount:detailData.value.amount,
        cphone:detailData.value.cphone,
      }
  
     )
     .then(res => {
        if (res.data.msg  == "200") {
                  ElMessageBox.alert(detailData.value.ticname+' 下单成功，请注意物流信息，等待收货','提示信息',
                    {
                      confirmButtonText:'确定'
                    }
                   )   
                   formEl.resetFields();
                   detailFormVisible.value = false;
  
          } else{
            ElMessageBox.alert(detailData.value.ticname+' 下单失败','提示信息',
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
  
//删除操作
const confirmEvent = (row,index) => {//index是浏览器汽车数组这一页对应的下标
  detailData.value=row
  //??
  //console.log('confirm!')
  axios.post('/api/webvue/ticketDeleteCart',//调用数据库，删除
  {
    ticid: detailData.value.ticid
  })
    .then(res => {
      tableData.value.splice(index,1) //浏览器上的汽车数组，删除
  })
  .catch((error) => {
      ElMessage.error(error)
  })
  console.log(detailData.value.ticid)
  console.log(index)
  //tableData.value.splice(index,1)
  //再次确认删除后才会执行这里
  
}
  
  const cancelEvent = () => {
  }
  </script>
  
  <script>
  
  export default {
    name: 'TicketBuyMainView'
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