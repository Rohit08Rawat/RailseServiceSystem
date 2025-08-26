package com.RailseBackend2.Railse.Repo;

import com.RailseBackend2.Railse.Entity.deliveryDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface deliveryDetailRepo extends JpaRepository<deliveryDetails,Long>
{

}
