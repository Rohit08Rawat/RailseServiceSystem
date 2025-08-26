package com.RailseBackend2.Railse.Repo;

import com.RailseBackend2.Railse.Entity.deliveryLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface deliveryLocRepo extends JpaRepository<deliveryLocation,Long>
{

}
