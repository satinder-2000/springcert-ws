package com.baeldung.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.xml.MarshallingHttpMessageConverter;
import org.springframework.oxm.xstream.XStreamMarshaller;

//@Configuration
public class ConverterExtensionsConfig {
	
	@Bean
	public HttpMessageConverter<Object> createXmlHttpMessageConveter(){
		
		final MarshallingHttpMessageConverter xmlConverter = new MarshallingHttpMessageConverter();
		
		final XStreamMarshaller xStreamMarshaller= new XStreamMarshaller();
		xmlConverter.setMarshaller(xStreamMarshaller);
		xmlConverter.setUnmarshaller(xStreamMarshaller);
		return xmlConverter;
	}

}
