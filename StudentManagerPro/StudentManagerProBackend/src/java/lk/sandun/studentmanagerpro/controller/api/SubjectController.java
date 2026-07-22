package lk.sandun.studentmanagerpro.controller.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.sandun.studentmanagerpro.entity.Subject;
import lk.sandun.studentmanagerpro.util.HibernateUtil;
import org.hibernate.Session;
import java.util.List;

@Path("/subject")
public class SubjectController {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllSubject() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Subject> subject = session.createQuery("from Subject", Subject.class).list();

            return Response.ok(subject)
                    .header("Access-Control-Allow-Origin", "*")
                    .header("Access-Control-Allow-Methods", "GET, POST, DELETE, PUT, OPTIONS")
                    .header("Access-Control-Allow-Headers", "Content-Type")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error: " + e.getMessage())
                    .build();
        }
    }

    @OPTIONS
    public Response handleOptions() {
        return Response.ok()
                .header("Access-Control-Allow-Origin", "*")
                .header("Access-Control-Allow-Methods", "GET, POST, DELETE, PUT, OPTIONS")
                .header("Access-Control-Allow-Headers", "Content-Type")
                .build();
    }
}