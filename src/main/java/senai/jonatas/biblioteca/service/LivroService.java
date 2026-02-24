package senai.jonatas.biblioteca.service;

import org.springframework.stereotype.Service;
import senai.jonatas.biblioteca.entity.Livro;

import java.util.List;

@Service
public class LivroService {

    private List<Livro> livros = List.of(
            new Livro() {{
                setId(1);
                setTitulo("O Senhor dos Anéis");
                setDescricao("Uma épica aventura de fantasia.");
            }},
            new Livro() {{
                setId(2);
                setTitulo("Harry Potter e a Pedra Filosofal");
                setDescricao("A primeira aventura do jovem bruxo Harry Potter.");
            }}
    );

    public List<Livro> listarLivros() {
        return livros;
    }

    public Livro getLivro(Integer id) {
        return livros.stream()
                .filter(livro -> livro.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
