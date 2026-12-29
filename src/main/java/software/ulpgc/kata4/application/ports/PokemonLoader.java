package software.ulpgc.kata4.application.ports;

import software.ulpgc.kata4.application.model.Pokemon;

import java.util.List;

public interface PokemonLoader {
    List<Pokemon> load();
}
