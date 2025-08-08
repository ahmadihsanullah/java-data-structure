package belajar.virtualthread.completablefuture.dto;

import java.util.List;

public record Information(
        List<Favorite> favoriteList,
        List<Recent> recentList,
        List<Saving> savingList
) {
}
