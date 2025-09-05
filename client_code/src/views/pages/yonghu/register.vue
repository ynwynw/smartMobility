<template>
  <div>
    <div class="register_view">
      <el-form :model="registerForm" class="register_form">
        <div class="title_view">{{ projectName }}注册</div>
        <div class="list_item">
          <div class="list_label">用户账号：</div>
          <input
            class="list_inp"
            v-model="registerForm.yonghuzhanghao"
            placeholder="请输入用户账号"
            type="text"
          />
        </div>
        <div class="list_item">
          <div class="list_label">用户密码：</div>
          <input
            class="list_inp"
            v-model="registerForm.yonghumima"
            placeholder="请输入用户密码"
            type="password"
          />
        </div>
        <div class="list_item">
          <div class="list_label">确认用户密码：</div>
          <input
            class="list_inp"
            v-model="registerForm.yonghumima2"
            type="password"
            placeholder="请输入确认用户密码"
          />
        </div>
        <div class="list_item">
          <div class="list_label">用户姓名：</div>
          <input
            class="list_inp"
            v-model="registerForm.yonghuxingming"
            placeholder="请输入用户姓名"
            type="text"
          />
        </div>
        <div class="list_item">
          <div class="list_label">头像：</div>
          <div class="list_file_list">
            <uploads
              action="file/upload"
              tip="请上传头像"
              style="width: 100%; text-align: left"
              :fileUrls="registerForm.touxiang ? registerForm.touxiang : ''"
              @change="touxiangUploadSuccess"
            >
            </uploads>
          </div>
        </div>
        <div class="list_item">
          <div class="list_label">性别：</div>
          <el-select
            class="list_sel"
            v-model="registerForm.xingbie"
            placeholder="请选择性别"
          >
            <el-option
              v-for="item in yonghuxingbieLists"
              :label="item"
              :value="item"
            ></el-option>
          </el-select>
        </div>
        <div class="list_item">
          <div class="list_label">电话号码：</div>
          <input
            class="list_inp"
            v-model="registerForm.dianhuahaoma"
            placeholder="请输入电话号码"
            type="text"
          />
        </div>
        <div class="list_item">
          <div class="list_label">邮箱：</div>
          <input
            class="list_inp"
            v-model="registerForm.email"
            placeholder="邮箱"
          />
        </div>
        <div class="list_code">
          <div class="list_code_label">验证码：</div>
          <div class="list_code_item">
            <input
              class="list_code_inp"
              v-model="emailCode"
              placeholder="请输入验证码"
            />
            <el-button
              class="list_code_btn"
              :disabled="getCodeType"
              :type="getCodeType ? 'info' : 'primary'"
              @click="getEmailCode"
              >{{ setCode }}</el-button
            >
          </div>
        </div>
        <div class="list_btn">
          <el-button class="register" type="success" @click="handleRegister"
            >注册</el-button
          >
          <div class="r-login" @click="close">已有账号，直接登录</div>
        </div>
      </el-form>
    </div>
  </div>
</template>
<script setup>
import { ref, getCurrentInstance, nextTick, onMounted } from 'vue'
const context = getCurrentInstance()?.appContext.config.globalProperties
const projectName = context?.$project.projectName
//获取注册类型
import { useRoute } from 'vue-router'
const route = useRoute()
const tableName = ref('yonghu')

//公共方法
const getUUID = () => {
  return new Date().getTime()
}

const registerForm = ref({
  xingbie: '',
})
//验证码
const time = ref(0)
const setCode = ref('发送验证码')
const getCodeType = ref(false)
const timer = () => {
  if (time.value > 0) {
    getCodeType.value = true
    setCode.value = time.value + 's'
    time.value--
    setTimeout(() => {
      timer()
    }, 1000)
  } else {
    time.value = 0
    setCode.value = '发送验证码'
    getCodeType.value = false
  }
}
//邮箱验证码
const emailCode = ref('')
const getEmailCode = () => {
  if (!registerForm.value.email) {
    context?.$toolUtil.message(`邮箱不能为空`, 'error')
    return false
  }
  if (!context?.$toolUtil.isEmail(registerForm.value.email)) {
    context?.$toolUtil.message(`邮箱格式不正确`, 'error')
    return false
  }
  time.value = 60
  timer()
  context
    ?.$http({
      url: `${tableName.value}/sendemail?email=` + registerForm.value.email,
      method: 'get',
    })
    .then((res) => {
      context?.$toolUtil.message(`发送成功`, 'success')
    })
}
const yonghuxingbieLists = ref([])
const init = () => {
  yonghuxingbieLists.value = '男,女'.split(',')
}
const touxiangUploadSuccess = (fileUrls) => {
  registerForm.value.touxiang = fileUrls
}
// 多级联动参数
//注册按钮
const handleRegister = () => {
  let url = tableName.value + '/register'
  if (!registerForm.value.yonghuzhanghao) {
    context?.$toolUtil.message(`用户账号不能为空`, 'error')
    return false
  }
  if (!registerForm.value.yonghumima) {
    context?.$toolUtil.message(`用户密码不能为空`, 'error')
    return false
  }
  if (registerForm.value.yonghumima != registerForm.value.yonghumima2) {
    context?.$toolUtil.message('两次密码输入不一致', 'error')
    return false
  }
  if (!registerForm.value.yonghuxingming) {
    context?.$toolUtil.message(`用户姓名不能为空`, 'error')
    return false
  }
  if (registerForm.value.touxiang != null) {
    registerForm.value.touxiang = registerForm.value.touxiang.replace(
      new RegExp(context?.$config.url, 'g'),
      ''
    )
  }
  if (
    registerForm.value.dianhuahaoma &&
    !context?.$toolUtil.isMobile(registerForm.value.dianhuahaoma)
  ) {
    context?.$toolUtil.message(`电话号码应输入手机格式`, 'error')
    return false
  }
  if (
    registerForm.value.email &&
    !context?.$toolUtil.isEmail(registerForm.value.email)
  ) {
    context?.$toolUtil.message(`邮箱应输入邮件格式`, 'error')
    return false
  }
  url = tableName.value + '/register?emailcode=' + emailCode.value
  if (
    registerForm.value.email &&
    !context?.$toolUtil.isEmail(registerForm.value.email)
  ) {
    context?.$toolUtil.message('请输入正确的邮箱格式', 'error')
    return false
  }
  if (!emailCode.value) {
    context?.$toolUtil.message('验证码不能为空', 'error')
    return false
  }
  context
    ?.$http({
      url: url,
      method: 'post',
      data: registerForm.value,
    })
    .then((res) => {
      context?.$toolUtil.message('注册成功', 'success', (obj) => {
        context?.$router.push({
          path: '/login',
        })
      })
    })
}
//返回登录
const close = () => {
  context?.$router.push({
    path: '/login',
  })
}
init()
onMounted(() => {})
</script>
<style lang="scss" scoped>
.register_view {
  background-image: url('http://localhost:8080/smartMobility/file/a2050d8eb29e4856a2141abfc36d544c.jpg') !important;
  // 表单盒子
  .register_form {
  }
  // 标题样式
  .title_view {
    padding: 0 0 30px 120px;
    color: #333;
    width: 100%;
    font-size: 22px;
    text-align: center;
  }
  // item盒子
  .list_item {
    // label
    .list_label {
    }
    // 输入框
    :deep(.list_inp) {
    }
  }
  // 验证码盒子
  .list_code {
    // 验证码label
    .list_code_label {
    }
    // 验证码item
    .list_code_item {
      // 输入框
      :deep(.list_code_inp) {
      }
      // 验证码按钮
      .list_code_btn {
      }
    }
  }
  //下拉框样式
  :deep(.list_sel) {
    //去掉默认样式
    .select-trigger {
      height: 100%;
      .el-input {
        height: 100%;
      }
    }
  }
  //图片上传样式
  .list_file_list {
    //提示语
    :deep(.el-upload__tip) {
    }
    //外部盒子
    :deep(.el-upload--picture-card) {
      //图标
      .el-icon {
      }
    }
    :deep(.el-upload-list__item) {
    }
  }
  //按钮盒子
  .list_btn {
    //注册按钮
    .register {
    }
    //注册按钮悬浮样式
    .register:hover {
    }
    //已有账号
    .r-login {
    }
  }
}
</style>
<style>
.register_view {
  min-height: 100vh;
  position: relative;
  background: url(http://localhost:8080/smartMobility/file/a2050d8eb29e4856a2141abfc36d544c.jpg)
    no-repeat center center / 100% 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.register_view .register_form {
  width: 650px;
  box-shadow: rgb(187, 187, 187) 0px 4px 9px;
  padding: 30px 60px 30px 40px;
  margin: 0 40% 0 0;
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  border-radius: 10px;
  background: rgba(255, 255, 255, 1);
  box-shadow: none;
  font-size: 24px;
}

.register_view .outTitle_view {
  display: flex;
  align-items: center;
  padding: 0px 0px 60px;
  position: absolute;
  left: 40px;
  top: 20px;
}
.register_view .outTitle_view .outTilte {
  color: var(--theme);
  font-size: 24px;
  font-weight: 600;
}

.register_view .register_form .list_item {
  display: flex;
  align-items: center;
  width: 100%;
  justify-content: center;
  margin: 0px 10px 20px 0px;
}
.register_view .register_form .list_item .list_label {
  width: 120px;
  text-align: right;
  font-size: 16px;
}
.register_view .register_form .list_item .list_inp {
  height: 40px;
  line-height: 40px;
  border: none;
  border: 1px solid #ddd;
  padding: 0px 10px;
  width: calc(100% - 120px);
  color: #999;
  font-size: 16px;
  background: #fff;
}
.register_view .register_form .list_item .list_date {
  width: calc(100% - 120px) !important;
  height: 44px;
  line-height: 44px;
  border: none;
  border: 1px solid #ddd;
  box-sizing: border-box;
  border-radius: 0px;
  color: #999;
  font-size: 16px;
  background: #fff;
}
.register_view .register_form .list_item .list_sel {
  line-height: 36px;
  border: none;
  border: 1px solid #ddd;
  box-sizing: border-box;
  width: calc(100% - 120px);
  padding: 0px 10px;
  border-radius: 0px;
  color: #999;
  font-size: 16px;
  background: #fff;
}

.register_view .register_form .list_item .list_file_list {
  width: calc(100% - 120px);
}

.register_view .register_form .list_item .el-upload--picture-card {
  background-color: rgb(255, 255, 255);
  width: 90px;
  height: 60px;
  line-height: 60px;
  text-align: center;
  border: 1px solid #ddd;
  border-radius: 0px;
  cursor: pointer;
}

.register_view .register_form .list_item .el-upload--picture-card .el-icon {
  font-size: 22px;
  color: rgb(153, 153, 153);
}

.register_view .register_form .list_item .el-upload__tip {
  font-size: 16px;
  color: rgb(153, 153, 153);
  margin: 7px 0px 0px;
  display: flex;
  align-items: center;
  justify-content: flex-start;
}

.register_view .register_form .list_item .el-upload-dragger {
  background-color: rgb(255, 255, 255);
  border: 1px solid #ddd;
  border-radius: 0px;
  box-sizing: border-box;
  width: 100%;
  height: auto;
  text-align: center;
  cursor: pointer;
  overflow: hidden;
  padding: 10px;
}

.register_view .register_form .list_item .el-upload-dragger .el-icon--upload {
  font-size: 60px;
  color: var(--theme);
  line-height: 50px;
  margin: 0px;
}

.register_view .register_form .list_item .el-upload-dragger .el-upload__text {
  font-size: 16px;
  color: rgb(153, 153, 153);
  margin: 5px 0px 0px;
}

.register_view
  .register_form
  .list_item
  .el-upload-dragger
  .el-upload__text
  em {
  color: var(--theme);
}

.register_view .register_form .list_item .list_radio {
  display: flex;
  width: calc(100% - 120px);
  align-items: center;
  flex-wrap: wrap;
}

.register_view .register_form .list_item .list_radio .el-radio {
  width: auto;
  margin: 0px 20px 0px 0px;
  display: flex;
  align-items: center;
}

.register_view
  .register_form
  .list_item
  .list_radio
  .el-radio
  .el-radio__inner {
  border-color: rgb(153, 153, 153);
  background: rgb(255, 255, 255);
}

.register_view
  .register_form
  .list_item
  .list_radio
  .el-radio.is-checked
  .el-radio__inner {
  border-color: var(--theme);
  background: var(--theme);
}

.register_view
  .register_form
  .list_item
  .list_radio
  .el-radio
  .el-radio__label {
  color: #999;
  font-size: 16px;
}

.register_view
  .register_form
  .list_item
  .list_radio
  .el-radio.is-checked
  .el-radio__label {
  color: var(--theme);
}

.register_view .register_form .list_item .list_checkbox {
  display: flex;
  width: calc(100% - 120px);
  flex-wrap: wrap;
  align-items: center;
}

.register_view .register_form .list_item .list_checkbox .el-checkbox {
  width: auto;
  margin: 0px 15px 0px 0px;
  display: flex;
  justify-content: center;
  align-items: center;
}

.register_view
  .register_form
  .list_item
  .list_checkbox
  .el-checkbox
  .el-checkbox__inner {
  border-color: #999;
  background: rgb(255, 255, 255);
}

.register_view
  .register_form
  .list_item
  .list_checkbox
  .el-checkbox.is-checked
  .el-checkbox__inner {
  border-color: var(--theme);
  background: var(--theme);
}

.register_view
  .register_form
  .list_item
  .list_checkbox
  .el-checkbox
  .el-checkbox__label {
  color: #999;
  font-size: 16px;
}

.register_view
  .register_form
  .list_item
  .list_checkbox
  .el-checkbox.is-checked
  .el-checkbox__label {
  color: #999;
}

.register_view .register_form .list_code {
  display: flex;
  align-items: center;
  width: 100%;
  justify-content: center;
  margin: 0px 10px 10px 0px;
}
.register_view .register_form .list_code .list_code_label {
  width: 120px;
  text-align: right;
  font-size: 16px;
}
.register_view .register_form .list_code .list_code_item {
  width: calc(100% - 120px);
  display: flex;
  align-items: center;
}
.register_view .register_form .list_code .list_code_item .list_code_inp {
  height: 36px;
  line-height: 36px;
  border: none;
  border: 1px solid #ddd;
  padding: 0px 10px;
  width: calc(100% - 110px);
  font-size: 16px;
}
.register_view .register_form .list_code .list_code_btn {
  padding: 0px;
  width: 100px;
  height: 36px;
  line-height: 36px;
  text-align: center;
  border-radius: 0;
  border: none;
  background: var(--theme);
  color: rgb(255, 255, 255);
  font-size: 16px;
  margin-left: 10px;
}

.register_view .register_form .list_btn {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  justify-content: center;
  width: 100%;
  margin: 20px 0px 0px;
  padding: 0 0 0 120px;
}

.register_view .register_form .list_btn .register {
  margin: 0px 0px 12px 0px;
  padding: 0px 10px;
  width: auto;
  height: 40px;
  font-size: 18px;
  color: rgb(255, 255, 255);
  border-radius: 0;
  border: 0px;
  cursor: pointer;
  background: var(--theme);
  min-width: 100%;
  letter-spacing: 4px;
}

.register_view .register_form .list_btn .r-login {
  width: 100%;
  text-align: right;
  cursor: pointer;
  padding: 10px 0px 0px;
  color: #666;
  font-size: 16px;
}
.register_view .register_form .list_btn .r-login:hover {
  text-decoration: underline;
}
</style>
