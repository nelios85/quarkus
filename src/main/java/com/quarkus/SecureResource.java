package com.quarkus;

import org.eclipse.microprofile.jwt.Claim;
import org.eclipse.microprofile.jwt.Claims;

import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("secure")
@RequestScoped
public class SecureResource {
	
	@Claim(standard = Claims.preferred_username)
	private String usarname;
	
	@GET
	@Path("Claim")
	@RolesAllowed("Subscriber")
	public String getClaim() {
		return usarname;
	}

}
