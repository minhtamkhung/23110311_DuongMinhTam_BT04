package cateapp.Controller;

import cateapp.Entity.Category;
import cateapp.Entity.User;
import cateapp.Service.CategoryService;
import cateapp.Service.Impl.CategoryServiceImpl;
import cateapp.Service.UserService;
import cateapp.Service.Impl.UserServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/user/edit/*", "/manager/edit/*", "/admin/edit/*"})
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
        maxFileSize = 1024 * 1024 * 10, // 10MB
        maxRequestSize = 1024 * 1024 * 50) // 50MB
public class EditController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CategoryService categoryService = new CategoryServiceImpl();
    private UserService userService = new UserServiceImpl();
    private static final String UPLOAD_DIRECTORY = "images";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String servletPath = req.getServletPath();
        String pathInfo = req.getPathInfo();
        System.out.println("Debug: Servlet Path = " + servletPath + ", Path Info = " + pathInfo);
        User user = (User) req.getSession().getAttribute("user");
        String basePath = getBasePath(user.getRoleId());

        if (pathInfo != null && !pathInfo.equals("/")) {
            String cateidStr = pathInfo.substring(1);
            System.out.println("Debug: Attempting to edit category with cateid = " + cateidStr);
            Category category = categoryService.findById(cateidStr);
            if (category != null) {
                System.out.println("Debug: Category found - cateid: " + category.getCateid() + ", catename: " + category.getCatename() + ", user_id: " + category.getUser().getId());
            } else {
                System.out.println("Debug: Category not found for cateid = " + cateidStr);
            }
            if (category != null) {
                if (user.getRoleId() == 3) { 
                    List<User> allUsers = userService.findAll();
                    req.setAttribute("allUsers", allUsers);
                    req.setAttribute("category", category);
                    req.setAttribute("cateidStr", cateidStr);
                    RequestDispatcher rd = req.getRequestDispatcher("/views/" + basePath + "/edit-category.jsp");
                    rd.forward(req, resp);
                } else if (user.getRoleId() == 2 && category.getUser().getRoleId() == 1) {
                    req.setAttribute("category", category);
                    req.setAttribute("cateidStr", cateidStr);
                    RequestDispatcher rd = req.getRequestDispatcher("/views/" + basePath + "/edit-category.jsp");
                    rd.forward(req, resp);
                } else if (category.getUser().getId().equals(user.getId())) {
                    req.setAttribute("category", category);
                    req.setAttribute("cateidStr", cateidStr);
                    RequestDispatcher rd = req.getRequestDispatcher("/views/" + basePath + "/edit-category.jsp");
                    rd.forward(req, resp);
                } else {
                    System.out.println("Debug: Access denied for role " + user.getRoleId() + ", redirecting to /" + basePath + "/home");
                    resp.sendRedirect(req.getContextPath() + "/" + basePath + "/home");
                }
            } else {
                System.out.println("Debug: Category null, redirecting to /" + basePath + "/home");
                resp.sendRedirect(req.getContextPath() + "/" + basePath + "/home");
            }
        } else {
            System.out.println("Debug: Invalid action or no action: Path Info = " + pathInfo);
            resp.sendRedirect(req.getContextPath() + "/" + basePath + "/home");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String cateidStr = req.getParameter("cateid");
            String catename = req.getParameter("catename");
            String userIdStr = req.getParameter("user_id"); // Lấy user_id từ form
            Part iconPart = req.getPart("icons");

            if (cateidStr == null || cateidStr.trim().isEmpty() || catename == null || catename.trim().isEmpty()) {
                req.setAttribute("error", "Cate ID and Category Name are required!");
                Category category = new Category();
                if (cateidStr != null) category.setCateid(cateidStr);
                if (catename != null) category.setCatename(catename);
                User user = (User) req.getSession().getAttribute("user");
                if (user.getRoleId() == 3) {
                    List<User> allUsers = userService.findAll();
                    req.setAttribute("allUsers", allUsers);
                }
                req.setAttribute("category", category);
                req.setAttribute("cateidStr", cateidStr);
                RequestDispatcher rd = req.getRequestDispatcher("/views/" + getBasePath(user.getRoleId()) + "/edit-category.jsp");
                rd.forward(req, resp);
                return;
            }

            Category category = categoryService.findById(cateidStr);
            if (category == null) {
                req.setAttribute("error", "Category not found with Cate ID: " + cateidStr);
                RequestDispatcher rd = req.getRequestDispatcher("/views/" + getBasePath(((User) req.getSession().getAttribute("user")).getRoleId()) + "/categories.jsp");
                rd.forward(req, resp);
                return;
            }

            category.setCatename(catename);
            User user = (User) req.getSession().getAttribute("user");
            if (user.getRoleId() == 3 && userIdStr != null) { // Admin thay đổi user_id
                Long userId = Long.parseLong(userIdStr);
                User selectedUser = userService.findById(userId);
                if (selectedUser != null) {
                    category.setUser(selectedUser);
                }
            }

            if (iconPart != null && iconPart.getSize() > 0) {
                String applicationPath = req.getServletContext().getRealPath("");
                String uploadPath = applicationPath + File.separator + UPLOAD_DIRECTORY;
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }
                String originalFileName = iconPart.getSubmittedFileName();
                String ext = originalFileName.substring(originalFileName.lastIndexOf("."));
                String fileName = System.currentTimeMillis() + ext;
                String filePath = uploadPath + File.separator + fileName;
                iconPart.write(filePath);
                category.setIcons(fileName);
            }

            categoryService.update(category);
            resp.sendRedirect(req.getContextPath() + "/" + getBasePath(user.getRoleId()) + "/home");
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Failed to update category: " + e.getMessage());
            Category category = new Category();
            String cateidStr = req.getParameter("cateid");
            String catename = req.getParameter("catename");
            if (cateidStr != null) category.setCateid(cateidStr);
            if (catename != null) category.setCatename(catename);
            User user = (User) req.getSession().getAttribute("user");
            if (user.getRoleId() == 3) {
                List<User> allUsers = userService.findAll();
                req.setAttribute("allUsers", allUsers);
            }
            req.setAttribute("category", category);
            req.setAttribute("cateidStr", cateidStr);
            RequestDispatcher rd = req.getRequestDispatcher("/views/" + getBasePath(user.getRoleId()) + "/edit-category.jsp");
            rd.forward(req, resp);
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