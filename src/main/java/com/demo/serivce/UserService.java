package com.demo.serivce;

import com.demo.model.User;
import com.demo.exceptions.JobApplicationException;

public interface UserService {

    boolean register(User user) throws JobApplicationException;

    User login(String email, String password) throws JobApplicationException;

}
