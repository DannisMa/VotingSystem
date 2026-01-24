package com.dannis.votingsystem.repository;

import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;

import com.dannis.votingsystem.entity.VotingItem;

@Repository
public interface VotingItemRepository extends JpaRepository<VotingItem, Long> 
{
    List<VotingItem> findAllByOrderByIdAsc();

    @Procedure("sp_vote_action")
    void vote(String userName,Long itemId);

    @Procedure("sp_add_item")
    void addItem(String itemName);

    @Procedure("sp_update_item_name")
    void updateItemsName(Long itemId, String newName);

    @Procedure("sp_delete_item")
    void deleteItem(Long itemId);
}
