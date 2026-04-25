<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Search Page</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="styles/main.css">
    </head>
    <body>
        <div class="card large">
            <h1>Search Directory</h1>
            
            <form action="MainController" method="GET" style="flex-direction: row; align-items: flex-end;">
                <div class="input-group" style="flex: 1;">
                    <label>Search Keyword</label>
                    <input type="text" name="txtSearchValue" value="${param.txtSearchValue}" placeholder="Enter keyword to search..." />
                </div>
                <div class="button-group" style="margin-top: 0;">
                    <input type="submit" value="Search" name="action" style="flex: 0 0 120px;" />
                </div>
            </form>

            <c:set var="searchValue" value="${param.txtSearchValue}"/>
            <c:if test="${not empty searchValue}">
                <c:set var="result" value="${requestScope.SEARCH_RESULT}"/>
                
                <c:if test="${not empty result}">
                    <div class="table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>No.</th>
                                    <th>Username</th>
                                    <th>Password</th>
                                    <th>Full name</th>
                                    <th>Role</th>
                                    <th>Delete</th>
                                    <th>Update</th>
                                </tr>
                            </thead>
                            <tbody> 
                                <c:forEach items="${result}" var="dto" varStatus="counter">
                                <form action="MainController" method="POST">
                                    <tr>
                                        <td>${counter.count}</td>
                                        <td>
                                            ${dto.username}
                                            <input type="hidden" name="txtUsername" value="${dto.username}" />
                                        </td>
                                        <td>
                                            <input type="text" name="txtPassword" value="${dto.password}" />
                                        </td>
                                        <td>
                                            ${dto.fullName}
                                        </td>
                                        <td class="text-center">
                                            <input type="checkbox" name="chkAdmin" value="ON" <c:if test="${dto.role}">checked="checked"</c:if> />
                                        </td>
                                        <td>
                                            <c:url var="deleteLink" value="MainController">
                                                <c:param name="action" value="Delete"/>
                                                <c:param name="pk" value="${dto.username}"/>
                                                <c:param name="lastSearchValue" value="${searchValue}"/>
                                            </c:url>
                                            <a href="${deleteLink}" onclick="return confirm('Are you sure you want to delete account: ${dto.username}?');">Delete</a>
                                        </td>
                                        <td>
                                            <input type="submit" value="Update" name="action" />
                                            <input type="hidden" name="lastSearchValue" value="${searchValue}" />
                                        </td>
                                    </tr>
                                </form>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:if>

                <c:if test="${empty result}">
                    <div class="error-message mt-4">
                        No record is matched!
                    </div>
                </c:if>
            </c:if>
            <div class="text-center mt-4">
                 <a href="login.html">Logout</a>
            </div>
        </div>
    </body>
</html>
