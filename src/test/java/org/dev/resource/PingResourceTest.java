package org.dev.resource;

import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PingResourceTest {

    @Test
    void pingReturnsOkWithPongBody() {
        PingResource resource = new PingResource();
        try (Response response = resource.ping()) {
            assertEquals(200, response.getStatus());
            assertEquals("pong", response.getEntity());
        }
    }
}
