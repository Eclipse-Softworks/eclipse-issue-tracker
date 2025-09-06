package com.eclipse.issuetracker.controller;

import com.eclipse.issuetracker.model.Issue;
import com.eclipse.issuetracker.model.IssueStatus;
import com.eclipse.issuetracker.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @GetMapping
    public List<Issue> getAllIssues() {
        return issueService.getAllIssues();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Issue> getIssueById(@PathVariable Long id) {
        Issue issue = issueService.getIssueById(id);
        return ResponseEntity.ok(issue);
    }

    @PostMapping
    public Issue createIssue(@RequestBody Issue issue) {
        return issueService.createIssue(issue);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Issue> updateIssue(@PathVariable Long id, @RequestBody Issue issueDetails) {
        Issue updatedIssue = issueService.updateIssue(id, issueDetails);
        return ResponseEntity.ok(updatedIssue);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/status/{status}")
    public List<Issue> getIssuesByStatus(@PathVariable IssueStatus status) {
        return issueService.getIssuesByStatus(status);
    }

    @GetMapping("/assigned/{userId}")
    public List<Issue> getIssuesByAssignedUser(@PathVariable Long userId) {
        return issueService.getIssuesByAssignedUser(userId);
    }
}