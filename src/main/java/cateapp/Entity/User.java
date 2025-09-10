package cateapp.Entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "username", nullable = false, unique = true)
	private String username;

	@Column(name = "password", nullable = false)
	private String password;

	@Column(name = "hoten", nullable = false)
	private String hoten;

	@Column(name = "email", nullable = true)
	private String email;

	@Column(name = "role_id", nullable = false)
	private int roleId; // 1: user, 2: manager, 3: admin

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	private List<Category> categories;

	// Constructors
	public User() {
	}

	public User(String username, String password, String hoten, String email, int roleId) {
		this.username = username;
		this.password = password;
		this.hoten = hoten;
		this.email = email;
		this.roleId = roleId;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getHoten() {
		return hoten;
	}

	public void setHoten(String hoten) {
		this.hoten = hoten;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getRoleId() {
		return roleId;
	}

	public void setRoleId(int roleId) {
		this.roleId = roleId;
	}

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}
}