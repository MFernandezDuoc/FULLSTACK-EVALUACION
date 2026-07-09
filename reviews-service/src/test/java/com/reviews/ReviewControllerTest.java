package com.reviews;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.reviews.model.ReviewCalificacion;
import com.reviews.model.ReviewComentario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
class ReviewControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void healthEndpointShouldReturnOk() throws Exception {
        mockMvc.perform(get("/api/reviews/health"))
                .andExpect(status().isOk())
                .andExpect(content().string("reviews-service OK"));
    }

    @Test
    void shouldCreateAndListComment() throws Exception {
        ReviewComentario comentario = new ReviewComentario();
        comentario.setClienteId(1L);
        comentario.setProductoId(10L);
        comentario.setComentario("Muy buen producto");

        mockMvc.perform(post("/api/reviews/comentarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(comentario)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.comentario").value("Muy buen producto"));

        mockMvc.perform(get("/api/reviews/comentarios/producto/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    void shouldCreateAndListRating() throws Exception {
        ReviewCalificacion calificacion = new ReviewCalificacion();
        calificacion.setClienteId(2L);
        calificacion.setProductoId(20L);
        calificacion.setCalificacion(5);

        mockMvc.perform(post("/api/reviews/calificaciones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(calificacion)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.calificacion").value(5));

        mockMvc.perform(get("/api/reviews/calificaciones/producto/20"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }
}
