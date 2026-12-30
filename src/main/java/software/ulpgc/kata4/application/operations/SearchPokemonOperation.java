package software.ulpgc.kata4.application.operations;

import software.ulpgc.kata4.application.domain.PokemonCatalog;
import software.ulpgc.kata4.application.ports.Serializer;

public class SearchPokemonOperation implements Operation {
    private final PokemonCatalog catalog;
    private final Serializer serializer;

    public SearchPokemonOperation(PokemonCatalog catalog, Serializer serializer) {
        this.catalog = catalog;
        this.serializer = serializer;
    }

    @Override
    public String execute(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Debe proporcionarse un nombre.");
        }
        return serializer.serialize(catalog.findByName(input.trim()));
    }
}