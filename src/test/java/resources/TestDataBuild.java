package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.AddPlace;
import pojo.Location1;

public class TestDataBuild {

	public AddPlace addPlacePayload(String name, String language, String address) {

		AddPlace a = new AddPlace();
		a.setAccuracy(50);
		a.setAddress(address);
		a.setLanguage(language);
		a.setPhone_number("(+91) 983 893 3937");
		a.setWebsite("http://google.com");
		a.setName(name);

		List<String> myList = new ArrayList<String>();
		myList.add("shoe park");
		myList.add("shop");
		a.setTypes(myList);

		Location1 l = new Location1();
		l.setLat(-38.383494);
		l.setLng(33.427362);

		a.setLocation(l);

		return a;
	}
	
	public String deletePlacePayload(String placeID)
	{
		return "{\r\n    \"place_id\": \""+placeID+"\"\r\n}";
	}

}
