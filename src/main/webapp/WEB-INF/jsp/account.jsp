<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="card">
    <h2>个人信息</h2>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/account" method="post">
        <div style="margin:8px 0">
            <div>用户名</div>
            <input class="input" name="username" value="${account.username}"
                   oninput="window.scheduleUsernameCheck(this,'account-username-hint','${account.username}')" />
            <div id="account-username-hint" class="input-hint"></div>
        </div>
        <div style="margin:8px 0">
            <div>邮箱</div>
            <input class="input" name="email" value="${account.email}" />
        </div>
        <div style="margin:8px 0">
            <div>电话</div>
            <input class="input" name="phone" value="${account.phone}" />
        </div>
        <div style="margin:8px 0">
            <div>地址 1</div>
            <input class="input" name="address1" value="${account.address1}" />
        </div>
        <div style="margin:8px 0">
            <div>地址 2</div>
            <input class="input" name="address2" value="${account.address2}" />
        </div>
        <button class="btn" type="submit">保存</button>
    </form>
</div>

<%@ include file="include/footer.jsp" %>
