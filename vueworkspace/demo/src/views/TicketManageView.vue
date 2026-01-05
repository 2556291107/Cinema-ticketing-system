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
            <el-breadcrumb-item :to="{ path: '/TicketManage' }">电影票管理</el-breadcrumb-item>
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

  <el-main>
    <!-- 主体部分 -->
  <el-tabs type="border-card">
    <el-tab-pane label="电影票管理">
      <el-form :inline="true" class="fl" model="ticketPara">
      
      <el-form-item label="电影类型"  style="width: 300px" >
      		<el-select style="width: 200px"  v-model="ticketPara.tid">
      			<el-option label="任意" value="0" />
            <el-option v-for="item in ticketType" :key="item.tid" :label="item.tname" :value="item.tid" />
			 			</el-select>
		   </el-form-item>

			  <el-form-item label="电影名称" >
          <el-input v-model="ticketPara.ticname" />
        </el-form-item>
				<el-form-item>
					<el-button type="primary" @click="getTicket()">查询</el-button>
				</el-form-item>
        <el-form-item>
				  <el-button size="medium" type="success" @click="openadd()">新增</el-button>
				</el-form-item>
			</el-form>
      <el-table :data="tableData" border :key="itemKey">
        <el-table-column type="index" label="序号" width="90"></el-table-column>
        <el-table-column prop="ticid" label="电影票ID" width="90"></el-table-column>
        <el-table-column prop="ticname" label="电影名称" width="140"></el-table-column>
        <el-table-column prop="tid" label="类型Id" width="90"></el-table-column>
        <el-table-column prop="price" label="电影票价格" width="130"></el-table-column>
        <el-table-column prop="producer" label="电影生产商" width="160"></el-table-column>
        <el-table-column prop="director" label="导演" width="160"></el-table-column>
        <el-table-column prop="intro" label="简介" width="360"></el-table-column>
        
        
        <el-table-column label="操作">
          <template #default="scope">
            <el-row>
              <el-button size="small" type="primary" @click="handleEdit(scope.row)">编辑
              </el-button>
              <el-popconfirm confirm-button-text="是" cancel-button-text="否" :icon="InfoFilled" icon-color="#626AEF"
                title="真的删除吗？" @confirm="confirmEvent(scope.row, scope.$index)" @cancel="cancelEvent">
                <template #reference>
                  <el-button size="small" type="danger">删除
                  </el-button>
                </template>
              </el-popconfirm>
            </el-row>
          </template>
        </el-table-column>
      </el-table>
      <div>
        <el-pagination background
           @current-change="handleCurrentChange" 
           layout="total, prev, pager, next"
           v-model:currentPage="currentPage"
           :page-size="1" :total="total" />
      </div>
    </el-tab-pane>
  </el-tabs>

  <el-dialog title="修改电影信息" v-model="updateFormVisible">
    <el-form :model="detailData" class="fl" ref="editFormRef" :rules="rules" >
      <el-form-item label="电影票ID">
        <el-input v-model="detailData.ticid" />
      </el-form-item>
      <el-form-item label="电影名称" prop="ticname">
        <el-input v-model="detailData.ticname"/>
      </el-form-item>
      <el-form-item label="类型Id">
        <el-input v-model="detailData.tid" disabled/>
      </el-form-item>

       <el-form-item label="电影票价格" prop="price">
        <el-input v-model="detailData.price"/>
      </el-form-item>

      <el-form-item label="电影生产商" prop="producer">
        <el-input v-model="detailData.producer"/>
      </el-form-item>

      <el-form-item label="导演" prop="director">
        <el-input v-model="detailData.director"/>
      </el-form-item>

      <el-form-item label="简介" prop="intro">
        <el-input v-model="detailData.intro"/>
      </el-form-item>
   
      <el-form-item label="电影类型" prop="tid">
        <el-select v-model="detailData.tid" placeholder="电影类型">
          <el-option v-for="item in ticketType" :key="item.tid" :label="item.tname" :value="item.tid" />
        </el-select>
      </el-form-item>

        <el-button @click="updateCancel(editFormRef)">取消</el-button>
        <el-button type="primary" @click="ticketUpdate(editFormRef)">修改</el-button>
    </el-form>
  </el-dialog>


  <el-dialog title="新增电影信息" v-model="addFormVisible">
    <el-form :model="formData" class="fl" ref="addFormRef" :rules="rules" >
      <el-form-item label="电影票ID">
        <el-input v-model="formData.ticid" />
      </el-form-item>
      <el-form-item label="电影名称" prop="ticname">
        <el-input v-model="formData.ticname"/>
      </el-form-item>
      <el-form-item label="类型Id">
        <el-input v-model="formData.tid" disabled/>
      </el-form-item>

       <el-form-item label="电影票价格" prop="price">
        <el-input v-model="formData.price"/>
      </el-form-item>

      <el-form-item label="电影生产商" prop="producer">
        <el-input v-model="formData.producer"/>
      </el-form-item>

      <el-form-item label="导演" prop="director">
        <el-input v-model="formData.director"/>
      </el-form-item>

      <el-form-item label="简介" prop="intro">
        <el-input v-model="formData.intro"/>
      </el-form-item>

      <el-form-item label="电影类型" prop="tid">
        <el-select v-model="formData.tid" placeholder="电影类型">
          <el-option v-for="item in ticketType" :key="item.tid" :label="item.tname" :value="item.tid" />
        </el-select>
      </el-form-item>
        <el-button type="primary" @click="ticketAdd(addFormRef)">增加</el-button>
        <el-button @click="addFormVisible=false">取消</el-button>
        
    </el-form>
  </el-dialog>



</el-main>
      </el-container>
    </el-container>
  </div>

</template>


<script setup>
/*  eslint-disable  */
import { ElMessage } from 'element-plus'
import { ElButton, ElDialog } from 'element-plus';
import { onMounted, reactive, ref } from 'vue'

import axios from 'axios'
const tableData =ref( []);

//reactive只能是对象或数组，但修改时不能直接赋值

const addFormRef = reactive({})
const editFormRef = reactive({})

const detailData = ref({})
let total = ref(0)
let currentPage = ref(1)   
const ticketType = ref([])
let itemKey = ref(0)
const addFormVisible = ref(false);
const updateFormVisible = ref(false);
const formData= reactive({
        tid: ''
    })

const ticketPara= reactive({
    tid:"0",
    ticname:"",
});

//验证规则
const rules = reactive({
        ticname: [{ required: true, message: '请输入电影名称', trigger: 'blur' }],
        price: [{ required: true, message: '请输入电影票价格', trigger: 'blur' }],
        producer: [{ required: true, message: '请输入电影生产商', trigger: 'blur' }],
        director: [{ required: true, message: '请输入电影导演', trigger: 'blur' }],
      })

//组件初始化
onMounted(() => {
  getTicketTypes()
 // getUsers()
})
//加载部门信息
const getTicketTypes = ()=> {
   axios.get('/api/webvue/ticketTypeGetServlet')
  .then(function (response) {
    var obj=response.data;
    ticketType.value=obj;
  })
  .catch(function (error) {
    ElMessage.error(error)
  });
}

//加载用户信息
const getTicket = () => {
   axios.post('/api/webvue/ticketQueryList',
  {
    tid: ticketPara.tid,
    ticname: ticketPara.ticname,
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
 
 //打开新增窗口
 const openadd = () => {
    //使用ref在setup读取的时候需要获取xxx.value，但在template中不需要
    addFormVisible.value = true
    
  }
//页码变换
const handleCurrentChange = (val) => {
    currentPage.value = val
    getTicket()
}
/*
const resetForm = (formEl) => {
  if (!formEl) return
  formEl.resetFields()
  addFormVisible.value = false
}
*/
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

const ticketUpdate = (formEl) => {
   axios.post('/api/webvue/ticketUpdate',detailData.value )
   .then(res => {
      if (res.data.msg  == "ok") {
                ElMessage.success('修改成功')
                formEl.resetFields();
                updateFormVisible.value = false;
        } else{
              ElMessage.error('修改失败')
        }
      
   })
   .catch((error) => {
    //ElMessage.error(error)
  })
}
 
const ticketAdd = (formEl) => {
   axios.post('/api/webvue/ticketAdd',
   formData
  )
    .then(res => {
      if (res.data.msg  == "ok") {
                ElMessage.success('增加成功')
                formEl.resetFields();
                addFormVisible.value=false;
        } else{
              ElMessage.error('新增失败')
        }
      
     })
  .catch((error) => {
    //ElMessage.error(error)
  });
}

//删除操作
const confirmEvent = (row,index) => {//index是浏览器汽车数组这一页对应的下标
  detailData.value=row
  //??
  //console.log('confirm!')
  axios.post('/api/webvue/ticketDelete',//调用数据库，删除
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
  name: 'TicketManagerView'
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