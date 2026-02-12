package br.edu.ifba.saj.fwads;

import br.edu.ifba.saj.fwads.model.Autor;
import br.edu.ifba.saj.fwads.model.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Biblioteca {
    public static ObservableList<Autor> listaAutores = FXCollections.observableArrayList();
    public static ObservableList<Usuario> listaUsuarios = FXCollections.observableArrayList();
    static{
        listaAutores.add(new Autor("José Silva","jose@email.com","123.456.789-10"));
        listaAutores.add(new Autor("Maria Santos","maria@email.com","987.654.321-00"));
        
        listaUsuarios.add(new Usuario("João da Silva", "joao@email.com", "123.456.789-10"));
        listaUsuarios.add(new Usuario("Ana Costa", "ana@email.com", "987.654.321-00"));
        listaUsuarios.add(new Usuario("Pedro Oliveira", "pedro@email.com", "456.789.123-45"));
    }
    
}
