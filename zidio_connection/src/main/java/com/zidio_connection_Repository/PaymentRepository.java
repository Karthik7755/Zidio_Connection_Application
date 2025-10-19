package com.zidio_connection_Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidio_connection_Entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long>
{
	List<Payment>findByUserId(String userId);
	

}
