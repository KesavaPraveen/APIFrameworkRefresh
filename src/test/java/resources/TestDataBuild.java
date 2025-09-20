package resources;

import pojo.RequestAddPlace;
import pojo.Location;

import java.util.ArrayList;
import java.util.List;

public class TestDataBuild {
    public RequestAddPlace addPlaceRequestPayLoad(String accuracy, String name, String phoneNumber,
                                                  String address, String language)
    {
        RequestAddPlace addPlace=new RequestAddPlace();
        addPlace.setAccuracy(Integer.parseInt(accuracy));
        addPlace.setName(name);
        addPlace.setPhoneNumber(phoneNumber);
        addPlace.setAddress(address);
        List<String> typesList=new ArrayList<>();
        typesList.add("Kohli");
        typesList.add("Dandanaka");
        addPlace.setTypes(typesList);
        addPlace.setWebsite("https://www.google.com");
        addPlace.setLanguage(language);
        Location location=new Location();
        location.setLat(-38.383494);
        location.setLng(33.427362);
        addPlace.setLocation(location);
        return addPlace;
    }

    public String deleteAddPlacePayload(String place_id)
    {
        return "{\r\n    \"place_id\":\""+place_id+"\"\r\n}";
    }

}
