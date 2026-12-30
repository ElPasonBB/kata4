package software.ulpgc.kata4.application.operations;

import software.ulpgc.kata4.application.domain.PokemonCatalog;
import software.ulpgc.kata4.application.ports.Serializer;

public class ObtainExactPokemonOperation implements Operation {
    private final PokemonCatalog pokemonCatalog;
    private final Serializer serializer;

    public ObtainExactPokemonOperation(PokemonCatalog pokemonCatalog, Serializer serializer) {
        this.pokemonCatalog = pokemonCatalog;
        this.serializer = serializer;
    }

    @Override
    public String execute(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Debe proporcionarse un ID.");
        }
        int id;
        try {
            id = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El ID debe de ser un número.");
        }
        if (id < 1 || id > 1025) {
            throw new IllegalArgumentException("El ID debe de estar entre 1 y 1025.");
        }
        return serializer.serialize(pokemonCatalog.at(id));
    }
}
