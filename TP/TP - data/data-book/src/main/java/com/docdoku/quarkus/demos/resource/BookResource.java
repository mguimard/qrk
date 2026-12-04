package com.docdoku.quarkus.demos.resource;

import java.util.List;

import com.docdoku.quarkus.demos.model.Book;
import com.docdoku.quarkus.demos.model.Book_;
import com.docdoku.quarkus.demos.repository.BookRepository;

import io.quarkus.logging.Log;
import jakarta.data.Order;
import jakarta.data.Sort;
import jakarta.data.page.Page;
import jakarta.data.page.PageRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookResource {

    @Inject
    BookRepository repository;

    @GET
    public Response findAll(@DefaultValue("1") @QueryParam("page") int pageNumber) {
        PageRequest pr = PageRequest.ofPage(pageNumber, 10, true);
        Order<Book> order = Order.by(Sort.asc(Book_.ID));
        Page<Book> page = repository.findAll(pr, order);

        return Response
                .ok(page.content())
                .header("X-Total-Count", page.totalElements())
                .build();
    }

    @GET
    @Path("/author/{author}")
    public List<Book> findByAuthor(@PathParam("author") String author) {
        return repository.findByAuthor(author);
    }

    @POST
    public Response create(Book book) {
        Book saved = repository.insert(book);
        return Response.status(Response.Status.CREATED)
                .entity(saved)
                .build();
    }

    @GET
    @Path("/{id}")
    public Response get(@PathParam("id") Long id) {
        Book b = repository.findById(id).orElse(null);

        if (b != null) {
            return Response.ok().entity(b).build();
        }

        return Response.status(Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        Book b = repository.findById(id).orElse(null);

        if (b != null) {
            repository.delete(b);
            Log.info("deleted");
            return Response.accepted().build();
        }

        return Response.status(Status.NOT_FOUND).build();
    }

    @GET
    @Path("/year/{year}")
    public List<Book> getByYear(@PathParam("year") int year) {
        return repository.findByYear(year);
    }
}