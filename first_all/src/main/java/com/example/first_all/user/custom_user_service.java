package com.example.first_all.user;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
@Service
public class custom_user_service implements UserDetailsService
{
private final  UserRepo repo;
    public custom_user_service(UserRepo repo)
{
this.repo=repo;
}
    @Override
    public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
    user user = repo.findByName(name).orElseThrow(()->new UsernameNotFoundException("user not found"));   
    return User.withUsername(user.getName()).password(user.getPassword()).build();

}

}
