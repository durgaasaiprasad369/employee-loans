package com.tejait.serviceImpl;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejait.model.TransactionHistory;
import com.tejait.repository.TransactionRepository;
import com.tejait.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService{

	@Autowired
	TransactionRepository txnRepository;
	
	@Override
	public List<TransactionHistory> saveTransactions(List<TransactionHistory> txnList) {
		return txnRepository.saveAll(txnList);
	}

	@Override
	public List<TransactionHistory> getAllTransactions(Integer appId) {	
		return txnRepository.findByAppid(appId);
	}

	@Override
	public List<TransactionHistory> getAllTransactions(String property, List<String> filtersList,Integer appId) {
		List<TransactionHistory> txnHistory=null;
		if(property.equals("status")) {
			txnHistory=txnRepository.findByAppidAndTransactionStatusIn(appId,filtersList);
		}else if(property.equals("instrument")) {
			
		}else if(property.equals("QR code")) {
			
		}
		return txnHistory;
	}
	
	@Override
	public List<TransactionHistory> getTransactionsByTransactionStatus(Integer appid,List<String> statusList) {
	    return txnRepository.findByAppidAndTransactionStatusIn(appid,statusList);
	}

	@Override
	public List<TransactionHistory> getTransactionsByInstrument(Integer appid,List<String> instrumentList) {
	    return txnRepository.findByAppidAndInstrumentIn(appid,instrumentList);
	}

	@Override
    public List<TransactionHistory> getTransactionsForDuration(Integer appid,String duration) {
        Date endDate = new Date();
        Date startDate = calculateStartDate(duration, endDate);
        return txnRepository.findByAppidAndTransactionDateBetween(appid,startDate, endDate);
    }

	@Override
    public List<TransactionHistory> getTransactionsForCustomRange(Integer appid,Date startDate, Date endDate) {
        return txnRepository.findByAppidAndTransactionDateBetween(appid,startDate, endDate);
    }

    private Date calculateStartDate(String duration, Date endDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(endDate);
        switch (duration.toLowerCase()) {
            case "last month":
                cal.add(Calendar.MONTH, -1);
                break;
            case "last 3 months":
                cal.add(Calendar.MONTH, -3);
                break;
            case "last 6 months":
                cal.add(Calendar.MONTH, -6);
                break;
            case "last year":
                cal.add(Calendar.YEAR, -1);
                break;
            default:
                throw new IllegalArgumentException("Invalid duration: " + duration);
        }
        return cal.getTime();
    }
}
