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
            <el-breadcrumb-item :to="{ path: '/TicketManage' }">用户管理</el-breadcrumb-item>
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
    <el-tab-pane label="用户管理">
      <el-form :inline="true" class="fl" model="userPara">
      
      <el-form-item label="所属部门"  style="width: 300px" >
      		<el-select style="width: 200px"  v-model="userPara.did">
      			<el-option label="任意" value="0" />
            <el-option v-for="item in depts" :key="item.did" :label="item.dname" :value="item.did" />
			 			</el-select>
		   </el-form-item>

			  <el-form-item label="用户姓名" >
          <el-input v-model="userPara.uname" />
        </el-form-item>
				<el-form-item>
					<el-button type="primary" @click="getUsers()">查询</el-button>
				</el-form-item>
        <el-form-item>
				  <el-button size="medium" type="success" @click="openadd()">新增</el-button>
				</el-form-item>
			</el-form>
      <el-table :data="tableData" border :key="itemKey">
        <el-table-column type="index" label="序号" width="90"></el-table-column>
        <el-table-column prop="uid" label="用户ID" width="90"></el-table-column>
        <el-table-column prop="uname" label="用户姓名" width="130"></el-table-column>
        <el-table-column prop="gender" label="性别" width="90"></el-table-column>
        <el-table-column prop="dname" label="所属部门" width="160"></el-table-column>
        <!-- <el-table-column prop="tconame" label="通信运营商" width="160"></el-table-column> -->
        <el-table-column prop="phone" label="电话" width="160"></el-table-column>
        <el-table-column prop="uaddress" label="地址" width="280"></el-table-column>
        <el-table-column prop="hobby" label="爱好" width="250" ></el-table-column>
        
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

  <el-dialog title="修改用户信息" v-model="updateFormVisible">
    <el-form :model="detailData" class="fl" ref="editFormRef" :rules="rules" >
      <el-form-item label="用户ID">
        <el-input v-model="detailData.uid" disabled/>
      </el-form-item>
      <el-form-item label="用户名" prop="uname">
        <el-input v-model="detailData.uname"/>
      </el-form-item>
      <el-form-item label="性别">
        <el-radio-group v-model="detailData.gender">
          <el-radio name="gender" value="男">男</el-radio>
          <el-radio name="gender" value="女">女</el-radio>
        </el-radio-group>
      </el-form-item>

       <el-form-item label="地址" prop="uaddress">
        <el-input v-model="detailData.uaddress"/>
      </el-form-item>

      <el-form-item label="电话" prop="phone">
        <el-input v-model="detailData.phone"/>
      </el-form-item>
     


      <el-form-item label="爱好">
          <el-checkbox-group v-model="detailData.hobbys">
          <el-checkbox value="编码" name="hobbys"  label="编码" />
          <el-checkbox value="体育" name="hobbys"  label="体育" />
          <el-checkbox value="社会服务" name="hobbys"  label="社会服务" />
          <el-checkbox value="音乐" name="hobbys"  label="音乐" />
          <el-checkbox value="影视" name="hobbys"  label="影视" />
          <el-checkbox value="书法" name="hobbys"  label="书法" />
          <el-checkbox value="摄影" name="hobbys"  label="摄影" />
          <el-checkbox value="文学" name="hobbys"  label="文学" />
          <el-checkbox value="旅游" name="hobbys"  label="旅游" />
         </el-checkbox-group>
      </el-form-item>



      <el-form-item label="所属部门" prop="did">
        <el-select v-model="detailData.did" placeholder="所属部门">
          <el-option v-for="item in depts" :key="item.did" :label="item.dname" :value="item.did" />
        </el-select>
      </el-form-item>

        <el-button @click="updateCancel(editFormRef)">取消</el-button>
        <el-button type="primary" @click="userUpdate(editFormRef)">修改</el-button>
    </el-form>
  </el-dialog>

  <el-dialog title="新增用户信息" v-model="addFormVisible">
    <el-form :model="formData" class="fl" ref="addFormRef" :rules="rules" >
      <el-form-item label="用户ID">
        <el-input v-model="formData.uid" disabled/>
      </el-form-item>
      <el-form-item label="用户名" prop="uname">
        <el-input v-model="formData.uname"/>
      </el-form-item>
      <el-form-item label="性别">
        <el-radio-group v-model="formData.gender">
          <el-radio name="gender" value="男">男</el-radio>
          <el-radio name="gender" value="女">女</el-radio>
        </el-radio-group>
      </el-form-item>

       <el-form-item label="地址" prop="uaddress">
        <el-input v-model="formData.uaddress"/>
      </el-form-item>

      <el-form-item label="电话" prop="phone">
        <el-input v-model="formData.phone"/>
      </el-form-item>
     


      <el-form-item label="爱好">
          <el-checkbox-group v-model="formData.hobbys">
          <el-checkbox value="编码" name="hobbys"  label="编码" />
          <el-checkbox value="体育" name="hobbys"  label="体育" />
          <el-checkbox value="社会服务" name="hobbys"  label="社会服务" />
          <el-checkbox value="音乐" name="hobbys"  label="音乐" />
          <el-checkbox value="影视" name="hobbys"  label="影视" />
          <el-checkbox value="书法" name="hobbys"  label="书法" />
          <el-checkbox value="摄影" name="hobbys"  label="摄影" />
          <el-checkbox value="文学" name="hobbys"  label="文学" />
          <el-checkbox value="旅游" name="hobbys"  label="旅游" />
         </el-checkbox-group>
      </el-form-item>



      <el-form-item label="所属部门" prop="did">
        <el-select v-model="formData.did" placeholder="所属部门">
          <el-option v-for="item in depts" :key="item.did" :label="item.dname" :value="item.did" />
        </el-select>
      </el-form-item>

        <el-button @click="addFormVisible=false">取消</el-button>
        <el-button type="primary" @click="userAdd(addFormRef)">增加</el-button>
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
const depts = ref([])
let itemKey = ref(0)
const addFormVisible = ref(false);
const updateFormVisible = ref(false);
const formData= reactive({
        did: ''
    })

const userPara= reactive({
    did:"0",
    uname:"",
});

//验证规则
const rules = reactive({
        uname: [{ required: true, message: '请输入用户名称', trigger: 'blur' }],
        uaddress: [{ required: true, message: '请输入用户地址', trigger: 'blur' }],
        phone: [{ required: true, message: '请输入联系电话', trigger: 'blur' }],
      })

//组件初始化
onMounted(() => {
  getDepts()
 // getUsers()
})
//加载部门信息
const getDepts = ()=> {
   axios.get('/api/webvue/deptGetAll')
  .then(function (response) {
    var obj=response.data;
    depts.value=obj;
  })
  .catch(function (error) {
    ElMessage.error(error)
  });
}

//加载用户信息
const getUsers = () => {
   axios.post('/api/webvue/userQueryList',
  {
    did: userPara.did,
    uname: userPara.uname,
    currentPage: currentPage.value
  })
    .then(res => {
      tableData.value =  res.data.users;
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
    getUsers()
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

const userUpdate = (formEl) => {
   axios.post('/api/webvue/userUpdate',detailData.value )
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
 
const userAdd = (formEl) => {
   axios.post('/api/webvue/userAdd',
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
  axios.post('/api/webvue/userDelete',//调用数据库，删除
  {
    uid: detailData.value.uid
  })
    .then(res => {
      tableData.value.splice(index,1) //浏览器上的汽车数组，删除
  })
  .catch((error) => {
      ElMessage.error(error)
  })
  console.log(detailData.value.uid)
  console.log(index)
  //tableData.value.splice(index,1)
  //再次确认删除后才会执行这里
  
}

const cancelEvent = () => {
}
</script>

<script>

export default {
  name: 'UserManagerView'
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