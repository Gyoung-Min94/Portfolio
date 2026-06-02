<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.km.erp.erpcore.jsp.Employee" %>

<%

    /*
     * 실제 초기 JSP 프로젝트에서는
     * 아래와 같이 JSP 안에서 직접 JDBC를 사용하였다.
     *
     * String url = "jdbc:mysql://localhost:3306/erp";
     * String username = "root";
     * String password = "1234";
     *
     * Connection conn =
     *      DriverManager.getConnection(
     *          url,
     *          username,
     *          password
     *      );
     *
     * String sql =
     *      "SELECT emp_no, emp_name, department " +
     *      "FROM employee";
     *
     * PreparedStatement pstmt =
     *      conn.prepareStatement(sql);
     *
     * ResultSet rs =
     *      pstmt.executeQuery();
     *
     */

    // 현재는 DB가 없으므로 임시 데이터 사용

    List<Employee> employees = List.of(
            new Employee(
                    1001L,
                    "김철수",
                    "인사팀"
            ),
            new Employee(
                    1002L,
                    "이영희",
                    "개발팀"
            ),
            new Employee(
                    1003L,
                    "박민수",
                    "총무팀"
            )
    );

%>

<html>
<head>
    <title>사원 목록</title>
</head>
<body>

<h1>사원 목록</h1>

<table border="1">

    <tr>
        <th>사번</th>
        <th>이름</th>
        <th>부서</th>
    </tr>

    <%
        for(Employee employee : employees) {
    %>

    <tr>
        <td><%= employee.getId() %></td>
        <td><%= employee.getName() %></td>
        <td><%= employee.getDepartment() %></td>
    </tr>

    <%
        }
    %>

</table>

</body>
</html>