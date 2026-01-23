package com.dannis.votingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dannis.votingsystem.entity.VotingRecord;
import java.util.List;


public interface VotingRecordRepository extends JpaRepository<VotingRecord, Long> 
{
    List<VotingRecord> findByUserName(String userName);   
}
