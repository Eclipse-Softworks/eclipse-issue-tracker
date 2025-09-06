package com.eclipse.issuetracker.repository;

import com.eclipse.issuetracker.model.Issue;
import com.eclipse.issuetracker.model.IssueStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findByStatus(IssueStatus status);
    List<Issue> findByAssignedToId(Long userId);
    List<Issue> findByCreatedById(Long userId);
    List<Issue> findByPriority(String priority);
}
