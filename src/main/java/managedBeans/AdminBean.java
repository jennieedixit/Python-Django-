package managedBeans;


import ejbs.AuthServiceLocal;
import entities.User;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.util.List;

@Named("adminBean")
@RequestScoped
public class AdminBean {
    @EJB AuthServiceLocal authService;
    private List<User> users;

    @PostConstruct
    public void init() {
        users = authService.allUsers();
    }

    public void addAdmin(Long userId) {
        authService.addRoleToUser(userId, "admin");
        users = authService.allUsers();
    }

    public List<User> getUsers() { return users; }
}