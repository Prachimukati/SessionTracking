package com.rays.servlet;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/upload")

public class UploadServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // ----- Text Fields -----
        String title = req.getParameter("title");
        String subtitle = req.getParameter("subtitle");

        // ----- File Fields -----
        Part doc1 = req.getPart("doc1");
        Part doc2 = req.getPart("doc2");

        // Folder to save uploaded files
        String uploadPath = "C:/uploads/";

        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        // ----- Save File 1 -----
        String fileName1 = doc1.getSubmittedFileName();
        doc1.write(uploadPath + fileName1);

        // ----- Save File 2 -----
        String fileName2 = doc2.getSubmittedFileName();
        doc2.write(uploadPath + fileName2);

        // Output
        resp.setContentType("text/html");
        resp.getWriter().write(
                "<h3>Files Uploaded Successfully!</h3>" +
                "<p>Title: " + title + "</p>" +
                "<p>Subtitle: " + subtitle + "</p>" +
                "<p>Saved: " + fileName1 + "</p>" +
                "<p>Saved: " + fileName2 + "</p>"
        );
    }
}
