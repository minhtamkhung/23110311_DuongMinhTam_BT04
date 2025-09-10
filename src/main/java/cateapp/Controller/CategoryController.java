package cateapp.Controller;

import cateapp.Entity.Category;
import cateapp.Entity.User;
import cateapp.Service.CategoryService;
import cateapp.Service.Impl.CategoryServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet({"/user/home", "/manager/home", "/admin/home"})
public class CategoryController extends HttpServlet {
    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        
        if (user.getRoleId() == 2) {
            req.setAttribute("categories", categoryService.findByUserId(user.getId()));
        } else {
            req.setAttribute("categories", categoryService.findAll());
        }
        String path = getBasePath(user.getRoleId()) + "/categories.jsp";
        req.getRequestDispatcher("/views/" + path).forward(req, resp);
    }

    private String getBasePath(int roleId) {
        switch (roleId) {
            case 1: return "user";
            case 2: return "manager";
            case 3: return "admin";
            default: return "";
        }
    }
}