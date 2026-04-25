<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Create Account</title>
    </head>
    <body>

        <h2>Create New Account</h2>

        <form action="MainController" method="POST">
            Username (6-20): 
            <input type="text" name="txtUsername" value="${param.txtUsername}" />

            <c:if test="${not empty requestScope.CREATE_ERRORS.usernameLengthError}">
                <font color="red">${requestScope.CREATE_ERRORS.usernameLengthError}</font>
            </c:if>

            <c:if test="${not empty requestScope.CREATE_ERRORS.usernameIsExisted}">
                <font color="red">${requestScope.CREATE_ERRORS.usernameIsExisted}</font>
            </c:if>
            <br/><br/>

            Password (6-30): 
            <input type="password" name="txtPassword" />
            <c:if test="${not empty requestScope.CREATE_ERRORS.passwordLengthError}">
                <font color="red">${requestScope.CREATE_ERRORS.passwordLengthError}</font>
            </c:if>
            <br/><br/>

            Confirm Password: 
            <input type="password" name="txtConfirm" />
            <c:if test="${not empty requestScope.CREATE_ERRORS.confirmLengthErr}">
                <font color="red">${requestScope.CREATE_ERRORS.confirmLengthErr}</font>
            </c:if>
            <br/><br/>

            FullName (2-50): 
            <input type="text" name="txtFullName" value="${param.txtFullName}" />
            <c:if test="${not empty requestScope.CREATE_ERRORS.lastnameLengthError}">
                <font color="red">${requestScope.CREATE_ERRORS.lastnameLengthError}</font>
            </c:if>
            <br/><br/>

            <button type="submit" name="action" value="Create New Account">
                Create Account
            </button>

        </form>

        <br/>
        <a href="login.html">Back to Login</a>

    </body>
</html>