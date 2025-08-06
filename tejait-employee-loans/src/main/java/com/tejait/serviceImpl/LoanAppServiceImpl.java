package com.tejait.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejait.model.ApplicationOverview;
import com.tejait.model.BusinessProduct;
import com.tejait.model.CompanyAddress;
import com.tejait.model.CompanyDetails;
import com.tejait.model.LoanApplication;
import com.tejait.model.LoanKyc;
import com.tejait.repository.BusinessProductRepository;
import com.tejait.repository.CompanyAddressRepository;
import com.tejait.repository.CompanyDetailsRepository;
import com.tejait.repository.KycRepository;
import com.tejait.repository.LoanAppRepository;
import com.tejait.service.LoanAppService;

@Service
public class LoanAppServiceImpl implements LoanAppService{

	@Autowired
	LoanAppRepository loanRepository;
	
	@Autowired
	BusinessProductRepository productRepository;
	
	@Autowired
	CompanyDetailsRepository companyRepository;
	
	@Autowired
	CompanyAddressRepository addressRepository;
	
	@Override
	public LoanApplication saveLoanApplication(LoanApplication loanApp) {
		loanApp.setCustomerName(loanApp.getFname().concat(" "+loanApp.getLname()));
		LoanApplication loanApplication=loanRepository.save(loanApp);
		return loanApplication;
	}
	@Override
	public List<LoanApplication> getAllLoanDetails() {
		return loanRepository.findAll();
	}
	@Override
	public LoanApplication getLoanDetails(int appId) {
		return loanRepository.findById(appId).get();
	}
	
	@Override
	public boolean isMobileExist(Long mobile) {
	return	loanRepository.existsByMobile(mobile);
	}
	
	@Override
	public boolean isMailExist(String mail) {
		return	loanRepository.existsByMailId(mail);
		}

	@Override
	public BusinessProduct saveBusinessProductDetails(BusinessProduct product) {
		BusinessProduct businessProduct=productRepository.findByAppid(product.getAppid());
		boolean result=false;
		if(businessProduct!=null) {
			result=productRepository.existsByAppid(product.getAppid());
		System.out.println("result is.."+result);
		}
		if(result) {
		//	companyAddress.setId(address.getId());
			businessProduct.setAppid(product.getAppid());
			businessProduct.setLoanAmount(product.getLoanAmount());
			businessProduct.setNatureOfBusiness(product.getNatureOfBusiness());
			businessProduct.setPurposeOfLoan(product.getPurposeOfLoan());
			businessProduct.setTenure(product.getTenure());
			return productRepository.save(businessProduct);
		}else {
		return productRepository.save(businessProduct);
		}
	//	return productRepository.save(product);
	}

	@Override
	public BusinessProduct getProductDetails(int appid) {
		return productRepository.findByAppid(appid);
	}

	@Override
	public CompanyDetails saveCompanyDeatils(CompanyDetails company) {
		return companyRepository.save(company);
	}

	@Override
	public CompanyDetails getCompanyDetails(int appId) {	
		return companyRepository.findByAppId(appId);
	}

	@Override
	public CompanyAddress saveCompanyAddress(CompanyAddress address) {
		CompanyAddress companyAddress=addressRepository.findByAppId(address.getAppId());
		boolean result=false;
		if(companyAddress!=null) {
			result=addressRepository.existsByAppId(address.getAppId());
		System.out.println("result is.."+result);
		}
		if(result) {
		//	companyAddress.setId(address.getId());
			companyAddress.setAppId(address.getAppId());
			companyAddress.setBuilding(address.getBuilding());
			companyAddress.setCity(address.getCity());
			companyAddress.setLandmark(address.getLandmark());
			companyAddress.setLine(address.getLine());
			companyAddress.setPincode(address.getPincode());
			companyAddress.setState(address.getState());
			companyAddress.setArea(address.getArea());
			companyAddress.setFlatnum(address.getFlatnum());
			return addressRepository.save(companyAddress);
		}else {
		return addressRepository.save(address);
		}
	}

	@Override
	public CompanyAddress getCompanyAddress(int appId) {
		return addressRepository.findByAppId(appId);
	}

	@Override
	public ApplicationOverview getOverViewDetails(int appId) {
		LoanApplication loanApplication=loanRepository.findById(appId).get();
		BusinessProduct productDeatils=productRepository.findByAppid(appId);
		CompanyDetails  companyDetails=companyRepository.findByAppId(appId);
		
		ApplicationOverview overView=new ApplicationOverview();
		overView.setAppId(appId);
		overView.setCity(loanApplication.getCity());
		overView.setMail(loanApplication.getMailId());
		overView.setMobile(loanApplication.getMobile());
		overView.setTenure(productDeatils.getTenure());
		overView.setLoanAmt(productDeatils.getLoanAmount());
		overView.setCompanyName(companyDetails.getCompanyName());
		overView.setCompanyPan(companyDetails.getCompanyPan());
		
		return overView;
	}
	@Autowired
	KycRepository kycRepository;
	
	@Override
	public LoanKyc saveKycDetails(LoanKyc kycDetails) {     
		return kycRepository.save(kycDetails);
	}
	@Override
	public LoanKyc getKycDetails(int appId) {		
		return kycRepository.findByAppid(appId);
	}

}
