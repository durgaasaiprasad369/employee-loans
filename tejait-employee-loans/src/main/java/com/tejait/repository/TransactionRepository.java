package com.tejait.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.tejait.model.TransactionHistory;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionHistory, Integer>{
	
public	List<TransactionHistory> findByAppid(Integer appId);

public List<TransactionHistory> findByAppidAndTransactionStatusIn(Integer appId,List<String> filtersList);

//public List<TransactionHistory> findByAppidAndStatusIn(Integer appid, List<String> statusList);

public List<TransactionHistory> findByAppidAndInstrumentIn(Integer appid, List<String> instrumentList);

//------------ transaction filters based on selection-----------------
//List<TransactionHistory> findByTransactionDateBetween(Date startDate, Date endDate);
List<TransactionHistory> findByAppidAndTransactionDateBetween(int appId, Date startDate, Date endDate);

@Query("SELECT t FROM TransactionHistory t WHERE t.transactionDate >= :startDate")
List<TransactionHistory> findTransactionsSince(Date startDate);

}
