package software.ulpgc.kata4.application.operations;

import software.ulpgc.kata4.application.domain.PokemonCatalog;
import software.ulpgc.kata4.application.ports.Serializer;

public class ObtainFirstPokemonsOperation implements Operation {
    private final PokemonCatalog pokemonCatalog;
    private final Serializer serializer;

    public ObtainFirstPokemonsOperation(PokemonCatalog pokemonCatalog, Serializer serializer) {
        this.pokemonCatalog = pokemonCatalog;
        this.serializer = serializer;
    }

    @Override
    public String execute(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Debe proporcionarse un número.");
        }
        int n;
        try {
            n = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Debe proporcionarse un número válido.");
        }
        if (n < 1 || n > 1025) {
            throw new IllegalArgumentException("El número debe de estar entre 1 y 1025.");
        }
        return serializer.serialize(pokemonCatalog.first(n));
    }

}
