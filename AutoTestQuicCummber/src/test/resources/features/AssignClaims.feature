@AssignClaims @SmokeTest
Feature: OrangeHRM Assign Claims 全流程测试
  验证Assign Claims的创建、详情验证、费用添加及记录查询，支持Chrome/Edge双浏览器

  Background: : 登录系统（前置条件）
    Given 初始化浏览器
    And 访问OrangeHRM登录页："https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
    And 等待登录页加载完成
    And 输入账号"Admin"和密码"admin123"
    And 点击"login"按钮提交
    Then 验证成功进入系统首页
    And 截图："01_登录成功首页"

  Scenario: 成功创建Assign Claims并添加Expenses
    # 1. 进入Claims页面
    When 点击左侧导航栏"Claim"菜单
    Then 验证跳转至Claims主页面
    And 截图："02_Claims主页面"

    # 2. 进入Employee Claims页面
    When 点击"Employee Claims"选项卡
    And 等待2秒
    Then 点击"Assign Claim"选项卡
    Then 验证显示"Create"可提交按钮
    And 截图："03_EmployeeClaims页面"

    # 3. 填写Create Claim表单
#    And 输入"b"
#    And 等待5秒
#    And 验证下拉框成功展开
#    And 选择第1个
#    And 等待2秒
    And 点击下拉选1
    And 等待1秒
    And 验证下拉选1成功展开
    And 选择"Travel Allowance"
#    And 选择第4个
#    And 等待1秒
#    And 点击下拉选2
#    And 等待1秒
#    And 验证下拉选2成功展开
#    And 选择第46个
#    And 等待1秒
#    And 截图："04_填写CreateClaim表单"
#    And 点击"Create"按钮提交

    # 4. 验证创建成功
#    Then 验证显示成功提示："Claim Request created successfully"
#    And 截图："05_CreateClaim成功提示"
#    And 跳转至Claim详情页
#
#    # 5. 验证详情页数据
#    Then 验证详情页数据与表单一致：
#      | 字段名         | 预期值          |
#      | Employee Name  | Amelia Brown    |
#      | Event          | Travel allowances |
#      | Currency       | Euro            |
#    And 截图："06_Claim详情页验证"
#
#    # 6. 添加Expense
#    When 点击"Add Expenses"按钮
#    And 填写Expense表单：
#      | 字段名         | 输入值          |
#      | Expense Type   | Transport       |
#      | Date           | 2024-10-18      |
#      | Amount         | 150.00          |
#    And 截图："07_填写AddExpense表单"
#    And 点击"Submit"按钮
#
#    # 7. 验证Expense添加成功
#    Then 验证显示成功提示："Expense added successfully"
#    And 截图："08_AddExpense成功提示"
#    And 验证Expense数据正确
#
#    # 8. 返回列表验证记录
#    When 点击"Back"按钮
#    Then 验证返回至Employee Claims列表
#    And 列表中存在目标记录："Amelia Brown"
#    And 截图："09_列表页验证记录"
#
#  Scenario: 清理环境
#   Then 关闭浏览器