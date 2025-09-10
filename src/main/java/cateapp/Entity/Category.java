package cateapp.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "category")
@NamedQuery(name="Category.findAll", query="SELECT v FROM Category v")
public class Category {
	@Id
	@Column(name = "cateid")
	private String cateid;

	@Column(name = "catename", nullable = false)
	private String catename;

	@Column(name = "icons", nullable = true)
	private String icons; 

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;

	public Category() {
	}

	public Category(String catename, String icons, User user) {
		this.catename = catename;
		this.icons = icons;
		this.user = user;
	}

	public String getCateid() {
		return cateid;
	}

	public void setCateid(String cateid) {
		this.cateid = cateid;
	}

	public String getCatename() {
		return catename;
	}

	public void setCatename(String catename) {
		this.catename = catename;
	}

	public String getIcons() {
		return icons;
	}

	public void setIcons(String icons) {
		this.icons = icons;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}