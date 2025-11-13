package org.tanzu.streamtime.tool;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class TimeMcpTool {

    @McpTool(description = "Returns the current time as an ISO 8601 formatted string with timezone (e.g., '2024-01-15T14:30:00Z')")
    public String getCurrentTime() {
        return Instant.now().toString();
    }

    @McpTool(description = "Returns the current date in ISO format (e.g., '2024-01-15')")
    public String getCurrentDate() {
        return ZonedDateTime.now(ZoneId.of("UTC"))
            .format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    @McpTool(description = "Returns the current time in a human-readable format (e.g., 'Monday, January 15, 2024 at 2:30:00 PM UTC')")
    public String getCurrentTimeHumanReadable() {
        return ZonedDateTime.now(ZoneId.of("UTC"))
            .format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy 'at' h:mm:ss a z"));
    }

    @McpTool(description = "Returns the current time in the specified timezone as ISO 8601 string. Accepts timezone ID (e.g., 'America/New_York', 'Europe/London', 'Asia/Tokyo')")
    public String getCurrentTimeInTimezone(String timezoneId) {
        try {
            return ZonedDateTime.now(ZoneId.of(timezoneId)).toString();
        } catch (Exception e) {
            return "Invalid timezone ID: " + timezoneId + ". Please use IANA timezone identifiers like 'America/New_York'";
        }
    }
}
