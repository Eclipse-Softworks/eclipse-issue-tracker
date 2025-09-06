package com.eclipse.issuetracker.dto;

import com.eclipse.issuetracker.model.IssuePriority;
import com.eclipse.issuetracker.model.IssueStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class IssueDto {
    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private IssueStatus status;
    private IssuePriority priority;
    private Long assignedToId;
}
