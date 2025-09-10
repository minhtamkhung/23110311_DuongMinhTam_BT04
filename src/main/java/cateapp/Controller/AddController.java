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

@WebServlet(urlPatterns = { "/user/add", "/manager/add", "/admin/add" })
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
		maxFileSize = 1024 * 1024 * 10, // 10MB
		maxRequestSize = 1024 * 1024 * 50) // 50MB
public class AddController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CategoryService categoryService = new CategoryServiceImpl();
	private UserService userService = new UserServiceImpl();
	private static final String UPLOAD_DIRECTORY = "images";

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		User user = (User) req.getSession().getAttribute("user");
		String basePath = getBasePath(user.getRoleId());
		if (user.getRoleId() == 3) {
			List<User> allUsers = userService.findAll();
			req.setAttribute("allUsers", allUsers);
		}
		RequestDispatcher rd = req.getRequestDispatcher("/views/" + basePath + "/add-category.jsp");
		rd.forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			String cateidStr = req.getParameter("cateid");
			String catename = req.getParameter("catename");
			String userIdStr = req.getParameter("user_id");
			Part iconPart = req.getPart("icons");

			if (cateidStr == null || cateidStr.trim().isEmpty() || catename == null || catename.trim().isEmpty()) {
				req.setAttribute("error", "Cate ID and Category Name are required!");
				User user = (User) req.getSession().getAttribute("user");
				if (user.getRoleId() == 3) {
					List<User> allUsers = userService.findAll();
					req.setAttribute("allUsers", allUsers);
				}
				RequestDispatcher rd = req
						.getRequestDispatcher("/views/" + getBasePath(user.getRoleId()) + "/add-category.jsp");
				rd.forward(req, resp);
				return;
			}

			Category category = new Category();
			category.setCateid(cateidStr);
			category.setCatename(catename);
			User user = (User) req.getSession().getAttribute("user");
			if (user.getRoleId() == 3 && userIdStr != null) {
				Long userId = Long.parseLong(userIdStr);
				User selectedUser = userService.findById(userId);
				if (selectedUser != null) {
					category.setUser(selectedUser);
				} else {
					category.setUser(user);
				}
			} else {
				category.setUser(user);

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
			}
		} catch (Exception e) {
			e.printStackTrace();
			req.setAttribute("error", "Failed to add category: " + e.getMessage());
			User user = (User) req.getSession().getAttribute("user");
			if (user.getRoleId() == 3) {
				List<User> allUsers = userService.findAll();
				req.setAttribute("allUsers", allUsers);
			}
			RequestDispatcher rd = req
					.getRequestDispatcher("/views/" + getBasePath(user.getRoleId()) + "/add-category.jsp");
			rd.forward(req, resp);
		}
	}

	private String getBasePath(int roleId) {
		switch (roleId) {
		case 1:
			return "user";
		case 2:
			return "manager";
		case 3:
			return "admin";
		default:
			return "";
		}
	}
}