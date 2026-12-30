package software.ulpgc.kata4.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import software.ulpgc.kata4.application.operations.Operation;
import software.ulpgc.kata4.application.ports.Serializer;
import software.ulpgc.kata4.infrastructure.adapters.dtos.ErrorResponseDto;

public class PokemonListEndpoint implements Endpoint {
    private final Context context;
    private final Operation operation;
    private final Serializer serializer;

    public PokemonListEndpoint(Context context, Operation operation, Serializer serializer) {
        this.context = context;
        this.operation = operation;
        this.serializer = serializer;
    }

    @Override
    public void execute() {
        context.contentType("application/json");
        try {
            String n = context.queryParam("n");
            context.status(200).result(operation.execute(n));
        } catch (IllegalArgumentException e) {
            context.status(400).result(serializer.serialize(new ErrorResponseDto(e.getMessage())));
        }
    }
}