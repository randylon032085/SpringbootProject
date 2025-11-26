package com.dylan.sweeandbutter3.util;

import com.dylan.sweeandbutter3.dto.users.request.UserCreateRequest;
import com.dylan.sweeandbutter3.dto.users.response.UsersResponse;
import com.dylan.sweeandbutter3.model.User;

public class UserMapper {

   
    public static UsersResponse toDto(User user) {
        if (user == null)
            return null;
        return new UsersResponse(
                user.getId(),
                user.getFirstname(),
                user.getLastname(),
                user.getEmail(),
                user.getContactnumber(),
                LocationMapper.toDto(user.getLocation()),
                RoleMapper.toDto(user.getRole()),
                DepartmentMapper.toDto(user.getDepartment())

        );
    }

    public static User toEntity(UserCreateRequest userCreateRequest){
        if(userCreateRequest == null) return null;
        User user = new User();

        user.setFirstname(userCreateRequest.getFirstname());
        user.setLastname(userCreateRequest.getLastname());
        user.setEmail(userCreateRequest.getEmail());
        user.setContactnumber(userCreateRequest.getContactnumber());
        user.setPassword(userCreateRequest.getPassword());
        return user;
    }

}
// anong problema mo dylan??hahah

// ewan ko bakit sakin ayaw haha
// teka
// isa lang answer, dapat tugma ang dto at mapper, dba sabi ko pag mag dag dag
// mag rereklamo yan
// kaya ang sabi nya walang constructor kasi yung sa dto na constructor ay naka
// declare na ang int,string,string,string,int
// kung di mo ma kompleto yan mag rereklamo yan kasi para kalang gumawa ng
// normal constructor
// same lang sya nung unang binigay ko sainyo eh]
// baka yung arrangement check ko sa mesaseneger