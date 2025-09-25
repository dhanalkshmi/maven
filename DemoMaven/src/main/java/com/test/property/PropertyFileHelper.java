package com.test.property;

import java.io.IOException;

public class PropertyFileHelper {

	private PropertyFileHelper() {
		// TODO Auto-generated constructor stub
	}

	public static PropertyFileReader getPropertyFileReader() throws IOException {
		// TODO Auto-generated method stub
		PropertyFileReader pr = new PropertyFileReader();
		return pr;
	}
}
