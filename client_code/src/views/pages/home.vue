<template>
  <div>
    <div class="home_box">
      <!-- 车站信息首页展示 -->
      <div class="homeList_view">
        <div class="homeList_title">
          <span>车站信息展示</span>
        </div>
        <div class="homeList">
          <div
            class="item"
            v-for="(item, index) in chezhanxinxiHomeList"
            :key="index"
            @click="detailClick('chezhanxinxi', item.id)"
          >
            <div class="img-box">
              <img
                v-if="isHttp(item.chezhantupian)"
                :src="item.chezhantupian.split(',')[0]"
                alt=""
              />
              <img
                v-else
                :src="
                  item.chezhantupian
                    ? $config.url + item.chezhantupian.split(',')[0]
                    : ''
                "
                alt=""
              />
            </div>
            <div class="content-box">
              <div class="title">
                {{ item.chezhanmingcheng }}
              </div>
              <div class="title">
                {{ item.chezhanweizhi }}
              </div>
            </div>
          </div>
        </div>
        <div class="homeList_more_view" @click="moreClick('chezhanxinxi')">
          <span class="homeList_more_text">查看更多 +</span>
        </div>
      </div>
      <!-- 车票信息首页展示 -->
      <div class="homeList_view">
        <div class="homeList_title">
          <span>车票信息展示</span>
        </div>
        <div class="homeList">
          <div
            class="item"
            v-for="(item, index) in chepiaoxinxiHomeList"
            :key="index"
            @click="detailClick('chepiaoxinxi', item.id)"
          >
            <div class="img-box">
              <img
                v-if="isHttp(item.qichetupian)"
                :src="item.qichetupian.split(',')[0]"
                alt=""
              />
              <img
                v-else
                :src="
                  item.qichetupian
                    ? $config.url + item.qichetupian.split(',')[0]
                    : ''
                "
                alt=""
              />
            </div>
            <div class="content-box">
              <div class="title">发车时间：{{ item.facheshijian }}</div>
              <div class="title">始发地：{{ item.shifadi }}</div>
            </div>
          </div>
        </div>
        <div class="homeList_more_view" @click="moreClick('chepiaoxinxi')">
          <span class="homeList_more_text">查看更多 +</span>
        </div>
      </div>
      <!-- 公交路线首页展示 -->
      <div class="homeList_view">
        <div class="homeList_title">
          <span>公交路线展示</span>
        </div>
        <div class="homeList">
          <div
            class="item"
            v-for="(item, index) in gongjiaoluxianHomeList"
            :key="index"
            @click="detailClick('gongjiaoluxian', item.id)"
          >
            <div class="img-box">
              <img
                v-if="isHttp(item.fengmian)"
                :src="item.fengmian.split(',')[0]"
                alt=""
              />
              <img
                v-else
                :src="
                  item.fengmian ? $config.url + item.fengmian.split(',')[0] : ''
                "
                alt=""
              />
            </div>
            <div class="content-box">
              <div class="title">路线名称：{{ item.luxianmingcheng }}</div>
            </div>
          </div>
        </div>
        <div class="homeList_more_view" @click="moreClick('gongjiaoluxian')">
          <span class="homeList_more_text">查看更多 +</span>
        </div>
      </div>
      <!-- 系统公告 -->
      <div class="newsList_view">
        <div class="ntitle">
          <div class="n1">系统公告</div>
          <div class="n2">NEWS INFORMATION</div>
        </div>

        <div class="nlist">
          <ul>
            <li
              v-for="(item, index) in newsList"
              :key="index"
              @click="newsDetailClick(item)"
            >
              <div class="imgbox">
                <img :src="item.imgUrl" />
              </div>

              <div class="infobox">
                <div class="nam">{{ item.title }}</div>
                <div class="info">{{ item.introduction }}</div>
              </div>

              <div class="tim">
                <div class="t1">{{ moment(item.addtime).format('DD') }}</div>
                <div class="t2">
                  {{ moment(item.addtime).format('YYYY-MM-DD') }}
                </div>
              </div>
            </li>
          </ul>
        </div>

        <div class="nmore" @click="moreClick('news')" style="cursor: pointer">
          查看更多 +
        </div>
      </div>
    </div>
    <formModel ref="newsFormModelRef"></formModel>
  </div>
</template>

<script setup>
import { ref, getCurrentInstance } from 'vue'
import moment from 'moment'
import { useRouter } from 'vue-router'
const context = getCurrentInstance()?.appContext.config.globalProperties
const router = useRouter()
//车站信息首页展示
const chezhanxinxiHomeList = ref([])
const getchezhanxinxiHomeList = () => {
  let params = {
    page: 1,
    limit: 6,
    sort: 'id',
    order: 'desc',
  }
  context
    ?.$http({
      url: 'chezhanxinxi/list',
      method: 'get',
      params: params,
    })
    .then((res) => {
      chezhanxinxiHomeList.value = res.data.data.list
      chezhanxinxiHomeList.value.forEach((item) => {
        if (!isHttp(item.chezhantupian)) {
          item.imgUrls = item.chezhantupian
            .split(',')
            .map((item) => context.$config.url + item)
        }
      })
    })
}
//车票信息首页展示
const chepiaoxinxiHomeList = ref([])
const getchepiaoxinxiHomeList = () => {
  let params = {
    page: 1,
    limit: 6,
    sort: 'id',
    order: 'desc',
  }
  context
    ?.$http({
      url: 'chepiaoxinxi/list',
      method: 'get',
      params: params,
    })
    .then((res) => {
      chepiaoxinxiHomeList.value = res.data.data.list
      chepiaoxinxiHomeList.value.forEach((item) => {
        if (!isHttp(item.qichetupian)) {
          item.imgUrls = item.qichetupian
            .split(',')
            .map((item) => context.$config.url + item)
        }
      })
    })
}
//公交路线首页展示
const gongjiaoluxianHomeList = ref([])
const getgongjiaoluxianHomeList = () => {
  let params = {
    page: 1,
    limit: 6,
    sort: 'id',
    order: 'desc',
  }
  context
    ?.$http({
      url: 'gongjiaoluxian/list',
      method: 'get',
      params: params,
    })
    .then((res) => {
      gongjiaoluxianHomeList.value = res.data.data.list
      gongjiaoluxianHomeList.value.forEach((item) => {
        if (!isHttp(item.fengmian)) {
          item.imgUrls = item.fengmian
            .split(',')
            .map((item) => context.$config.url + item)
        }
      })
    })
}
//系统公告弹窗
import formModel from './news/formModel'
const newsFormModelRef = ref(null)
//系统公告
const newsList = ref([])
const getNewsList = () => {
  context
    ?.$http({
      url: 'news/list',
      method: 'get',
      params: {
        page: 1,
        limit: 4,
        sort: 'id',
        order: 'desc',
      },
    })
    .then((res) => {
      newsList.value = res.data.data.list
      newsList.value.forEach((item) => {
        if (!isHttp(item.picture)) {
          item.imgUrl = context.$config.url + item.picture.split(',')[0]
        }
      })
    })
}
const newsDetailClick = (item) => {
  if (item && item.id) {
    newsFormModelRef.value.init(item.id)
  }
}
//判断图片链接是否带http
const isHttp = (str) => {
  return str && str.substr(0, 4) == 'http'
}
//跳转详情
const detailClick = (table, id) => {
  router.push(`/index/${table}Detail?id=${id}`)
}
const moreClick = (table) => {
  router.push(`/index/${table}List`)
}
const init = () => {
  //车站信息首页展示
  getchezhanxinxiHomeList()
  //车票信息首页展示
  getchepiaoxinxiHomeList()
  //公交路线首页展示
  getgongjiaoluxianHomeList()
  //系统公告
  getNewsList()
}
init()
</script>

<style lang="scss">
.home_box {
}

// 推荐
.recomList_view {
  .recomList_title {
  }
  // list
  .recommend_list_one {
    .recommend_item {
    }
    .recommend_img_box {
      .recommend_img {
      }
    }
    .recommend_content {
      .recommend_title {
      }
      .recommend_price {
      }
      .recommend_bottom {
        .recommend_like {
          .like_icon {
          }
          .num {
          }
        }
        .recommend_collect {
          .el-icon {
          }
          .num {
          }
        }
        .recommend_clickNum {
          color: #999;
          display: flex;
          font-size: 16px;
          align-items: center;
          .el-icon {
            margin: 0 4px 0 0;
            color: inherit;
          }
          .num {
            color: inherit;
          }
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1.05) skew(0deg, 0deg)
      translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .recommend_more_view {
    .recommend_more_text {
    }
  }
}
// 推荐
// 新闻资讯
.newsList_view {
  .newsList_title {
  }
  // list
  .news_list_one {
    display: flex;
    flex-wrap: wrap;
    .news_item {
      box-shadow: 0 4px 6px rgba(0, 0, 0, 0.3);
      margin: 0 10px 10px;
      background: #fff;
      display: flex;
      width: calc(33% - 20px);
      align-items: center;
      .news_img_box {
        width: 40%;
        font-size: 0;
        .news_img {
          object-fit: cover;
          width: 100%;
          height: 200px;
        }
      }
      .news_content {
        margin: 0 0 0 20px;
        width: calc(60% - 20px);
        .news_title {
          font-weight: bold;
          font-size: 20px;
        }
        .news_text {
          font-size: 14px;
          line-height: 1.5;
        }
        .news_time {
          color: #999;
          width: 100%;
          text-align: right;
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .news_more_view {
    .news_more_text {
    }
    .el-icon {
    }
  }
}
// 新闻资讯
// 首页展示
.homeList_view {
  .homeList_title {
  }
  // list
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .homeList_more_view {
    cursor: pointer;
    .homeList_more_text {
    }
  }
}
// 首页展示
</style>
<style>
.home_box {
  width: 100%;
  margin: 0px auto;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
}
.home_box .appendBox1 {
  width: 100%;
  height: 299px;
  background: url(http://localhost:8080/smartMobility/file/708c7343aeeb4d728265133426b664a4.jpg)
    no-repeat center top / 100% 100%;
  order: 5;
}
/* 总盒子 */
.homeList_view {
  width: 100%;
  margin: 0;
  padding: 20px calc((100% - 1200px) / 2) 50px;
  background: #fff;
  overflow: hidden;
  position: relative;
  order: 8;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
}
/* 标题 */
.homeList_view .homeList_title {
  width: 101%;
  margin: 30px auto;
  background: url(http://localhost:8080/smartMobility/file/912a024715984916b64bb5504ea085ca.png)
    no-repeat center bottom;
  text-align: center;
  padding: 0 0 20px;
  font-size: 42px;
  color: var(--theme-color);
  font-weight: 600;
}
/* 分类 */
.homeList_view .categoryList {
  width: 240px;
  display: block;
  flex-wrap: wrap;
  margin-left: 50px;
  order: 4;
}
.homeList_view .categoryList .item {
  background: var(--theme-color);
  line-height: 50px;
  color: #fff;
  text-align: center;
  margin: 0 0 8px;
  cursor: pointer;
  font-size: 16px;
}
.homeList_view .categoryList .item:hover {
  background: #000;
  color: #fff;
}

/* 样式七 总盒子 */
.homeList_view .homeList {
  width: calc(100% - 320px);
  margin: 0;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
  order: 2;
  flex: 1;
}
.homeList_view .homeList .item {
  width: calc(32% - 0px);
  margin: 0px 0px 20px;
  background: none;
  cursor: pointer;
  overflow: hidden;
  position: relative;
}
.homeList_view .homeList .item .img-box {
  width: 100%;
  height: 250px;
  overflow: hidden;
  margin: 0px;
  text-align: center;
}
.homeList_view .homeList .item .img-box img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}
.homeList_view .homeList .item .content-box {
  width: 100%;
  position: absolute;
  left: 0px;
  bottom: -100%;
  background: rgba(255, 255, 255, 0.8);
  padding: 10px 40px;
  transition: all 0.5s;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  align-content: center;
}
.homeList_view .homeList .item:hover .content-box {
  bottom: 0px;
  background: rgba(0, 0, 0, 0.5);
  height: 250px;
}

.homeList_view .homeList .item .content-box .title {
  width: 100%;
  line-height: 24px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.homeList_view .homeList .item:hover .content-box .title {
  color: #eee;
}
.homeList_view .homeList .item .content-box .price {
  width: 100%;
  color: #f00;
  font-size: 16px;
}
.homeList_view .homeList .item:hover .content-box .price {
}
.homeList_view .homeList .item .content-box .statistic {
  width: 100%;
  display: none;
  align-items: center;
  justify-content: flex-start;
  margin: 10px 0 0;
}
.homeList_view .homeList .item:hover .content-box .statistic {
  color: #ccc;
}
.homeList_view .homeList .item .content-box .statistic .iconfont {
  color: inherit;
  margin: 0px 4px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .num {
  color: inherit;
}
.homeList_view .homeList .item .content-box .statistic .like {
  display: flex;
  align-items: center;
  color: inherit;
  font-size: 16px;
  margin: 0px 10px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .collect {
  display: flex;
  align-items: center;
  color: inherit;
  font-size: 16px;
  margin: 0px 10px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .clickNum {
  display: flex;
  align-items: center;
  color: inherit;
  font-size: 16px;
  margin: 0px 10px 0px 0px;
}
.homeList_view .homeList_more_view {
  width: 101%;
  color: var(--theme-color);
  border: 1px solid var(--button-border-color);
  padding: 10px;
  clear: both;
  text-align: center;
  order: 22;
}

/* 总盒子 */
.newsList_view {
  width: 100%;
  margin: 0;
  padding: 60px 0;
  background: url(http://localhost:8080/smartMobility/file/15abf18c1acf46b6b9672797b06597d5.gif);
  overflow: hidden;
  position: relative;
  order: 12;
  display: block;
}
/* 自定义 start*/
.newsList_view .ntitle {
  width: 1200px;
  margin: 0 auto;
  background: url(http://localhost:8080/smartMobility/file/d6fe1c51711a4cb5a8c5256a338f33fc.png)
    no-repeat center bottom;
  text-align: center;
  padding: 0 0 20px;
}
.newsList_view .ntitle .n1 {
  display: block;
  font-size: 42px;
  color: var(--theme-color);
  font-weight: 600;
}
.newsList_view .ntitle .n2 {
  display: block;
  font-size: 18px;
  line-height: 30px;
  color: #ccc;
  margin-left: 5px;
}
.newsList_view .nlist {
  width: 1200px;
  margin: 30px auto 0;
}
.newsList_view .nlist ul {
  margin: 0;
  padding: 0;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: space-between;
}
.newsList_view .nlist ul li {
  width: 48%;
  text-align: left;
  background: none;
  border: 0px dashed #aaa;
  cursor: pointer;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: space-between;
  margin: 0 0 30px;
}
.newsList_view .nlist ul li:last-child {
  border-bottom: none;
}
.newsList_view .nlist ul li .imgbox {
  width: 100px;
  height: 100px;
}
.newsList_view .nlist ul li .imgbox img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.newsList_view .nlist ul li .tim {
  display: flex;
  flex-wrap: wrap;
  width: 80px;
}
.newsList_view .nlist ul li .tim .t1 {
  width: 100%;
  text-align: center;
  font-size: 48px;
  line-height: 1;
  border-bottom: 1px solid #ddd;
  color: #ddd;
}
.newsList_view .nlist ul li .tim .t2 {
  width: 100%;
  text-align: center;
  line-height: 30px;
  color: #ddd;
}
.newsList_view .nlist ul li .infobox {
  width: calc(100% - 110px);
  flex: 1;
  padding: 0 20px 20px;
}
.newsList_view .nlist ul li .infobox .nam {
  color: #ccc;
  font-size: 16px;
  font-weight: 600;
}
.newsList_view .nlist ul li .infobox .info {
  color: #888;
  font-size: 15px;
  line-height: 24px;
  height: 48px;
  overflow: hidden;
  margin-top: 5px;
}
/* 更多 */
.newsList_view .nmore {
  width: 1200px;
  margin: 10px auto;
  display: block;
  color: #ccc;
  border: 1px solid #ffffff50;
  padding: 10px;
  clear: both;
  text-align: center;
}
/* 自定义 end*/
</style>
