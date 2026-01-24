package com.dannis.votingsystem.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dannis.votingsystem.dto.VoteRequest;
import com.dannis.votingsystem.dto.UserVotingRecordResponse;
import com.dannis.votingsystem.dto.VotingItemResponse;
import com.dannis.votingsystem.repository.VotingItemRepository;
import com.dannis.votingsystem.repository.VotingRecordRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VotingService {
    private final VotingItemRepository votingItemRepository;
    private final VotingRecordRepository votingRecordRepository;

    public List<VotingItemResponse> getAllVotingItems() {
        List<VotingItemResponse> votingItems = votingItemRepository.findAllByOrderByIdAsc()
                .stream()
                .map(item -> new VotingItemResponse(item.getId(), item.getItemName(), item.getVoteCount()))
                .toList();
        return votingItems;
    }

    @Transactional
    public void addItem(String itemName)
    {
        votingItemRepository.addItem(itemName);
    }

    @Transactional
    public void vote(VoteRequest request)
    {
        List<Long> itemIds = request.getItemIds();
        Collections.sort(itemIds);
        for(Long itemId : itemIds)
        {
            votingItemRepository.vote(request.getUserName(), itemId);
        }
    }

    @Transactional(readOnly = true)
    public List<UserVotingRecordResponse> getUserVotingRecords(String userName)
    {
        List<UserVotingRecordResponse> records = votingRecordRepository.findByUserName(userName)
            .stream()
            .map(record -> new UserVotingRecordResponse(
                record.getId(),
                record.getUserName(),
                record.getVotingItem().getId(),
                record.getVotingItem().getItemName()
            ))
            .toList();
        return records;
    }

    @Transactional
    public void updateItemsName(Long itemId, String newName)
    {
        votingItemRepository.updateItemsName(itemId, newName);
    }

    @Transactional
    public void deleteItem(Long itemId)
    {
        votingItemRepository.deleteItem(itemId);
    }
}