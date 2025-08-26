package com.RailseBackend2.Railse.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class deliveryDetails
{   @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long orderId;
    private String orderDate;
    private String delivaryDate;
    private String delivaryStatus;
    private String wareHouseItemReachDate;
    private String wareHouseItemOutDate;

    public deliveryDetails() {
    }

    public deliveryDetails(String orderDate, String delivaryDate, String delivaryStatus, String wareHouseItemReachDate, String wareHouseItemOutDate) {
        this.orderDate = orderDate;
        this.delivaryDate = delivaryDate;
        this.delivaryStatus = delivaryStatus;
        this.wareHouseItemReachDate = wareHouseItemReachDate;
        this.wareHouseItemOutDate = wareHouseItemOutDate;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getDelivaryDate() {
        return delivaryDate;
    }

    public void setDelivaryDate(String delivaryDate) {
        this.delivaryDate = delivaryDate;
    }

    public String getDelivaryStatus() {
        return delivaryStatus;
    }

    public void setDelivaryStatus(String delivaryStatus) {
        this.delivaryStatus = delivaryStatus;
    }

    public String getWareHouseItemReachDate() {
        return wareHouseItemReachDate;
    }

    public void setWareHouseItemReachDate(String wareHouseItemReachDate) {
        this.wareHouseItemReachDate = wareHouseItemReachDate;
    }

    public String getWareHouseItemOutDate() {
        return wareHouseItemOutDate;
    }

    public void setWareHouseItemOutDate(String wareHouseItemOutDate) {
        this.wareHouseItemOutDate = wareHouseItemOutDate;
    }
}
