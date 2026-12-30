package software.ulpgc.kata4.application.domain;

import software.ulpgc.kata4.application.model.Pokemon;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class PokemonCatalog {
    private final List<Pokemon> pokemonList;

    public PokemonCatalog(List<Pokemon> pokemonList) {
        this.pokemonList = List.copyOf(pokemonList);
    }

    public List<Pokemon> first(int n) {
        return pokemonList.subList(0, n);
    }

    public List<Pokemon> last(int n) {
        return pokemonList.subList(pokemonList.size() - n, pokemonList.size());
    }

    public Pokemon random() {
        int index = ThreadLocalRandom.current().nextInt(pokemonList.size());
        return pokemonList.get(index);
    }

    public int size() {
        return pokemonList.size();
    }
}