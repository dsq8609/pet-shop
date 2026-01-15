<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="card">
    <h2>注册</h2>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/register" method="post">
        <div style="margin:8px 0">
            <div>用户名</div>
            <input class="input" name="username" oninput="window.scheduleUsernameCheck(this,'register-username-hint')" />
            <div id="register-username-hint" class="input-hint"></div>
        </div>
        <div style="margin:8px 0">
            <div>密码</div>
            <input class="input" type="password" name="password" />
        </div>
        <div style="margin:8px 0">
            <div>邮箱</div>
            <input class="input" name="email" />
        </div>
        <div style="margin:8px 0">
            <div>电话</div>
            <input class="input" name="phone" />
        </div>
        <div style="margin:8px 0">
            <div>地址 1</div>
            <input class="input" name="address1" />
        </div>
        <div style="margin:8px 0">
            <div>地址 2</div>
            <input class="input" name="address2" />
        </div>
        <div style="margin:8px 0">
            <div>验证码</div>
            <input class="input" name="captcha" style="width:120px" />
            <img src="${pageContext.request.contextPath}/captcha?key=register" style="vertical-align:middle;cursor:pointer"
                 onclick="this.src='${pageContext.request.contextPath}/captcha?key=register&d='+Math.random()" />
        </div>
        <button class="btn" type="submit">注册</button>
    </form>
</div>

<%@ include file="include/footer.jsp" %>
