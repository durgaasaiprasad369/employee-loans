package com.tejait.service;

import java.util.List;

import com.tejait.model.ApplicationOverview;
import com.tejait.model.BusinessProduct;
import com.tejait.model.CompanyAddress;
import com.tejait.model.CompanyDetails;
import com.tejait.model.LoanApplication;
import com.tejait.model.LoanKyc;

public interface LoanAppService {

	public LoanApplication saveLoanApplication(LoanApplication loanApp);

	boolean isMobileExist(Long mobile);

	boolean isMailExist(String mail);

	public BusinessProduct saveBusinessProductDetails(BusinessProduct product);

	public BusinessProduct getProductDetails(int appid);

	public CompanyDetails saveCompanyDeatils(CompanyDetails company);

	public CompanyDetails getCompanyDetails(int appId);

	public CompanyAddress saveCompanyAddress(CompanyAddress address);

	public CompanyAddress getCompanyAddress(int appId);

	public ApplicationOverview getOverViewDetails(int appId);

	public LoanApplication getLoanDetails(int appId);

	public List<LoanApplication> getAllLoanDetails();

	public LoanKyc saveKycDetails(LoanKyc kycDetails);

	public LoanKyc getKycDetails(int appId);
}
