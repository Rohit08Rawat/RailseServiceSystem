package com.RailseBackend2.Railse.Controller;

import com.RailseBackend2.Railse.Entity.customerDetail;
import com.RailseBackend2.Railse.Entity.deliveryDetails;
import com.RailseBackend2.Railse.Entity.deliveryLocation;
import com.RailseBackend2.Railse.Service.railseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/int")
public class customerController
{
   @Autowired
   private railseService rs;


   @PostMapping("/save")
    public customerDetail saveAllCustomer(@RequestBody customerDetail cd)
   {
       customerDetail cust=rs.saveAllCustomerDetail(cd);

       return cust;
   }

   @PostMapping("/add/location")
   public deliveryLocation addDeliveryLocation(@RequestBody deliveryLocation dl)
   {
       deliveryLocation ddl=rs.addDeliveryLocation(dl);
       return ddl;
   }

   @GetMapping("/get/locationDetailById/{id}")
   public Optional<deliveryLocation> getCustomerLocationById(@PathVariable Long id)
   {
       Optional<deliveryLocation> LbyId=rs.addDeliveryLocation(id);
       return LbyId;
   }

   @PostMapping("/save/orderDetailForUser")
   public deliveryDetails saveOrderDetail(@RequestBody deliveryDetails dd)
   {
       deliveryDetails  ddl=rs.addDeliveryDeatilForUser(dd);
       return ddl;
   }

   @GetMapping("/get/ownOrderDetail/{id}")
    public Optional<deliveryDetails> userGetDeliveryDeatilByid(@PathVariable Long id) {
        Optional<deliveryDetails> dds=rs.userGetDeliveryDeatilByid(id);

        return dds;
    }

    @GetMapping("/get/{id}")
    public Optional<customerDetail> getCustomerById(@PathVariable Long id)
   {
       Optional<customerDetail> byid=rs.getCustomerById(id);
       return byid;
   }

   @GetMapping("/get/All")
    public List<customerDetail> getAllCustomerDetails()
   {
       List<customerDetail> cd=rs.getAllCustomerDetails();
       return cd;
   }


   @GetMapping("get/packers/{id}")
   public Optional<customerDetail> customerDetailForPackers(@PathVariable Long id)
 {
    Optional<customerDetail> cdfp=rs.customerDetailsForPackers(id);
    return cdfp;
 }


}
