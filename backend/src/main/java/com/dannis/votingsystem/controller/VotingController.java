package com.dannis.votingsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dannis.votingsystem.dto.UserVotingRecordResponse;
import com.dannis.votingsystem.dto.VoteRequest;
import com.dannis.votingsystem.dto.VotingItemResponse;
import com.dannis.votingsystem.service.VotingService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/voting")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class VotingController 
{
       private final VotingService votingService;
       
       @GetMapping("/items")
       public List<VotingItemResponse> getAllVotingItems() 
       {
        return votingService.getAllVotingItems();
       }

       @PostMapping("/item")
       public void addItem(String itemName)
       {
        votingService.addItem(itemName);
       }

       @PostMapping("/vote")
       public void vote(@RequestBody VoteRequest request)
       {
        votingService.vote(request);
       }

       @GetMapping("/records/{userName}")
       public List<UserVotingRecordResponse> getUserRecords(@PathVariable String userName) 
       {
            return votingService.getUserVotingRecords(userName);
       }
}
