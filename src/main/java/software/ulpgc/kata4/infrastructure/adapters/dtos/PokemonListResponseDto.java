package software.ulpgc.kata4.infrastructure.adapters.dtos;

import java.util.List;

public record PokemonListResponseDto(List<PokemonEntryDto> results) {}