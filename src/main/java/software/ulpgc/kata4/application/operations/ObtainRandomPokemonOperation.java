package software.ulpgc.kata4.application.operations;

import software.ulpgc.kata4.application.domain.PokemonCatalog;
import software.ulpgc.kata4.application.ports.Serializer;

public class ObtainRandomPokemonOperation implements Operation {
    private final PokemonCatalog catalog;
    private final Serializer serializer;

    public ObtainRandomPokemonOperation(PokemonCatalog catalog, Serializer serializer) {
        this.catalog = catalog;
        this.serializer = serializer;
    }

    @Override
    public String execute(String input) {
        return serializer.serialize(catalog.random());
    }
}