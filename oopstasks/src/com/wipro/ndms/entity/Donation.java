package com.wipro.ndms.entity;
public class Donation {
   private String donationId;
   private String donorId;
   private double amount;
   private String date;
   private String purpose;
   public Donation (String donationId,String donorId,double amount,String date,String purpose)
      {
	   this.donationId=donationId;
	   this.donorId=donorId;
	   this.amount=amount;
	   this.date=date;
	   this.purpose=purpose;
    }
   public String getdonationId()
    {
	   return donationId;
    }
   public String getdonorId()
   {
	   return donorId;
   }
   public double getamount()
   {
	   return amount;
   }
   public String getdate()
   {
	   return date;
   }
   public String getpurpose()
   {
	   return purpose;
   }
   public void setdonationId(String donationId)
   {
	   this.donationId=donationId;
   }
   public void setdonarId(String donarId)
   {
	   this.donorId=donarId;
   }
   public void setamount(double amount)
   {
	   this.amount=amount;
   }
   public void setdate(String date)
   {
	   this.date=date;
   }
   public void setpurpose(String purpose)
   {
	   this.purpose=purpose;
   }
}
