package com.wipro.ndms.service;
import java.util.ArrayList;
import com.wipro.ndms.entity.Donor;
import com.wipro.ndms.util.DonorNotFoundException;
import com.wipro.ndms.util.DuplicateDonorException;
import com.wipro.ndms.util.InvalidDonationException;
import com.wipro.ndms.entity.Donation;
public class DonationService {
	public ArrayList<Donor>donors;
	public ArrayList<Donation>donations;
	public DonationService(ArrayList<Donor>donors, ArrayList<Donation> donations) 
	{
		this.donors=donors;
		this.donations=donations;
	}
	public void addDonor(Donor donor) throws DuplicateDonorException 
	{
		for(Donor d:donors)
		{
			if(d.getdonorId().equals(donor.getdonorId()))
			{
				throw new DuplicateDonorException("Donor ID is already Exists:" + donor.getdonorId());
			}
		}
		donors.add(donor);	
	}
	public Donor findDonor(String donorId) throws DonorNotFoundException 
	{
		for(Donor d:donors)
		{
			if(d.getdonorId().equals(donorId))
				return d;
		}
		throw new DonorNotFoundException("Donor not find with donor id is :"+donorId);
	}
	public void updateDonorDetails(String donorId, String newEmail, String newPhone) throws DonorNotFoundException
	{
		for(Donor d:donors)
		{
			if(d.getdonorId().equals(donorId))
			{
				d.setdemail(newEmail);
				d.setphone(newPhone);
				return;
			}
		}
		throw new DonorNotFoundException("Donor not found with Id"+donorId);
	}
	public void recordDonation(Donation donation) 
	        throws DonorNotFoundException, InvalidDonationException {
	    for (Donor d : donors) {
	        if (d.getdonorId().equals(donation.getdonorId())) {
	            if (donation.getamount() <= 0) {
	                throw new InvalidDonationException("Amount must be positive");
	            }
	            if (donation.getpurpose() == null || donation.getpurpose().isBlank()) {
	                throw new InvalidDonationException("Purpose cannot be empty");
	            }
	            donations.add(donation);
	            return;  
	        }
	    }
	    throw new DonorNotFoundException("Donor not found with id is: " + donation.getdonorId());
	}
	public ArrayList<Donation> getDonationHistory (String donorId) throws DonorNotFoundException {
	    Donor donor = findDonor(donorId);
	    ArrayList<Donation> history = new ArrayList<>();
	    for (Donation d : donations) 
	    {
	        if (d.getdonorId().equals(donorId)) 
	        {
	            history.add(d);
	        }
	    }
	    return history;
	}
	public double calculateTotalDonations (String donorId) throws DonorNotFoundException 
	{
		double totalAmount=0;
		for(Donation d:donations)
		{
			if(d.getdonorId().equals(donorId))
			{
				totalAmount+=d.getamount();
			}
		}
		if(totalAmount==0)
		{
		throw new DonorNotFoundException("The donor is not found with ID is:"+donorId);
		}
		return totalAmount;
	}
	public String generateDonorSummary(String donorId) {
	    try {
	        Donor donor = findDonor(donorId);
	        ArrayList<Donation> history = getDonationHistory(donorId);
	        double total = calculateTotalDonations(donorId);
	        int count = history.size();
	        String lastPurpose = "No donations yet";
	        if (count > 0) {
	            Donation last = history.get(history.size() - 1);
	            lastPurpose = last.getpurpose();
	        }
	        return "Donor Summary:\n" +
	               "Name: " + donor.getname() + "\n" +
	               "Email: " + donor.getemail() + "\n" +
	               "Total Donations: " + total + "\n" +
	               "Donation Count: " + count + "\n" +
	               "Last Donation Purpose: " + lastPurpose;

	    } catch (Exception e) {
	        return "Donor summary cannot be generated: " + e.getMessage();
	    }
	}
    }
