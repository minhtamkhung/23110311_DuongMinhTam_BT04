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

@WebServlet({"/user/delete/*", "/manager/delete/*", "/admin/delete/*"})
public class DeleteController extends HttpServlet {
    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String servletPath = req.getServletPath();
        String pathInfo = req.getPathInfo();
        System.out.println("Debug: Servlet Path = " + servletPath + ", Path Info = " + pathInfo);
        User user = (User) req.getSession().getAttribute("user");
        String basePath = getBasePath(user.getRoleId());

        if (pathInfo != null && !pathInfo.equals("/")) {
            String cateidStr = pathInfo.substring(1);
            System.out.println("Debug: Attempting to delete category with cateid = " + cateidStr);
            Category category = categoryService.findById(cateidStr);
            if (category != null) {
                System.out.println("Debug: Category found - cateid: " + category.getCateid() + ", catename: " + category.getCatename() + ", user_id: " + category.getUser().getId());
            } else {
                System.out.println("Debug: Category not found for cateid = " + cateidStr);
            }
            if (category != null) {
                if (user.getRoleId() == 3) { 
                    categoryService.remove(cateidStr);
                    System.out.println("Debug: Category deleted with cateid = " + cateidStr);
                } else if (user.getRoleId() == 2 && category.getUser().getRoleId() == 1) { // Manager chỉ xóa danh mục của user
                    categoryService.remove(cateidStr);
                    System.out.println("Debug: Category deleted with cateid = " + cateidStr);
                } else if (category.getUser().getId().equals(user.getId())) { // User chỉ xóa danh mục của mình
                    categoryService.remove(cateidStr);
                    System.out.println("Debug: Category deleted with cateid = " + cateidStr);
                } else {
                    System.out.println("Debug: Access denied for role " + user.getRoleId() + ", no deletion performed");
                }
            }
            resp.sendRedirect(req.getContextPath() + "/" + basePath + "/home");
        } else {
            System.out.println("Debug: Invalid action or no action: Path Info = " + pathInfo);
            resp.sendRedirect(req.getContextPath() + "/" + basePath + "/home");
        }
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