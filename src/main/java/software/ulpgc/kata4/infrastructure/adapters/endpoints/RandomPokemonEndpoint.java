package software.ulpgc.kata4.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import software.ulpgc.kata4.application.operations.Operation;

public class RandomPokemonEndpoint implements Endpoint {
    private final Context context;
    private final Operation operation;

    public RandomPokemonEndpoint(Context context, Operation operation) {
        this.context = context;
        this.operation = operation;
    }

    @Override
    public void execute() {
        context.contentType("application/json");
        context.status(200).result(operation.execute(null));
    }
}