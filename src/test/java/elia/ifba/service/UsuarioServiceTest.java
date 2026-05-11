package elia.ifba.service;

import elia.ifba.entity.Usuario;
import elia.ifba.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Maria");
        usuario.setEmail("maria@email.com");
        usuario.setSenha("123");
        usuario.setCpf("12345678900");
        usuario.setPerfil("ADMIN");
    }

    @Test
    void salvarDeveRetornarUsuarioSalvo() {
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.salvar(usuario);

        assertNotNull(resultado);
        assertEquals("Maria", resultado.getNome());
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void listarTodosDeveRetornarLista() {
        when(usuarioRepository.findAll()).thenReturn(Arrays.asList(usuario));

        List<Usuario> resultado = usuarioService.listarTodos();

        assertEquals(1, resultado.size());
        assertEquals("Maria", resultado.get(0).getNome());
        verify(usuarioRepository).findAll();
    }

    @Test
    void buscarPorIdDeveRetornarUsuario() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Usuario resultado = usuarioService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        verify(usuarioRepository).findById(1L);
    }

    @Test
    void buscarPorIdDeveLancarErroQuandoNaoEncontrar() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> usuarioService.buscarPorId(1L));

        assertEquals("Usuário não encontrado", exception.getMessage());
        verify(usuarioRepository).findById(1L);
    }

    @Test
    void atualizarDeveModificarUsuarioExistente() {
        Usuario atualizado = new Usuario();
        atualizado.setNome("Joana");
        atualizado.setEmail("joana@email.com");
        atualizado.setSenha("456");
        atualizado.setCpf("99999999999");
        atualizado.setPerfil("USER");

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Usuario resultado = usuarioService.atualizar(1L, atualizado);

        assertEquals("Joana", resultado.getNome());
        assertEquals("joana@email.com", resultado.getEmail());
        verify(usuarioRepository).findById(1L);
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void deletarDeveChamarRepository() {
        usuarioService.deletar(1L);

        verify(usuarioRepository).deleteById(1L);
    }
}