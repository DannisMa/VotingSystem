package com.dannis.votingsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dannis.votingsystem.dto.UpdateItemRequest;
import com.dannis.votingsystem.dto.UserVotingRecordResponse;
import com.dannis.votingsystem.dto.VoteRequest;
import com.dannis.votingsystem.dto.VotingItemResponse;
import com.dannis.votingsystem.service.VotingService;

import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/voting")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class VotingController 
{
       private final VotingService votingService;
       
       @GetMapping("/items")
       @PermitAll
       public List<VotingItemResponse> getAllVotingItems() 
       {
          return votingService.getAllVotingItems();
       }

       @PostMapping("/item")
       public void addItem(@Valid
                           @RequestParam("itemName") 
                           @NotBlank
                           @Size(min = 1, max = 30)
                           @Pattern(regexp = "^[a-zA-Z\\u4e00-\\u9fa50-9_]+$", message = "items can only contain letters, number and underscores")
                           String itemName)
       {
        votingService.addItem(itemName);
       }

       @PostMapping("/vote")
       public void vote(@Valid @RequestBody VoteRequest request)
       {
        votingService.vote(request);
       }

       @GetMapping("/records/{userName}")
       public List<UserVotingRecordResponse> getUserRecords(@PathVariable String userName) 
       {
            return votingService.getUserVotingRecords(userName);
       }
      @PutMapping("/item")
       public void updateItemName(@Valid @RequestBody UpdateItemRequest request)
       {
         System.console().printf("更新 %d to %s\n", request.getItemId(), request.getNewName());
          votingService.updateItemsName(request.getItemId(), request.getNewName());
       }

       @DeleteMapping("/item")
       public void deleteItem(@RequestParam("itemId") Long itemId)
       {
          votingService.deleteItem(itemId);
       }
}
