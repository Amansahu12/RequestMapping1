package com.example.demo.Dto;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "user2")
public class studentDto2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Sid;
    @Column
    private String fname;
    @Column
    private String lname;
    @Column
    private int physics;
    @Column
    private int chemistry;
    @Column
    private int maths;

    private boolean status;

    @Temporal(TemporalType.DATE)   // 🔥 MUST for Date
    @Column(name = "create_date")
    private Date createDate;

	public int getSid() {
		return Sid;
	}

	public void setSid(int sid) {
		Sid = sid;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public int getPhysics() {
		return physics;
	}

	public void setPhysics(int physics) {
		this.physics = physics;
	}

	public int getChemistry() {
		return chemistry;
	}

	public void setChemistry(int chemistry) {
		this.chemistry = chemistry;
	}

	public int getMaths() {
		return maths;
	}

	public void setMaths(int maths) {
		this.maths = maths;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

    // auto set date
//    @PrePersist
//    public void onCreate() {
//        this.createDate = new Date();
//        this.status = true;
//    }

    // getters setters
//    public Date getCreateDate() { return createDate; }
//    public void setCreateDate(Date createDate) {
//        this.createDate = createDate;
//    }
    
    
  
    
    
    
}
