package com.RailseBackend2.Railse.Service;

import com.RailseBackend2.Railse.Entity.customerDetail;
import com.RailseBackend2.Railse.Entity.deliveryDetails;
import com.RailseBackend2.Railse.Entity.deliveryLocation;
import com.RailseBackend2.Railse.Repo.custRepo;

import java.util.List;
import java.util.Optional;

public interface railseService
{

    public customerDetail saveAllCustomerDetail(customerDetail cd);
    public Optional<customerDetail> getCustomerById(Long id);
    public List<customerDetail> getAllCustomerDetails();

    public Optional<customerDetail> customerDetailsForPackers(Long id);

    public deliveryLocation addDeliveryLocation(deliveryLocation dl);
    public Optional<deliveryLocation> addDeliveryLocation(Long id);

    public deliveryDetails addDeliveryDeatilForUser(deliveryDetails dd);

    public Optional<deliveryDetails> userGetDeliveryDeatilByid(Long id);

}
