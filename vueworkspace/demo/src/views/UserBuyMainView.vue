<!--  eslint-disable  -->
<template>
  <el-tabs type="border-card">
    <el-tab-pane label="购买">
      <el-form :inline="true" class="fl" model="bookPara">
      
      <el-form-item label="类型"  style="width: 300px" >
      		<el-select style="width: 200px"  v-model="bookPara.bclass">
      			<el-option label="任意" value="0" />
            <el-option v-for="item in bookTypes" :key="item.tcode" :label="item.tname" :value="item.tcode" />
			 			</el-select>
		   </el-form-item>

			  <el-form-item label="书名" >
          <el-input v-model="bookPara.bname" />
        </el-form-item>
        <el-form-item label="作者" >
          <el-input v-model="bookPara.author" />
        </el-form-item>
				<el-form-item>
					<el-button type="primary" @click="getBooks()">查询</el-button>
				</el-form-item>
        
			</el-form>
      <el-table :data="tableData" border :key="itemKey" align="center">
        <el-table-column type="index" label="序号" width="60" header-align="center"></el-table-column>
        <el-table-column prop="bid" label="书籍ID" width="80" header-align="center"></el-table-column>
        <el-table-column prop="isbn" label="ISBN" width="120" header-align="center"></el-table-column>
        <el-table-column prop="author" label="作者" width="120" header-align="center"></el-table-column>     
        <el-table-column prop="bname" label="书名" width="260" header-align="center"></el-table-column>
        <el-table-column prop="tname" label="分类" width="100" header-align="center"></el-table-column>
        <el-table-column prop="price" label="价格" width="100" align="right" header-align="center"></el-table-column>
        <el-table-column prop="remainder" label="库存" width="100"   align="right" header-align="center"></el-table-column>     
        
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

  <el-dialog title="显示书籍信息" v-model="detailFormVisible">
    <el-form :model="detailData" class="fl" ref="detailFormRef" label-position="left" label-width="80px" >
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
        <el-button type="primary" @click="inCart(detailFormRef)">放入购物车</el-button>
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

const addFormRef = reactive({})
const detailFormRef = reactive({})

const detailData = ref({})
let total = ref(0)
let currentPage = ref(1)   
const bookTypes = ref([])
let itemKey = ref(0)
const detailFormVisible = ref(false);
const formData= reactive({
        bid: ''
    })

const bookPara= reactive({
    bclass:"0",
    bname:"",
    author:"",
});


//组件初始化
onMounted(() => {
  getBookTypes()

})
//加载书籍分类信息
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

//加载书籍信息
const getBooks = () => {
   axios.post('/api/webvue/buyBookQuery',
  {
    bclass: bookPara.bclass,
    bname: bookPara.bname,
    author: bookPara.author,
    currentPage: currentPage.value
  })
    .then(res => {
      tableData.value =  res.data.books;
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
  axios.post('/api/webvue/cartIn',detailData.value )
   .then(res => {
      if (res.data.msg  == "ok") {
                ElMessageBox.alert(detailData.value.bname+' 成功加入购物车','提示信息',
                  {
                    confirmButtonText:'确定'
                  }
                 )               
        } else{
          ElMessageBox.alert(detailData.value.bname+' 加入购物车失败','提示信息',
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
  axios.post('/api/webvue/cartIn',detailData.value )
   .then(res => {
      if (res.data.msg  == "ok") {
                ElMessageBox.alert(detailData.value.bname+' 成功加入购物车','提示信息',
                  {
                    confirmButtonText:'确定'
                  }
                 )   
                 formEl.resetFields();
                 detailFormVisible.value = false;

        } else{
          ElMessageBox.alert(detailData.value.bname+' 加入购物车失败','提示信息',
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