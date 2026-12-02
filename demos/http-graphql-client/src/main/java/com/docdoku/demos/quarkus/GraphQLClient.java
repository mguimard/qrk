package com.docdoku.demos.quarkus;

import java.util.List;

import io.smallrye.graphql.client.typesafe.api.GraphQLClientApi;

@GraphQLClientApi(endpoint = "http://localhost:8080/graphql")
public interface GraphQLClient {

    public class Pizza {
        public String name;

        public Pizza() {

        }

        public Pizza(String name) {
            this.name = name;

        }
    }

    public List<Pizza> getPizza();

}
