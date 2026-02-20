package com.connorcampagna.ExpenseAPI.repository;

import com.connorcampagna.ExpenseAPI.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long> {


}
