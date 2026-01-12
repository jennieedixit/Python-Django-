/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejbs;

import entities.User;
import jakarta.ejb.Local;
import java.util.List;
import java.util.Set;

/**
 *
 * @author Jenika
 */
@Local
public interface AuthServiceLocal {
    public User validate(String username, String password);
    public User register(String username, String password, String email);
    public Set<String> findRolesByUsername(String username);
    public List<User> allUsers();
    public void addRoleToUser(Long userId, String role);
}
