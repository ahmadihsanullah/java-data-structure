package belajar.virtualthread.completablefuture.service;

import belajar.virtualthread.completablefuture.dto.Favorite;
import belajar.virtualthread.completablefuture.dto.Information;
import belajar.virtualthread.completablefuture.dto.Recent;
import belajar.virtualthread.completablefuture.dto.Saving;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class AccountService {

    public Information getInformationV1() {
        List<Favorite> favorites = getFavorites();
        List<Recent> recents = getRecents();
        List<Saving> savings = getSavings();

        return new Information(favorites, recents, savings);
    }

    public List<Favorite> getFavorites() {
        RestClient restClient = RestClient.create();

        List<Favorite> favorites = restClient.get()
                .uri("http://localhost:3013/favorites")
                .retrieve()
                .toEntity(new ParameterizedTypeReference<List<Favorite>>() {
                }).getBody();

        return favorites;
    }

    public List<Recent> getRecents() {
        RestClient restClient = RestClient.create();

        List<Recent> recents = restClient.get()
                .uri("http://localhost:3013/recents")
                .retrieve()
                .toEntity(new ParameterizedTypeReference<List<Recent>>() {
                }).getBody();

        return recents;
    }

    public List<Saving> getSavings() {
        RestClient restClient = RestClient.create();

        List<Saving> savings = restClient.get()
                .uri("http://localhost:3013/savings")
                .retrieve()
                .toEntity(new ParameterizedTypeReference<List<Saving>>() {
                }).getBody();

        return savings;
    }



}
