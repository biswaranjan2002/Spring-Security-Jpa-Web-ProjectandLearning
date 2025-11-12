package com.cfs.SecurityP04;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class userService {

    @Autowired
    private userRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder encoder;

     public void saveUsers(List<UserRequest> users){
         for(UserRequest req: users){
             AppUser user = new AppUser();
             user.setUsername(req.getUsername());
             user.setEnabled(true);
             user.setPassword(encoder.encode(req.getPassword()));

             Set<Role> roles= new HashSet<>();
             for (String roleName: req.getRoles()){
                 Role role=roleRepository.findByName(roleName)
                         .orElseGet(()->{
                             Role newRole = new Role();
                             newRole.setName(roleName);
                             return roleRepository.save(newRole);
                         });
                 roles.add(role);
                 userRepository.save(user);
             }
         }
     }
}
