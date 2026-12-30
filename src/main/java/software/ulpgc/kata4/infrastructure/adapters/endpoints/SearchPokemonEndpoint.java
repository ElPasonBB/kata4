package software.ulpgc.kata4.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import software.ulpgc.kata4.infrastructure.adapters.dtos.ErrorResponseDto;
import software.ulpgc.kata4.application.operations.Operation;
import software.ulpgc.kata4.application.ports.Serializer;

import java.util.NoSuchElementException;

public class SearchPokemonEndpoint implements Endpoint {
    private final Context context;
    private final Operation operation;
    private final Serializer serializer;

    public SearchPokemonEndpoint(Context context, Operation operation, Serializer serializer) {
        this.context = context;
        this.operation = operation;
        this.serializer = serializer;
    }

    @Override
    public void execute() {
        context.contentType("application/json");
        try {
            String name = context.pathParam("name");
            context.status(200).result(operation.execute(name));
        } catch (IllegalArgumentException e) {
            context.status(400).result(serializer.serialize(new ErrorResponseDto(e.getMessage())));
        } catch (NoSuchElementException e) {
            context.status(404).result(serializer.serialize(new ErrorResponseDto(e.getMessage())));
        }
    }
}