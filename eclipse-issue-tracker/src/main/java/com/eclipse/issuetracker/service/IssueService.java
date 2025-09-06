package com.eclipse.issuetracker.service;

import com.eclipse.issuetracker.model.Issue;
import com.eclipse.issuetracker.model.IssueStatus;
import java.util.List;

public interface IssueService {
    Issue createIssue(Issue issue);
    List<Issue> getAllIssues();
    Issue getIssueById(Long id);
    Issue updateIssue(Long id, Issue issueDetails);
    void deleteIssue(Long id);
    List<Issue> getIssuesByStatus(IssueStatus status);
    List<Issue> getIssuesByAssignedUser(Long userId);
}