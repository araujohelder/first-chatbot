package com.araujohelder;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("star-wars")
@Consumes(MediaType.TEXT_PLAIN)
@Produces(MediaType.TEXT_PLAIN)
public class StarWarsResource {

    @Inject
    StarWarsAssistant assistant;

    @POST
    public String chat(String userMessage) {
        return assistant.chat(userMessage);
    }
}
