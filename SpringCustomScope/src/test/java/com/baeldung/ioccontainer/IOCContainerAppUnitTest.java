package com.baeldung.ioccontainer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import com.baeldung.ioccontainer.bean.Student;
import com.baeldung.ioccontainer.bean.CustomBeanFactoryPostProcessor;
import com.baeldung.ioccontainer.bean.CustomBeanPostProcessor;

public class IOCContainerAppUnitTest {
	
	
	@BeforeEach
	@AfterEach
	public void resetInstantiationFlag() {
		Student.setBeanInstantiated(false);
		CustomBeanPostProcessor.setBeanPostProcessorRegistered(false);
		CustomBeanFactoryPostProcessor.setBeanFactoryPostProcessorRegistered(false);
	}
	
	@Test
	public void whenBFInitialized_thenStudentNotInitialized() {
		
	}

}
