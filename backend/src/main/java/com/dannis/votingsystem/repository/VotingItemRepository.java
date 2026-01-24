package com.dannis.votingsystem.repository;

import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import com.dannis.votingsystem.entity.VotingItem;

@Repository
public interface VotingItemRepository extends JpaRepository<VotingItem, Long> 
{
    List<VotingItem> findAllByOrderByIdAsc();

    @Modifying
    @Query(value = "CALL sp_vote_action(:userName, :itemId)", nativeQuery = true)
    void vote(@Param("userName") String userName, @Param("itemId") Long itemId);

    @Modifying
    @Query(value = "CALL sp_add_item(:itemName)", nativeQuery = true)
    void addItem(@Param("itemName") String itemName);

    @Procedure("sp_update_item_name")
    void updateItemsName(Long itemId, String newName);

    @Procedure("sp_delete_item")
    void deleteItem(Long itemId);
}
