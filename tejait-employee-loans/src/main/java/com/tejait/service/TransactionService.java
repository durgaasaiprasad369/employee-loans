package com.tejait.service;

import java.util.Date;
import java.util.List;

import com.tejait.model.TransactionHistory;

public interface TransactionService {

	List<TransactionHistory> saveTransactions(List<TransactionHistory> txnList);

	List<TransactionHistory> getAllTransactions(Integer appId);

	List<TransactionHistory> getAllTransactions(String property, List<String> filtersList,Integer appId);

	List<TransactionHistory> getTransactionsByTransactionStatus(Integer appid, List<String> statusOrInstrumentTypesList);

	List<TransactionHistory> getTransactionsByInstrument(Integer appid, List<String> statusOrInstrumentTypesList);

	List<TransactionHistory> getTransactionsForDuration(Integer appid,String duration);

	List<TransactionHistory> getTransactionsForCustomRange(Integer appid,Date startDate, Date endDate);

}
