package org.balitmorecityschools.baltimoreclean_upapp;

public class Waypoint {
    private String type;
    private String addressLocation;
    private int numVerifications;

    public Waypoint(){
        type = "Pothole";
        addressLocation = "100 Kane St.";
        numVerifications = 15;

    }
    public Waypoint(String type, String addressLocation, int numVerifications){
        this.type = type;
        this.addressLocation = addressLocation;
        this.numVerifications = numVerifications;
    }
    public String getType() {return type;}
    public void setType(String type) {this.type = type;}
    public String getAddressLocation() {return addressLocation;}
    public void setAddressLocation(String addressLocation) {this.addressLocation = addressLocation;}
    public int getNumVerifications() {return numVerifications;}
    public void setNumVerifications(int numVerifications) {this.numVerifications = numVerifications;}

    public String toString(){
        return numVerifications + " people verified the existance of a " + type + " at " + addressLocation + ".";
    }
}
