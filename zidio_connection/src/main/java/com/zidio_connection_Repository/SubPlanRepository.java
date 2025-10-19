
package com.zidio_connection_Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidio_connection_Entity.SubscriptionPlan;

@Repository
public interface SubPlanRepository extends JpaRepository<SubscriptionPlan , Long> {

}
