package com.mongodbproject.mongodb;

importava.util.List;

@RestController
public class EmployeeController 
{
        // only web and mongodb as dependency required
	    // id must be passed all unique and collection name must be created manually.
	    // if duplicates id is send it will overrides the old value check it out
	@Autowired
	