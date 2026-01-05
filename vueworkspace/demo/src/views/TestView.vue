<!-- <template>
  <div>
   <el-checkbox-group v-model="checkList">
    <el-checkbox label=" A" value="A" />
    <el-checkbox label="Option B" value="B" />
    <el-checkbox label="Option C" value="C" />
    <el-checkbox      label="D"      value="D"      />

  </el-checkbox-group>
    <el-button type="primary" @click="onSubmit">创建</el-button>
        <el-button>取消</el-button>
  </div>
</template> -->

<!-- <script setup>
import router from '@/router';
import { ref } from 'vue'

const checkList = ref([]);



const onSubmit = () => {
 // const res= '{"name":"John", "region":30, "resource":"New York"}';
  
  const res= '[ "A", "B", "D" ]';

  var obj =JSON.parse(res);
  checkList.value=obj;
   
  let uname=sessionStorage.getItem('uname');
  if(uname==null){
    router.push('/TicketManage');
  }
  
};
</script> -->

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
            <el-breadcrumb-item :to="{ path: '/TicketManage' }">系统首页</el-breadcrumb-item>
          </el-breadcrumb>

          <div style="flex: 1; width: 0; display: flex; align-items: center; justify-content: flex-end">
            <el-dropdown placement="bottom">
              <div style="display: flex; align-items: center; cursor: default;">
                <img src="@/assets/Logo01.png" alt="" style="width: 45px; height: 45px;">
                <span>管理员</span>
              </div>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="onSubmit">用户登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-header>

        <!-- 主体区域 -->
        <el-main>
          <div style="box-shadow: 0 0 10px rgba(0, 0, 0, .1); padding: 10px 20px; border-radius: 5px; margin-bottom: 10px;">
            公告: 欢迎来到Star影院, 来看看今天的电影吧~~~
          </div>

        <!-- 轮播图片 -->
        <el-carousel :interval="4000" type="card" class="carousel-container" height="350px">
          <el-carousel-item v-for="(image, index) in images" :key="index" class="carousel-item">
            <img :src="image.src" :alt="image.alt" class="carousel-image">
          </el-carousel-item>
        </el-carousel>

        <!-- 公司通知 -->
        <div style="box-shadow: 0 0 10px rgba(0, 0, 0, .1); padding: 10px 20px; border-radius: 10px; margin-bottom: 10px;">
            请往下滑，浏览更多影视热点新闻！
        </div>  


        <div class="demo-collapse">
    <el-collapse v-model="activeNames" @change="handleChange">
      <el-collapse-item title="外媒报道:《黑神话悟空》成为TGA年度游戏提名中评分最低游戏" name="1">
        <div>
          据外媒TheGamer报道，2024年TGA年度游戏提名名单近日公布，但这一结果引发了广泛争议。
          文章指出，备受期待的《艾尔登法环：黄金树幽影》作为一款DLC内容入围，成为争议的焦点。
        </div>
        <div>
          文章特别提到，《黑神话：悟空》以81分的Metacritic综合评分，成为TGA历史上评分最低的年度游戏提名作品。
          此前，该纪录此前由《控制》和《瘟疫传说：安魂曲》保持，两者评分均为82分。
        </div>
      </el-collapse-item>
      <el-collapse-item title="原神5.2七圣召唤新卡角色有哪些 原神5.2七圣召唤新卡" name="2">
        <div>
          原神5.2版本更新后，将在七圣召唤玩法中增加全新角色牌罗莎莉亚、希格雯、黄金王兽等，还有新的行动牌，还不知道的小伙伴一起来看看详细的攻略吧。
        </div>
        <div>
          原神5.2七圣召唤新卡角色有哪些
          1、角色牌：罗莎莉亚、希格雯、黄金王兽
          2、天赋牌：代行裁判、应当有适当的休憩、异兽侵蚀
          3、行动牌：纯水流华、少女易逝的芳颜、暝视龙、悬木人、强劲冲浪拍档!、宝石闪闪
        </div>
      </el-collapse-item>
      <el-collapse-item title="电影《好东西》发布“好快乐”口碑特辑" name="3">
        <div>
          今日，电影《好东西》发布“好快乐”口碑特辑，特辑中不管男女老少皆被快乐“感染”，影厅内此起彼伏的笑声与从心出发的激烈掌声，
          气氛热烈足以证明观众对影片的喜爱。“看完感觉很放松”、“情感的宣泄口”、“电子闺蜜”、“向无聊宣战”，映后观众畅聊自己对影片独特的理解和感受，
          则是影片在点映阶段即斩获高分的具象化注解。
        </div>
      </el-collapse-item>
      <el-collapse-item title="电影《昆岗的号角》11月28日全疆公映" name="4">
        <div>
          电影《昆岗的号角》，于11月28日全疆公映。这是一部展示中国农业现代化新疆篇章的主旋律故事影片。
        </div>
        <div>
          影片以新疆的棉花种植为背景，以新疆的棉花采摘机械化为主线，讲述了生活在新疆的兵团二代、三代棉农，继承父辈遗志、传承红色基因，
          发扬胡杨精神、老兵精神，为实现中国农业现代化吹响“爱国爱疆共建美丽家园”号角的动人故事。
        </div>
      </el-collapse-item>
    </el-collapse>
  </div>


      <div class="card-container">
        <el-card class="card-item" style="max-width: none; flex: 1;">
          <template #header>
            <div class="card-header">
              <span>影视资讯</span>
            </div>
          </template>
            <p style="text-indent: 2em;"> 《我的朋友安德烈》根据双雪涛的同名小说改编，主要讲述父亲离世的李默回东北奔丧，重逢少年时的旧友安德烈，由安德烈引发的一系列故事。
              董子健发表感言时表示：“感谢朋友们陪我一起经历了一场记忆的大雪，这场大雪可能掩盖了思念和心事，但太阳总会出来，雪也会融化。我们都还有机会成为自己喜欢的样子。”
            </p>
        </el-card>

        <el-card class="card-item" style="max-width: none; flex: 1;">
          <template #header>
            <div class="card-header">
              <span>工作日志</span>
            </div>
          </template>
            <p>内容2</p>
        </el-card>

        <el-card class="card-item" style="max-width: none; flex: 1;">
          <template #header>
            <div class="card-header">
              <span>系统公告</span>
            </div>
          </template>
            <p>内容3</p>
        </el-card>
      </div>



          
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>




//用户登录
<script setup>
import router from '@/router';
import { ref } from 'vue'
const checkList = ref([]);

const onSubmit = () => {
 // const res= '{"name":"John", "region":30, "resource":"New York"}';
  
  const res= '[ "A", "B", "D" ]';

  var obj =JSON.parse(res);
  checkList.value=obj;
   
  let uname=sessionStorage.getItem('uname');
  if(uname==null){
    router.push('/');
  }
};

</script>



<script>
export default {
  name: 'TestView',
  data() {
    return {
      images: [
        { src: require('@/assets/001.jpg'), alt: '001' },
        { src: require('@/assets/002.jpg'), alt: '002' },
        { src: require('@/assets/003.jpg'), alt: '003' },
        { src: require('@/assets/004.jpg'), alt: '004' },
        { src: require('@/assets/005.jpg'), alt: '005' },
        { src: require('@/assets/006.jpg'), alt: '006' },
      ]
    };
  }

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

.el-carousel__item h3 {
  color: #475669;
  opacity: 0.75;
  line-height: 200px;
  margin: 0;
  text-align: center;
}

.el-carousel__item:nth-child(2n) {
  background-color: #99a9bf;
}

.el-carousel__item:nth-child(2n + 1) {
  background-color: #d3dce6;
}

.carousel-item {
  /* 确保轮播项没有额外的内边距或边框 */
  padding: 0;
  margin: 0;
  border: none;
  box-sizing: border-box; /* 确保内边距和边框不会增加元素的总尺寸 */
}

.carousel-image {
  width: 100%; /* 图片宽度适应容器 */
  height: auto; /* 保持图片宽高比 */
  display: block; /* 移除图片底部的空白间隙 */
  object-fit: cover; /* 可选：确保图片覆盖整个容器，同时保持宽高比 */
}

.card-container {
  display: flex;
  flex-wrap: nowrap; /* 防止卡片换行 */
  justify-content: space-between; /* 可选：在卡片之间添加间距 */
}

.card-item {
  margin: 7px; /* 可选：根据需要调整卡片的外边距 */
  box-sizing: border-box; /* 确保内边距和边框不会增加元素的总尺寸 */
}

</style>