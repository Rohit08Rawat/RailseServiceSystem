package com.RailseBackend2.Railse.Service;

import com.RailseBackend2.Railse.Entity.customerDetail;
import com.RailseBackend2.Railse.Entity.deliveryDetails;
import com.RailseBackend2.Railse.Entity.deliveryLocation;
import com.RailseBackend2.Railse.Repo.custRepo;
import com.RailseBackend2.Railse.Repo.deliveryDetailRepo;
import com.RailseBackend2.Railse.Repo.deliveryLocRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class railseServiceImpl implements railseService
{
    @Autowired
    private custRepo cr;
    @Autowired
    private deliveryLocRepo dlr;

    @Autowired
    private deliveryDetailRepo dd;
    public customerDetail saveAllCustomerDetail(customerDetail cd)
    {
        customerDetail cust=cr.save(cd);
        return cust;
    }

    @Override
    public Optional<customerDetail> getCustomerById(Long id) {
        Optional<customerDetail>byId=cr.findById(id);
        return byId;
    }

    @Override
    public List<customerDetail> getAllCustomerDetails() {

        List<customerDetail> cd=cr.findAll();

        return cd;
    }

    @Override
    public Optional<customerDetail> customerDetailsForPackers(Long id) {

        Optional<customerDetail> packer=cr.findById(id);

        return packer;
    }

    @Override
    public deliveryLocation addDeliveryLocation(deliveryLocation dl) {

          deliveryLocation ddl=dlr.save(dl);

          return ddl;
    }

    @Override
    public Optional<deliveryLocation> addDeliveryLocation(Long id)
    {
       Optional<deliveryLocation> ddl=dlr.findById(id);

       return ddl;

    }

    @Override
    public deliveryDetails addDeliveryDeatilForUser(deliveryDetails ddl) {

        deliveryDetails dds=dd.save(ddl);

        return dds;

    }

    @Override
    public Optional<deliveryDetails> userGetDeliveryDeatilByid(Long id) {
        Optional<deliveryDetails> dds=dd.findById(id);

        return dds;
    }


}
