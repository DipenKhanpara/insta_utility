package org.insta;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InstaUtility {

    public static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        //change this path only
        String followerJsonPath = "D:\\Dipen Drive\\Dipen\\Other\\insta_followers\\connections\\followers_and_following\\followers.json";
        String followingJsonPath = "D:\\Dipen Drive\\Dipen\\Other\\insta_followers\\connections\\followers_and_following\\following.json";

        JsonNode followersArray = mapper.readTree(new File(followerJsonPath));
        Map<String, String> followersMap = new HashMap<>();

        for (JsonNode node : followersArray) {
            JsonNode stringList = node.path("string_list_data");
            if (stringList.isArray() && !stringList.isEmpty()) {
                JsonNode item = stringList.get(0);
                String name = item.path("value").asText();
                String href = item.path("href").asText();
                followersMap.put(name, href);
            }
        }

        // ---------- Following ----------
        JsonNode followingRoot = mapper.readTree(new File(followingJsonPath));
        JsonNode followingArray = followingRoot.path("relationships_following");
        Map<String, String> followingMap = new HashMap<>();

        for (JsonNode node : followingArray) {
            JsonNode stringList = node.path("string_list_data");
            if (stringList.isArray() && !stringList.isEmpty()) {
                JsonNode item = stringList.get(0);
                String name = item.path("value").asText();
                String href = item.path("href").asText();
                followingMap.put(name, href);
            }
        }

        // ---------- Print Followers ----------
        System.out.println("Followers:");
        for (Map.Entry<String, String> entry : followersMap.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }

        // ---------- Print Following ----------
        System.out.println("\nFollowing:");
        for (Map.Entry<String, String> entry : followingMap.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }

        // ---------- People Not Following Back ----------
        List<String> notFollowingBack = new ArrayList<>();
        for (String followingName : followingMap.keySet()) {
            if (!followersMap.containsKey(followingName)) {
                notFollowingBack.add(followingName);
            }
        }

        System.out.println("\nNot following you back:");
        for (String name : notFollowingBack) {
            System.out.println(name + " → " + followingMap.get(name));
        }
    }
}