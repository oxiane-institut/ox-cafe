package com.oxiane.oxcafe.dto.coder.responses;

import com.oxiane.oxcafe.dto.coder.elements.UserDTO;

import java.util.List;

public class GetUsersResponseDTO {

    private int count;
    private List<UserDTO> users;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public List<UserDTO> getUsers() {
        return users;
    }

    public void setUsers(List<UserDTO> users) {
        this.users = users;
    }
}