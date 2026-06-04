package com.km.erp.erpcore.jsp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/employeesServlet")
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1001L, "김철수", "인사팀"));
        employees.add(new Employee(1002L, "이영희", "개발팀"));
        employees.add(new Employee(1003L, "박민수", "총무팀"));

        out.println("<html>");
        out.println("<head>");
        out.println("<title>사원 목록</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h1>사원 목록</h1>");

        out.println("<table border='1'>");

        out.println("<tr>");
        out.println("<th>사번</th>");
        out.println("<th>이름</th>");
        out.println("<th>부서</th>");
        out.println("</tr>");

        for (Employee employee : employees) {

            out.println("<tr>");

            out.println("<td>");
            out.println(employee.getId());
            out.println("</td>");

            out.println("<td>");
            out.println(employee.getName());
            out.println("</td>");

            out.println("<td>");
            out.println(employee.getDepartment());
            out.println("</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("</body>");
        out.println("</html>");
    }
}
