package ejbs;

import entities.User;
import entities.UserRole;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Stateless
public class AuthService implements AuthServiceLocal{

    @PersistenceContext(unitName = "my_pu")
    private EntityManager em;

    public User validate(String username, String password) {
        TypedQuery<User> q = em.createQuery("SELECT u FROM User u WHERE u.username = :u AND u.password = :p", User.class);
        q.setParameter("u", username);
        q.setParameter("p", password);
        List<User> l = q.getResultList();
        return l.isEmpty() ? null : l.get(0);
    }

    public User register(String username, String password, String email) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        u.setEmail(email);
        em.persist(u);
        // assign role 'user'
        UserRole ur = new UserRole(u, "user");
        ur.setUser(u);
        em.persist(ur);
        return u;
    }

    public Set<String> findRolesByUsername(String username) {
        TypedQuery<String> q = em.createQuery(
            "SELECT r.roleName FROM UserRole r WHERE r.user.username = :u", String.class);
        q.setParameter("u", username);
        return new HashSet<>(q.getResultList());
    }

    public List<User> allUsers() {
        return em.createQuery("SELECT u FROM User u", User.class).getResultList();
    }

    // Utility: add role to user (admin-only)
    public void addRoleToUser(Long userId, String role) {
        User u = em.find(User.class, userId);
        if (u != null) {
            UserRole ur = new UserRole(u, role);
            em.persist(ur);
        }
    }
}