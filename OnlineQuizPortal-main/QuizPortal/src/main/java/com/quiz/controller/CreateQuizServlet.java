package com.quiz.controller;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;

import com.quiz.dao.QuizDAO;
import com.quiz.model.Quiz;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CreateQuizServlet
 */
@WebServlet("/CreateQuizServlet")
public class CreateQuizServlet extends HttpServlet
{
	 protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
	        
	        request.setCharacterEncoding("UTF-8");

	        String title = request.getParameter("title");
	        String category = request.getParameter("category");

	        if (title == null || title.trim().isEmpty() ||
	            category == null || category.trim().isEmpty()) {
	            response.sendRedirect(request.getContextPath() + "/Admin/createQuiz.jsp?error=InvalidInput");
	            return;
	        }

	        Quiz quiz = new Quiz();
	        quiz.setQuizName(title);
	        quiz.setCategory(category);

	        QuizDAO dao = new QuizDAO();
	        boolean success = dao.addQuiz(quiz);

	        if (success) {
	            // Get the generated quiz ID
	            int quizId = dao.getLastInsertedQuizId(); // We will create this method in DAO

	            // Link questions automatically by category
	            dao.linkQuestionsByCategory(quizId, category);

	            // Redirect to quiz list or quiz detail page
	            response.sendRedirect(request.getContextPath() + "/Admin/quizDetail.jsp?quizId=" + quizId);
	        } else {
	            response.sendRedirect(request.getContextPath() + "/Admin/createQuiz.jsp?error=DatabaseError");
	        }

	    }
}
