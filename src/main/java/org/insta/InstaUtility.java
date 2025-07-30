package org.insta;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class InstaUtility {

    public static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        //change this path only
        String followerJsonPath = "D:\\Dipen Drive\\Dipen\\Other\\insta_followers\\connections\\followers_and_following\\followers.json";
        String followingJsonPath = "D:\\Dipen Drive\\Dipen\\Other\\insta_followers\\connections\\followers_and_following\\following.json";

        // Read followers.json
        JsonNode followersArray = mapper.readTree(new File(followerJsonPath));
        List<String> followers = new ArrayList<>();

        for (JsonNode node : followersArray) {
            JsonNode stringList = node.path("string_list_data");
            if (stringList.isArray() && !stringList.isEmpty()) {
                String name = stringList.get(0).path("value").asText();
                followers.add(name);
            }
        }

        // Read following.json
        JsonNode followingRoot = mapper.readTree(new File(followingJsonPath));
        List<String> following = new ArrayList<>();

        JsonNode followingArray = followingRoot.path("relationships_following");
        for (JsonNode node : followingArray) {
            JsonNode stringList = node.path("string_list_data");
            if (stringList.isArray() && !stringList.isEmpty()) {
                String name = stringList.get(0).path("value").asText();
                following.add(name);
            }
        }

        // Print results
        System.out.println("Followers:");
        System.out.println(followers);

        System.out.println("\nFollowing:");
        System.out.println(following);

        // Optional: Who you're following but not following you back
        List<String> notFollowingBack = new ArrayList<>(following);
        notFollowingBack.removeAll(followers);
        System.out.println("\nNot following you back:");
        notFollowingBack.forEach(System.out::println);
    }
}