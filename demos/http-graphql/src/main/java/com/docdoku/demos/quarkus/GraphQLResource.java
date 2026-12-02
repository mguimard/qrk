package com.docdoku.demos.quarkus;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.microprofile.graphql.DefaultValue;
import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Query;
import org.eclipse.microprofile.graphql.Source;

import jakarta.enterprise.context.ApplicationScoped;

@GraphQLApi
@ApplicationScoped
public class GraphQLResource {

    public class Pizza {
        public String name;

        public Pizza(String name) {
            this.name = name;

        }
    }

    public class Hero {
        public String name;
        public Pizza pizza;

        public Hero(String name, Pizza p) {
            this.name = name;
            this.pizza = p;
        }
    }

    List<Pizza> pizzas = new ArrayList<>(List.of(new Pizza("savoyarde")));

    List<Hero> heros = new ArrayList<>(List.of(
            new Hero("Shrek", new Pizza("Chorizo")),
            new Hero("Batman", new Pizza("Saumon")),
            new Hero("Spiderman", new Pizza("Spiders"))));

    // curl -XPOST localhost:8080/graphql -H"Content-Type: application/json" -d '{
    // "query" : " query { hero(prefix: \"S\") { name }}" }'
    @Query("hero")
    public List<Hero> getHeros(@DefaultValue("B") String prefix) {
        return heros.stream().filter(h -> h.name.startsWith(prefix)).toList();
    }

    @Query("pizza")
    public List<Pizza> getPizza() {
        return pizzas;
    }

    public String description(@Source Pizza p) {
        return "Pizza: " + p.name + " miam";
    }

    @Mutation
    public boolean addPizza(@Name("name") String s) {
        pizzas.add(new Pizza(s));
        return true;
    }
}
