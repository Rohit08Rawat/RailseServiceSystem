package com.RailseBackend2.Railse.Repo;

import com.RailseBackend2.Railse.Entity.customerDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface custRepo extends JpaRepository<customerDetail,Long>
{

}
