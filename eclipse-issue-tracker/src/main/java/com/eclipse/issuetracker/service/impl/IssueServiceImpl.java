package com.eclipse.issuetracker.service.impl;

import com.eclipse.issuetracker.model.Issue;
import com.eclipse.issuetracker.model.IssueStatus;
import com.eclipse.issuetracker.repository.IssueRepository;
import com.eclipse.issuetracker.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Override
    public Issue createIssue(Issue issue) {
        return issueRepository.save(issue);
    }

    @Override
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    @Override
    public Issue getIssueById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found with id: " + id));
    }

    @Override
    public Issue updateIssue(Long id, Issue issueDetails) {
        Issue issue = getIssueById(id);
        issue.setTitle(issueDetails.getTitle());
        issue.setDescription(issueDetails.getDescription());
        issue.setStatus(issueDetails.getStatus());
        issue.setPriority(issueDetails.getPriority());
        issue.setAssignedTo(issueDetails.getAssignedTo());
        return issueRepository.save(issue);
    }

    @Override
    public void deleteIssue(Long id) {
        Issue issue = getIssueById(id);
        issueRepository.delete(issue);
    }

    @Override
    public List<Issue> getIssuesByStatus(IssueStatus status) {
        return issueRepository.findByStatus(status);
    }

    @Override
    public List<Issue> getIssuesByAssignedUser(Long userId) {
        return issueRepository.findByAssignedToId(userId);
    }
}