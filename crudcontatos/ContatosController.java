package crudcontatos;

import java.util.*;

public class ContatosController {
    private List<Contatos> Contatosprivate = new ArrayList<>();
    private int nextId = 1;

    public void adicionar(Contatos contatos){
        contatos.setId(nextId++);
        Contatosprivate.add(contatos);
    }
    public List<Contatos> listar() {
        return Contatosprivate;
    }

    public boolean atualizar(int id, Contatos novoContato){
        for(Contatos p : Contatosprivate){
            if (p.getId() == id){
                p.setNome(novoContato.getNome());
                p.setNumero(novoContato.getNumero());
                return true;
            }
        }
        return false;
    }

    public boolean remover(int id) {
        return Contatosprivate.removeIf(p -> p.getId() == id);
    }
}
