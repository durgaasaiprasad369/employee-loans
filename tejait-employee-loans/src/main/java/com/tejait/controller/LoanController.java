package com.tejait.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.tejait.globalExceptionHandling.DetailsAlreadyExists;
import com.tejait.model.ApplicationOverview;
import com.tejait.model.BusinessProduct;
import com.tejait.model.CompanyAddress;
import com.tejait.model.CompanyDetails;
import com.tejait.model.EnterPriceServeyDetails;
import com.tejait.model.LoanApplication;
import com.tejait.model.LoanKyc;
import com.tejait.model.PersonDetails;
import com.tejait.model.SalesReport;
import com.tejait.model.TransactionHistory;
import com.tejait.service.LoanAppService;
import com.tejait.service.PersonService;
import com.tejait.service.SalesReportService;
import com.tejait.service.TransactionService;

@RestController
@RequestMapping("loans")
@CrossOrigin
public class LoanController {

	@Autowired
	LoanAppService service;
	
	@PostMapping("/applyLoan")
public ResponseEntity<LoanApplication> applyLoan(@RequestBody LoanApplication loanApplication) throws Exception{
		boolean mobileExist=service.isMobileExist(loanApplication.getMobile());
		boolean mailExist=service.isMailExist(loanApplication.getMailId());
		if(mobileExist) {
		throw new DetailsAlreadyExists("Mobile is Already Exist");	
		}
		if(mailExist) {
			throw new DetailsAlreadyExists("Mail is Already Exist");	
		}
		LoanApplication loanAppDtls=service.saveLoanApplication(loanApplication);
return new ResponseEntity<>(loanAppDtls, HttpStatus.CREATED);
}
	
	@GetMapping("/getLoanDetails/{appId}")
	public ResponseEntity<LoanApplication> getLoanDetails(@PathVariable int appId){
		LoanApplication loanDtls=service.getLoanDetails(appId);
		return new ResponseEntity<LoanApplication>(loanDtls, HttpStatus.OK);
	}
	
	@GetMapping("/loanTaskboard")
	public ResponseEntity<List<LoanApplication>> getAllLoanDetails(){
		List<LoanApplication> list=service.getAllLoanDetails();	
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	@PostMapping("/saveProductDetails/{appId}")
	public ResponseEntity<BusinessProduct> saveBusinessProductDetails(@PathVariable int appId, @RequestBody BusinessProduct product){
		product.setAppid(appId);
		BusinessProduct	productDetails=service.saveBusinessProductDetails(product);
		return new ResponseEntity<>(productDetails, HttpStatus.OK);
	}
	
	@GetMapping("/getProductDetails/{appId}")
	public ResponseEntity<BusinessProduct> getBusinessProductDetails(@PathVariable int appId){
		BusinessProduct product=service.getProductDetails(appId);
		return new ResponseEntity<>(product, HttpStatus.OK);
	}
	
	@PostMapping("/saveCompanyDetails/{appId}")
	public ResponseEntity<CompanyDetails> saveCompanyDetails(@PathVariable int appId, @RequestBody CompanyDetails company){
		company.setAppId(appId);
		CompanyDetails companyDeatils=service.saveCompanyDeatils(company);
		return new ResponseEntity<CompanyDetails>(companyDeatils, HttpStatus.OK);
	}
	
	@GetMapping("/getCompanyDetails/{appId}")
	public ResponseEntity<CompanyDetails> getCompanyDetails(@PathVariable int appId){
		CompanyDetails product=service.getCompanyDetails(appId);
		return new ResponseEntity<>(product, HttpStatus.OK);
	}
	
	@PostMapping("/saveCompanyAddress/{appId}")
	public ResponseEntity<CompanyAddress> saveCompanyAddress(@PathVariable int appId, @RequestBody CompanyAddress address){
		address.setAppId(appId);
		CompanyAddress companyAddress=service.saveCompanyAddress(address);
		return new ResponseEntity<CompanyAddress>(companyAddress, HttpStatus.OK);
	}
	
	@GetMapping("/getCompanyAddress/{appId}")
	public ResponseEntity<CompanyAddress> getCompanyAddress(@PathVariable int appId){
		CompanyAddress address=service.getCompanyAddress(appId);
		return new ResponseEntity<>(address, HttpStatus.OK);
	}
	
	@GetMapping("/getOverviewDeatils/{appId}")
	public ResponseEntity<ApplicationOverview> getOverivewDetails(@PathVariable int appId){
		ApplicationOverview overView=service.getOverViewDetails(appId);
	return	new ResponseEntity<>(overView, HttpStatus.OK);
	}
	
	@PostMapping(value="/saveLoanKyc",consumes = { MediaType.APPLICATION_JSON_VALUE,MediaType.MULTIPART_FORM_DATA_VALUE }, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<LoanKyc> saveKysDetails(@RequestPart("kycDeatils") LoanKyc kycDeatils,@RequestPart("file") MultipartFile file){
		String fileName = file.getOriginalFilename();
	    try {
	      file.transferTo( new File("C:\\Users\\chint\\Pictures\\filesData\\" + kycDeatils.getAppid()+" "+fileName));
	    } catch (Exception e) {
	      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	    } 
		LoanKyc kyc=service.saveKycDetails(kycDeatils);
		return new ResponseEntity<>(kyc, HttpStatus.OK);	
	}
	
	@GetMapping("getKycDetails/{appId}")
	public ResponseEntity<LoanKyc> getKycDetails(@PathVariable Integer  appId){
		LoanKyc kycData=service.getKycDetails(appId);
		return new ResponseEntity<>(kycData, HttpStatus.OK);
	}
	
	@Autowired
	PersonService personservice;
	
	@PostMapping("readJson")
	public ResponseEntity<List<PersonDetails>> readPersonData(@RequestParam("file") MultipartFile file){
		List<PersonDetails> personsList=null;
		ObjectMapper mapper = new ObjectMapper();
		TypeReference<List<PersonDetails>> typeReference = new TypeReference<List<PersonDetails>>(){};	
	//	InputStream inputStream = TypeReference.class.getResourceAsStream("/personaldetails.json");
		try {
			 personsList = mapper.readValue(file.getBytes(),typeReference);
			personsList.stream().forEach(System.out::println);
			//savedList=personservice.savePersonDetails(personsList);
			//System.out.println("Person Details Saved!");
		} catch (IOException e){
			System.out.println("Unable to save person Deatils: " + e.getMessage());
		}
		return new ResponseEntity<>(personsList, HttpStatus.OK);
		
	}
	
	@PostMapping("saveJsonfileData/{appId}")
	public ResponseEntity<List<PersonDetails>> saveJsonfileData(@PathVariable int appId,@RequestBody List<PersonDetails> personsList){
		System.out.println("entered into saveJson data method."); 
		for (PersonDetails person : personsList) {
	            person.setAppid(appId);
	        }
		List<PersonDetails>	savedList=personservice.savePersonDetails(personsList);
			System.out.println("Person Details Saved!");
		
		return new ResponseEntity<>(savedList, HttpStatus.OK);
		
	}
	@GetMapping("getPersonDetails/{appId}")
	public ResponseEntity<List<PersonDetails>> getPersonDetails(@PathVariable int appId){
		System.out.println("entered into getPersonDetails data method."); 
		List<PersonDetails>	personsList=personservice.getPersonsDeatils(appId);
			System.out.println("Person Details fetched!");	
			personsList.stream().forEach(System.out::println);
		return new ResponseEntity<>(personsList, HttpStatus.OK);		
	}
	
	//---------------------------------------------------------------------------------
	@Autowired
	SalesReportService salesReportService;
	@PostMapping("readExcel")
	public ResponseEntity<List<SalesReport>> readExcelFile(@RequestParam("file") MultipartFile file) throws IOException{
		System.out.println(file.getOriginalFilename());
		
		List<SalesReport> salesReportList = new ArrayList<>();
	        XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
	        XSSFSheet worksheet = workbook.getSheetAt(0);
	        for(int i=6;i<18 ;i++) {
	        	SalesReport salesReport = new SalesReport();

	            XSSFRow row = worksheet.getRow(i);

	          salesReport.setDate(row.getCell(0).getDateCellValue());
	          salesReport.setOrderno((int)row.getCell(1).getNumericCellValue());
	          salesReport.setInvoiceno(row.getCell(2).getStringCellValue());
	          salesReport.setPartyName(row.getCell(3).getStringCellValue());
	          String phone=new java.text.DecimalFormat("0").format( row.getCell(5).getNumericCellValue());
	          salesReport.setPartyPhoneNum(Long.valueOf(phone));
	          salesReport.setTotalAmount((int)row.getCell(7).getNumericCellValue());
	          salesReport.setRecievedOrPaidAmount((int)row.getCell(9).getNumericCellValue());
	          salesReport.setBalanceAmount((int)row.getCell(11).getNumericCellValue());
	          salesReportList.add(salesReport);   
	        }
		return new ResponseEntity<>(salesReportList,HttpStatus.OK);
	}
	
	
	@PostMapping("saveSalesReport/{appId}")
	public ResponseEntity<List<SalesReport>> saveSalesReport(@PathVariable Integer appId,@RequestBody List<SalesReport> salesList) throws IOException{
		
		for (SalesReport person : salesList) {
            person.setAppid(appId);
        }
		
		List<SalesReport> salesReportList=salesReportService.saveReportList(salesList);
		return new ResponseEntity<>(salesReportList,HttpStatus.OK);
	}
	
	@GetMapping("getSalesReportDetails/{appId}")
	public ResponseEntity<List<SalesReport>>  getSalesReports(@PathVariable Integer appId){
		System.out.println("appId: "+appId);
		List<SalesReport> salesList=salesReportService.findAllSalesReport(appId);
		return new ResponseEntity<>(salesList, HttpStatus.OK);
	}
	
	
	@PostMapping("readCsv")
	public ResponseEntity<List<EnterPriceServeyDetails>> readCsvFile(@RequestParam("file") MultipartFile file) throws IOException{
		Reader fileRead = new InputStreamReader(file.getInputStream());
	        CSVReader reader = new CSVReaderBuilder(fileRead).build();
	//	CSVReader reader = new CSVReaderBuilder((Reader) file).build();
	     List<String[]> myEntries = reader.readAll();
	     
	   List<EnterPriceServeyDetails> epsdList=new ArrayList<>();  
	     for (int i = 1; i < myEntries.size(); i++) {
	    	 EnterPriceServeyDetails esd=new EnterPriceServeyDetails();
	    	    String[] arr = myEntries.get(i);
	    	    esd.setYear(Integer.valueOf(arr[0]));
	    	    esd.setIndustryaggregation(arr[1]);
	    	    esd.setIndustrycode(Integer.valueOf(arr[2]));
	    	    esd.setIndustryname(arr[3]);
	    	    esd.setUnits(arr[4]);
	    	    esd.setVariablecode(arr[5]);
	    	    esd.setVariablename(arr[6]);
	    	    esd.setVariablecategory(arr[7]);
	    	    esd.setValue(arr[8]);
	    	    esd.setIndustrycodedivision((arr[9]));	
	    	    epsdList.add(esd);
	    	}
	    
		return new ResponseEntity<>(epsdList,HttpStatus.OK);
		
	}
	
	@Autowired
	private TransactionService txnService;
	@PostMapping("readTransactionsCsv")
	public ResponseEntity<List<TransactionHistory>> readTransactionsCsvFile(@RequestParam("file") MultipartFile file) throws IOException, ParseException{
	//	CSVReader reader = new CSVReaderBuilder(new FileReader("C:\\Users\\chint\\Downloads\\Paytm_Wallet_Txn_History_Csv_Oct2023_9908746071.csv")).build();
		Reader fileRead = new InputStreamReader(file.getInputStream());
        CSVReader reader = new CSVReaderBuilder(fileRead).build();
		List<String[]> myEntries = reader.readAll();
	     
	   List<TransactionHistory> txnList=new ArrayList<>();  
	     for (int i = 1; i < myEntries.size(); i++) {
	    	 TransactionHistory histroy=new TransactionHistory();
	    	    String[] arr = myEntries.get(i);
	    	  //  histroy.setAppId(appId);
				/*
				 * String dateStr = arr[0]; SimpleDateFormat dateFormat = new
				 * SimpleDateFormat("dd/MM/yyyy HH:mm:ss",Locale.ENGLISH); Date txnDate =
				 * dateFormat.parse(dateStr);
				 */
	    	    String dateStr = arr[0];
	    	    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.ENGLISH);
	    	    Date txnDate = dateFormat.parse(dateStr);

	           // DateUtil.convert(txnDate);
	    	    histroy.setTransactionDate(txnDate);
	    	    histroy.setActivity(arr[1]);
	    	    histroy.setInstrument(arr[2]);
	    	    histroy.setTxnId(Long.valueOf(arr[3]));
	    	    histroy.setComment(arr[4] !=""? arr[4]:"NA");
	    	    histroy.setDebtAmt(Double.valueOf((arr[5] != "") ? Double.valueOf(arr[5]) : 0)); 	
	    	    histroy.setCreditAmt(Double.valueOf((arr[6] != "") ? Double.valueOf(arr[6]) : 0));
	    	    histroy.setTransactionBreakup(arr[7] !="" ? arr[7]:"NA");
	    	    histroy.setTransactionStatus(arr[8]);
	    	    txnList.add(histroy);
	    	}
	   //  List<TransactionHistory> saveTxnList=txnService.saveTransactions(txnList);
		return new ResponseEntity<>(txnList,HttpStatus.OK);
		
	}
	
	@PostMapping("saveTxnsData/{appId}")
	public ResponseEntity<List<TransactionHistory>> saveTxnsData(@PathVariable Integer appId,@RequestBody List<TransactionHistory> txnsHistory){
		for (TransactionHistory history : txnsHistory) {
			history.setAppid(appId);
        }
		List<TransactionHistory> txnList=txnService.saveTransactions(txnsHistory);
		return new ResponseEntity<List<TransactionHistory>>(txnList, HttpStatus.OK);
	}
	
	@GetMapping("getTxnsData/{appId}")
	public ResponseEntity<List<TransactionHistory>> readTransactions(@PathVariable Integer appId){
		List<TransactionHistory> txnList=txnService.getAllTransactions(appId);
		return new ResponseEntity<List<TransactionHistory>>(txnList, HttpStatus.OK);
	}
	
	
	
	@GetMapping("readcatgTxns/{appId}")
	public ResponseEntity<List<TransactionHistory>> readTransactions(@PathVariable Integer appId,@RequestParam String property,@RequestParam String orderType){
		String[] orders=orderType.split(",");
		List<String> filtersList=Arrays.asList(orders);
		List<TransactionHistory> txnList=txnService.getAllTransactions(property,filtersList,appId);
		return new ResponseEntity<>(txnList, HttpStatus.OK);
	}
	
//	http://localhost:8080/sales/filtertransactions/1?statusOrInstrument=status&statusOrInstrumentTypesList=SUCCESS&statusOrInstrumentTypesList=FAILED&statusOrInstrumentTypesList=CANCELLED&statusOrInstrumentTypesList=PENDING
	@GetMapping("filtertransactions/{appid}")
	public List<TransactionHistory> getFilteredTransactions(@PathVariable Integer appid,
	       @RequestParam String statusOrInstrument,
	        @RequestParam List<String> statusOrInstrumentTypesList) {

	//	statusOrInstrumentTypesList.stream().forEach(System.out::println);
	    if ("status".equalsIgnoreCase(statusOrInstrument)) {
	        return txnService.getTransactionsByTransactionStatus(appid,statusOrInstrumentTypesList);
	    } else if ("instrument".equalsIgnoreCase(statusOrInstrument)) {
	        return txnService.getTransactionsByInstrument(appid,statusOrInstrumentTypesList);
	    } else {
	        throw new IllegalArgumentException("Invalid statusOrInstrument value");
	    }
	}

	  @GetMapping("/fetchtransactions/{appId}")
	    public List<TransactionHistory> getTransactions(@PathVariable Integer appId,
	            @RequestParam(required = false) String duration,
	            @RequestParam(required = false) @DateTimeFormat(pattern = "dd-MM-yyyy") Date startDate,
	            @RequestParam(required = false) @DateTimeFormat(pattern = "dd-MM-yyyy") Date endDate) {
	
	        if (duration==null || duration.isEmpty() && startDate != null && endDate != null) {
	            return txnService.getTransactionsForCustomRange(appId,startDate, endDate);
	        } else {
	            return txnService.getTransactionsForDuration(appId,duration);
	        }
	    }
	  
	//	@Autowired
	//	PersonService service;
		
		@PostMapping("readJsonAssuranceDtls")
		public ResponseEntity<List<PersonDetails>> readAssurancePersonData(@RequestParam("file") MultipartFile file){
			List<PersonDetails> savedList=null;
			ObjectMapper mapper = new ObjectMapper();
			TypeReference<List<PersonDetails>> typeReference = new TypeReference<List<PersonDetails>>(){};	
		//	InputStream inputStream = TypeReference.class.getResourceAsStream("/personaldetails.json");
			List<PersonDetails> personsList=null;
			try {
				 personsList = mapper.readValue(file.getBytes(),typeReference);
				personsList.stream().forEach(System.out::println);
				//savedList=service.savePersonDetails(personsList);
				System.out.println("Person Details Saved!");
			} catch (IOException e){
				System.out.println("Unable to save person Deatils: " + e.getMessage());
			}
			return new ResponseEntity<>(personsList, HttpStatus.OK);
			
		}
}
