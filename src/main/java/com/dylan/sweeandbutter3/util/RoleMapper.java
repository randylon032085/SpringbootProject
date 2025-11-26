package com.dylan.sweeandbutter3.util;


import com.dylan.sweeandbutter3.dto.role.request.RoleCreateRequest;
import com.dylan.sweeandbutter3.dto.role.response.RoleResponse;
import com.dylan.sweeandbutter3.model.Role;

public class RoleMapper {

    public static RoleResponse toDto(Role role) {
        if (role == null)
            return null;
        return new RoleResponse(
                role.getName());
    }

    
    public static Role toEntity(RoleCreateRequest roleCreateRequest){
        if(roleCreateRequest == null) return null;
        Role role = new Role();

        role.setName(roleCreateRequest.getName());
        return role;
    }

}
