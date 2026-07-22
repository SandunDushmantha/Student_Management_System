package lk.sandun.studentmanagerpro;

import org.glassfish.jersey.jdkhttp.JdkHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import java.net.URI;

public class Main {

    public static void main(String[] args) {

        String baseUri = "http://0.0.0.0:8080/";

        ResourceConfig config = new ResourceConfig().packages("lk.sandun.studentmanagerpro.controller.api");

        try {

            JdkHttpServerFactory.createHttpServer(URI.create(baseUri), config);

            System.out.println(" Standalone JAX-RS Backend started!");
            System.out.println("Access Subject at: http://localhost:8080/subject");
            System.out.println(" Access Student at: http://localhost:8080/student");

        } catch (Exception e) {
            System.err.println("Error starting server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}