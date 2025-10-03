package com.example.demo.services.interfaces;

import com.example.demo.models.Friend;

import java.util.List;
import java.util.Optional;

public interface IPartyService {
    Optional<Friend> findFriendInList(String name, List<Friend> friends);
    Optional<Friend> findFriendInMap(String name, List<Friend> friends);
}
