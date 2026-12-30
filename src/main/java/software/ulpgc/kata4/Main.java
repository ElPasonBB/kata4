package software.ulpgc.kata4;

import com.google.gson.Gson;
import io.javalin.Javalin;
import software.ulpgc.kata4.application.operations.*;
import software.ulpgc.kata4.infrastructure.adapters.JsonPokemonLoader;
import software.ulpgc.kata4.infrastructure.adapters.JsonSerializer;
import software.ulpgc.kata4.infrastructure.adapters.endpoints.PokemonListEndpoint;
import software.ulpgc.kata4.application.domain.PokemonCatalog;
import software.ulpgc.kata4.application.ports.PokemonLoader;
import software.ulpgc.kata4.application.ports.Serializer;
import software.ulpgc.kata4.infrastructure.adapters.endpoints.SearchPokemonEndpoint;

public class Main {
    private static final int PORT = 8080;
    private static final String POKEMON_API = "pokemon.json";

    public static void main(String[] args) {
        Gson gson = new Gson();
        PokemonLoader loader = new JsonPokemonLoader(gson, POKEMON_API);
        Serializer serializer = new JsonSerializer(gson);

        PokemonCatalog catalog = new PokemonCatalog(loader.load());

        Operation firstOperation = new ObtainFirstPokemonsOperation(catalog, serializer);
        Operation lastOperation = new ObtainLastPokemonsOperation(catalog, serializer);
        Operation exactOperation = new SearchPokemonOperation(catalog, serializer);

        Javalin app = Javalin.create();

        app.get("/pokemon/first", ctx -> new PokemonListEndpoint(ctx, firstOperation, serializer).execute());
        app.get("/pokemon/last", ctx -> new PokemonListEndpoint(ctx, lastOperation, serializer).execute());
        app.get("/pokemon/{name}", ctx -> new SearchPokemonEndpoint(ctx, exactOperation, serializer).execute());

        app.start(PORT);
    }
}