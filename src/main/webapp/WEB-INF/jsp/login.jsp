<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="card">
    <h2>登录</h2>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <div style="margin:8px 0">
            <div>用户名</div>
            <input class="input" name="username" />
        </div>
        <div style="margin:8px 0">
            <div>密码</div>
            <input class="input" type="password" name="password" />
        </div>
        <div style="margin:8px 0">
            <div>验证码</div>
            <input class="input" name="captcha" style="width:120px" />
            <img src="${pageContext.request.contextPath}/captcha?key=login" style="vertical-align:middle;cursor:pointer"
                 onclick="this.src='${pageContext.request.contextPath}/captcha?key=login&d='+Math.random()" />
        </div>
        <button class="btn" type="submit">登录</button>
    </form>
</div>

<%@ include file="include/footer.jsp" %>
