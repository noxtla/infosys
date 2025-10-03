package com.example.demo.services.impl;

import com.example.demo.models.Friend;
import com.example.demo.services.interfaces.IPartyService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PartyServiceImpl implements IPartyService {

    @Override
    public Optional<Friend> findFriendInList(String name, List<Friend> friends) {
        // TODO: Implement
        return Optional.empty();
    }

    @Override
    public Optional<Friend> findFriendInMap(String name, List<Friend> friends) {
        // TODO: Implement
        return Optional.empty();
    }
}
