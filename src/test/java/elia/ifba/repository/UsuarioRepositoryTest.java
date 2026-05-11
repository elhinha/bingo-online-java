package elia.ifba.repository;

import elia.ifba.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void salvarDevePersistirUsuario() {
        Usuario usuario = new Usuario();
        usuario.setNome("Maria");
        usuario.setEmail("maria@email.com");
        usuario.setSenha("123");
        usuario.setCpf("12345678900");
        usuario.setPerfil("ADMIN");

        Usuario salvo = usuarioRepository.save(usuario);

        assertNotNull(salvo.getId());
        assertEquals("Maria", salvo.getNome());
    }

    @Test
    void findByEmailDeveRetornarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setNome("Joana");
        usuario.setEmail("joana@email.com");
        usuario.setSenha("456");
        usuario.setCpf("99999999999");
        usuario.setPerfil("USER");

        usuarioRepository.save(usuario);

        Optional<Usuario> encontrado = usuarioRepository.findByEmail("joana@email.com");

        assertTrue(encontrado.isPresent());
        assertEquals("Joana", encontrado.get().getNome());
    }
}