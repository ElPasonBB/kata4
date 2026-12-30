package software.ulpgc.kata4.application.domain;

import software.ulpgc.kata4.application.model.Pokemon;

import java.util.List;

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

    public List<Pokemon> findByName(String query) {
        String lowerQuery = query.toLowerCase();
        return pokemonList.stream()
                .filter(pokemon -> pokemon.name().toLowerCase().contains(lowerQuery))
                .toList();
    }

    public int size() {
        return pokemonList.size();
    }
}