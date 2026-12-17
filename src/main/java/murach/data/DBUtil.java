package murach.data;

import java.util.HashMap;
import java.util.Map;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DBUtil {

    private static final EntityManagerFactory emf = buildEntityManagerFactory();

    private static EntityManagerFactory buildEntityManagerFactory() {
        String dbUrl = System.getenv("DB_URL");
        if (dbUrl != null && !dbUrl.isEmpty()) {
            Map<String, String> props = new HashMap<>();
            props.put("jakarta.persistence.jdbc.url", dbUrl);

            String dbUser = System.getenv("DB_USER");
            if (dbUser != null && !dbUser.isEmpty()) {
                props.put("jakarta.persistence.jdbc.user", dbUser);
            }

            String dbPassword = System.getenv("DB_PASSWORD");
            if (dbPassword != null) {
                props.put("jakarta.persistence.jdbc.password", dbPassword);
            }

            return Persistence.createEntityManagerFactory("emailListPU", props);
        }
        return Persistence.createEntityManagerFactory("emailListPU");
    }

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}
