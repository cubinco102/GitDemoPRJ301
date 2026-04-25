<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Create Account</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="styles/main.css">
    </head>
    <body>

        <div class="card">
            <h2>Create New Account</h2>

            <form action="MainController" method="POST">
                
                <div class="input-group">
                    <label>Username (6-20 characters)</label>
                    <input type="text" name="txtUsername" value="${param.txtUsername}" placeholder="Enter username" />
                    <c:if test="${not empty requestScope.CREATE_ERRORS.usernameLengthError}">
                        <font color="red">${requestScope.CREATE_ERRORS.usernameLengthError}</font>
                    </c:if>
                    <c:if test="${not empty requestScope.CREATE_ERRORS.usernameIsExisted}">
                        <font color="red">${requestScope.CREATE_ERRORS.usernameIsExisted}</font>
                    </c:if>
                </div>

                <div class="input-group">
                    <label>Password (6-30 characters)</label>
                    <input type="password" name="txtPassword" placeholder="Enter password" />
                    <c:if test="${not empty requestScope.CREATE_ERRORS.passwordLengthError}">
                        <font color="red">${requestScope.CREATE_ERRORS.passwordLengthError}</font>
                    </c:if>
                </div>

                <div class="input-group">
                    <label>Confirm Password</label>
                    <input type="password" name="txtConfirm" placeholder="Confirm password" />
                    <c:if test="${not empty requestScope.CREATE_ERRORS.confirmLengthErr}">
                        <font color="red">${requestScope.CREATE_ERRORS.confirmLengthErr}</font>
                    </c:if>
                </div>

                <div class="input-group">
                    <label>FullName (2-50 characters)</label>
                    <input type="text" name="txtFullName" value="${param.txtFullName}" placeholder="Enter full name" />
                    <c:if test="${not empty requestScope.CREATE_ERRORS.lastnameLengthError}">
                        <font color="red">${requestScope.CREATE_ERRORS.lastnameLengthError}</font>
                    </c:if>
                </div>

                <button type="submit" name="action" value="Create New Account" style="margin-top: 10px;">
                    Create Account
                </button>

            </form>

            <div class="text-center mt-4">
                <a href="login.html">Back to Login</a>
            </div>
        </div>

    </body>
</html>