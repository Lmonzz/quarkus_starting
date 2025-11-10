package com.example;

import com.example.smartbar.api.TablesApi;
import com.example.smartbar.model.Table;
import com.example.smartbar.model.TableCreate;
import com.example.smartbar.model.TableUpdate;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

public class TablesResource implements TablesApi {
    private final Table table = new Table().name("chile");

    @Override
    public Response tablesGet() {
        return Response.ok(List.of(table)).build();
    }

    @Override
    public Response tablesPost(TableCreate tableCreate) {
        return Response.created(URI.create("todo")).build();
    }

    @Override
    public Response tablesTableIdDelete(String tableId) {
        return Response.ok().build();
    }

    @Override
    public Response tablesTableIdGet(String tableId) {
        return Response.ok(table).build();
    }

    @Override
    public Response tablesTableIdPut(String tableId, TableUpdate tableUpdate) {
        return Response.ok().build();
    }
}
