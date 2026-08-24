package com.matheus.to_do_list.user;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    /*
    String(texto)
    Integer(int) numeros inteiros
    Double(double)numeros decimais 0.000
    char (A, B , C)
    Date (data)
    void (sem nenhum retorno)
     */

    @PostMapping("/")
    public void create(@RequestBody UserModel userModel){
        System.out.println(userModel.getName());
    }







}
