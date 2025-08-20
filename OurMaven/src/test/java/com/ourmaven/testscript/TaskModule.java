package com.ourmaven.testscript;

import org.testng.Reporter;
import org.testng.annotations.Test;
import com.ourmaven.generic.BaseClass;

public class TaskModule extends BaseClass {
	@Test
	public void createTask() {
		Reporter.log("createTask", true);	}

	@Test
	public void modifyTask() {
		Reporter.log("modifyTask", true);	}

	@Test
	public void deleteTask() {
		Reporter.log("deleteTask", true);	}
}
