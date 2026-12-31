package ao.co.isptec.aplm.geskitinfo.models;

import java.util.List;

public class Location {

    private String name;
    private Double latitude;
    private Double longitude;
    private Double radius;
    private List<String> wifiIds;

    public Location() {
    }

    public Location(
            String name,
            Double latitude,
            Double longitude,
            Double radius,
            List<String> wifiIds
    ) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.radius = radius;
        this.wifiIds = wifiIds;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getRadius() {
        return radius;
    }

    public void setRadius(Double radius) {
        this.radius = radius;
    }

    public List<String> getWifiIds() {
        return wifiIds;
    }

    public void setWifiIds(List<String> wifiIds) {
        this.wifiIds = wifiIds;
    }
}