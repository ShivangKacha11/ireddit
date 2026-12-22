package org.dev.resource;

import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PingResourceTest {

    @Test
    void pingReturns200WithPong() {
        Response response = new PingResource().ping();
        try {
            assertEquals(200, response.getStatus());
            assertEquals("pong", response.getEntity());
        } finally {
            response.close();
        }
    }
}
