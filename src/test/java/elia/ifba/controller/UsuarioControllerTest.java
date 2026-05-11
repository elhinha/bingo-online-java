package elia.ifba.controller;

import elia.ifba.entity.Usuario;
import elia.ifba.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UsuarioController.class) // Anotação específica para testar Controllers
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc; // Simula requisições HTTP

    @MockBean
    private UsuarioService usuarioService; // Mock do serviço

    @Test
    void deveRetornarStatusOkAoListarUsuarios() throws Exception {
        // Simula que o serviço retorna uma lista vazia quando o controller chamar
        mockMvc.perform(get("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()); // Asserção: Verifica se o status é 200 (OK)
    }
}