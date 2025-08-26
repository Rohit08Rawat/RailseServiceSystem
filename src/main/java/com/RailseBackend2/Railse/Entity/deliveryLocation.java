package com.RailseBackend2.Railse.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class deliveryLocation
{   @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long locationId;
    private String locationState;
    private String locationCity;
    private Long locationPincode;
    private String locationPhNo;

    public deliveryLocation() {
    }

    public deliveryLocation(Long locationId, String locationState, String locationCity, Long locationPincode, String locationPhNo) {
        this.locationId = locationId;
        this.locationState = locationState;
        this.locationCity = locationCity;
        this.locationPincode = locationPincode;
        this.locationPhNo = locationPhNo;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public String getLocationState() {
        return locationState;
    }

    public void setLocationState(String locationState) {
        this.locationState = locationState;
    }

    public String getLocationCity() {
        return locationCity;
    }

    public void setLocationCity(String locationCity) {
        this.locationCity = locationCity;
    }

    public Long getLocationPincode() {
        return locationPincode;
    }

    public void setLocationPincode(Long locationPincode) {
        this.locationPincode = locationPincode;
    }

    public String getLocationPhNo() {
        return locationPhNo;
    }

    public void setLocationPhNo(String locationPhNo) {
        this.locationPhNo = locationPhNo;
    }
}
