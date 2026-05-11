package elia.ifba.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioEntityTest {

    @Test
    @DisplayName("Deve validar a criação de um usuário com 5 campos")
    void deveValidarAtributos() {
        Usuario usuario = new Usuario();
        usuario.setNome("Admin");
        usuario.setEmail("admin@bingo.com");
        usuario.setSenha("12345");
        usuario.setCpf("11122233344");
        usuario.setPerfil("ADMIN");

        // Asserções para validar os 5 campos exigidos
        assertEquals("Admin", usuario.getNome());
        assertEquals("admin@bingo.com", usuario.getEmail());
        assertNotNull(usuario.getSenha());
        assertEquals("11122233344", usuario.getCpf());
        assertEquals("ADMIN", usuario.getPerfil());
    }
}