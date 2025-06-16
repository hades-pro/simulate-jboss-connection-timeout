package com.edw.controller;

import com.edw.helper.DatabaseHelper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * <pre>
 *  com.edw.controller.IndexController
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 16 Jun 2025 14:39
 */
@WebServlet(name = "IndexController", urlPatterns = "/")
public class IndexController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private DatabaseHelper dbHelper = new DatabaseHelper();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // create a 10 second query
        String sql = "select pg_sleep(10)";

        try (Connection conn = dbHelper.getConnection();
             PreparedStatement preparedStmt = conn.prepareStatement(sql)) {

            // do some query
            ResultSet resultSet = preparedStmt.executeQuery();

        } catch (Exception e) {
            e.printStackTrace(); // we should see some timeout exception here
        }

        response.setContentType("application/json");

        PrintWriter out = response.getWriter();
        out.println("{\"hello\":\"world\"}");
    }

}
