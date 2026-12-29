package software.ulpgc.kata4.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.kata4.infrastructure.adapters.dtos.PokemonEntryDto;
import software.ulpgc.kata4.infrastructure.adapters.dtos.PokemonListResponseDto;
import software.ulpgc.kata4.application.model.Pokemon;
import software.ulpgc.kata4.application.ports.PokemonLoader;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.IntStream;

public class JsonPokemonLoader implements PokemonLoader {
    private final Gson gson;
    private final String resourceName;

    public JsonPokemonLoader(Gson gson, String resourceName) {
        this.gson = gson;
        this.resourceName = resourceName;
    }

    @Override
    public List<Pokemon> load() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (is == null) {
                throw new IllegalStateException("No se encontró el recurso: " + resourceName);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                PokemonListResponseDto dto = gson.fromJson(reader, PokemonListResponseDto.class);
                List<PokemonEntryDto> results = dto.results();
                return IntStream.range(0, results.size())
                        .mapToObj(i -> new Pokemon(i + 1, results.get(i).name()))
                        .toList();
            }
        } catch (Exception e) {
            throw new RuntimeException("Error cargando " + resourceName, e);
        }
    }
}