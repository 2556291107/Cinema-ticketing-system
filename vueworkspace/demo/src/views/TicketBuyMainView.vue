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
            <el-breadcrumb-item :to="{ path: '/TicketManage' }">购买首页</el-breadcrumb-item>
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
      <el-tab-pane label="购买">
        <el-form :inline="true" class="fl" model="ticketPara">
        
        <el-form-item label="类型"  style="width: 300px" >
                <el-select style="width: 200px"  v-model="ticketPara.tid">
                    <el-option label="任意" value="0" />
              <el-option v-for="item in ticketTypes" :key="item.tid" :label="item.tname" :value="item.tid" />
                           </el-select>
             </el-form-item>
  
                <el-form-item label="电影名称" >
            <el-input v-model="ticketPara.ticname" />
          </el-form-item>
          <el-form-item label="导演" >
            <el-input v-model="ticketPara.director" />
          </el-form-item>
                  <el-form-item>
                      <el-button type="primary" @click="getBooks()">查询</el-button>
                  </el-form-item>
          
              </el-form>
        <el-table :data="tableData" border :key="itemKey" align="center">
          <el-table-column type="index" label="序号" width="60" header-align="center"></el-table-column>
          <el-table-column prop="ticid" label="电影票ID" width="80" header-align="center"></el-table-column>
          <el-table-column prop="ticname" label="电影名称" width="260" header-align="center"></el-table-column>     
          <el-table-column prop="director" label="导演" width="120" header-align="center"></el-table-column>
          <el-table-column prop="tid" label="类型Id" width="120" header-align="center"></el-table-column>
          <el-table-column prop="tname" label="分类" width="100" header-align="center"></el-table-column>
          <el-table-column prop="price" label="价格" width="100" align="right" header-align="center"></el-table-column>    
          
          <el-table-column label="操作" header-align="center" width="180"  >
            <template #default="scope">
              <el-row>
                <el-button size="small" type="primary" @click="handleDetail(scope.row)">详情
                </el-button>
                <el-button size="small" type="primary" @click="handleCart(scope.row)">放入购物车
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
  
    <el-dialog title="显示电影信息" v-model="detailFormVisible">
      <el-form :model="detailData" class="fl" ref="detailFormRef" label-position="left" label-width="80px" >
        <el-form-item label="电影票ID"  >
          <el-input v-model="detailData.ticid" disabled/>
        </el-form-item>
      
        <el-form-item label="电影名称" prop="ticname" >
          <el-input v-model="detailData.ticname" disabled />
        </el-form-item>
  
        <el-form-item label="类型Id" prop="tid"  >
          <el-input v-model="detailData.tid" disabled/>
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
       
        <el-form-item label="简介" prop="intro" >
          <el-input v-model="detailData.intro" disabled/>
      
        </el-form-item>
          <el-button type="primary" @click="inCart(detailFormRef)">放入购物车</el-button>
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
  
  const addFormRef = reactive({})
  const detailFormRef = reactive({})
  
  const detailData = ref({})
  let total = ref(0)
  let currentPage = ref(1)   
  const ticketTypes = ref([])
  let itemKey = ref(0)
  const detailFormVisible = ref(false);
  const formData= reactive({
          tid: ''
      })
  
  const ticketPara= reactive({
      tid:"0",
      ticname:"",
      director:"",
  });
  
  
  //组件初始化
  onMounted(() => {
    getTicketsTypes()
  
  })
  //加载书籍分类信息
  const getTicketsTypes = ()=> {
     axios.get('/api/webvue/ticketTypeGetServlet')
    .then(function (response) {
      var obj=response.data;
      ticketTypes.value=obj;
    })
    .catch(function (error) {
      ElMessage.error(error)
    });
  }
  
  //加载书籍信息
  const getBooks = () => {
     axios.post('/api/webvue/buyTicketQuery',
    {
      tid: ticketPara.tid,
      ticname: ticketPara.ticname,
      director: ticketPara.director,
      currentPage: currentPage.value
    })
      .then(res => {
        tableData.value =  res.data.ticket;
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
      getBooks();
  }
  
  //显示
  const handleDetail = (row) => {
    detailData.value = row;
    detailFormVisible.value = true;
   }
  
   //表格列放入购物车按钮
  const handleCart = (row) => {
    detailData.value = row;
    axios.post('/api/webvue/ticketCartIn',detailData.value )
     .then(res => {
        if (res.data.msg  == "ok") {
                  ElMessageBox.alert(detailData.value.ticname+' 成功加入购物车','提示信息',
                    {
                      confirmButtonText:'确定'
                    }
                   )               
          } else{
            ElMessageBox.alert(detailData.value.ticname+' 加入购物车失败','提示信息',
                    {
                      confirmButtonText:'确定'
                    }
                   )
          }
        
     })
  
   }
   //dialog 放入购物车按钮
   const inCart = (formEl) => {
   // detailData.value = row;
    axios.post('/api/webvue/ticketCartIn',detailData.value )
     .then(res => {
        if (res.data.msg  == "ok") {
                  ElMessageBox.alert(detailData.value.ticname+' 成功加入购物车','提示信息',
                    {
                      confirmButtonText:'确定'
                    }
                   )   
                   formEl.resetFields();
                   detailFormVisible.value = false;
  
          } else{
            ElMessageBox.alert(detailData.value.ticname+' 加入购物车失败','提示信息',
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