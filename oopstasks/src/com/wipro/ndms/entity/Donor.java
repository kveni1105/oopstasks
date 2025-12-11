package com.wipro.ndms.entity;

public class Donor {
	private String donorId;
	private String name;
	private String email;
	private String phone;
	public  Donor(String donorId,String name, String email, String phone)
	{
		this.donorId=donorId;
		this.name=name;
		this.email=email;
		this.phone=phone;
	}
	public String getdonorId()
	{
		return donorId;
	}
	public String getname()
	{
		return name;
	}
	public String getemail()
	{
		return email;
	}
	public String getphone()
	{
		return phone;
	}
	public void setdonorId(String donorId)
	{
		this.donorId=donorId;
	}
	public void setname(String name)
	{
		this.name=name;
	}
	public void setdemail(String email)
	{
		this.email=email;
	}
	public void setphone(String phone)
	{
		this.phone=phone;
	}
}
