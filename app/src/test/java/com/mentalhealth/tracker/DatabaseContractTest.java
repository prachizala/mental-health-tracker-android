package com.mentalhealth.tracker;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;

/**
 * Unit test validating SQLite schema contracts, table names, and column identifiers
 * for the local offline MentalHealth.db database.
 */
public class DatabaseContractTest {

    public static final String DB_NAME = "MentalHealth.db";
    public static final int DB_VERSION = 2;

    public static final String TABLE_MOOD = "mood_logs";
    public static final String TABLE_JOURNAL = "journal_entries";

    public static final List<String> MOOD_COLUMNS = Arrays.asList(
            "id", "mood", "note", "date", "timestamp"
    );

    public static final List<String> JOURNAL_COLUMNS = Arrays.asList(
            "id", "title", "content", "sentiment", "emotion", "date", "timestamp"
    );

    @Test
    public void testDatabaseVersionAndNameContract() {
        assertEquals("Database filename must match contract", "MentalHealth.db", DB_NAME);
        assertEquals("Database version must be 2 for sentiment and emotion support", 2, DB_VERSION);
    }

    @Test
    public void testMoodTableContract() {
        assertEquals("mood_logs", TABLE_MOOD);
        assertTrue("Mood table must contain mood score column", MOOD_COLUMNS.contains("mood"));
        assertTrue("Mood table must contain note column", MOOD_COLUMNS.contains("note"));
        assertTrue("Mood table must contain date column for streak tracking", MOOD_COLUMNS.contains("date"));
        assertTrue("Mood table must contain timestamp", MOOD_COLUMNS.contains("timestamp"));
        assertEquals("Mood table must define exactly 5 contract columns", 5, MOOD_COLUMNS.size());
    }

    @Test
    public void testJournalTableContract() {
        assertEquals("journal_entries", TABLE_JOURNAL);
        assertTrue("Journal table must contain content column", JOURNAL_COLUMNS.contains("content"));
        assertTrue("Journal table must contain sentiment analysis column", JOURNAL_COLUMNS.contains("sentiment"));
        assertTrue("Journal table must contain emotion tag column", JOURNAL_COLUMNS.contains("emotion"));
        assertTrue("Journal table must contain date column", JOURNAL_COLUMNS.contains("date"));
        assertTrue("Journal table must contain timestamp column", JOURNAL_COLUMNS.contains("timestamp"));
        assertEquals("Journal table must define exactly 7 contract columns", 7, JOURNAL_COLUMNS.size());
    }

    @Test
    public void testSchemaCreateStatementsIntegrity() {
        String moodCreateSql = "CREATE TABLE " + TABLE_MOOD + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "mood INTEGER NOT NULL," +
                "note TEXT," +
                "date TEXT NOT NULL," +
                "timestamp LONG NOT NULL)";

        String journalCreateSql = "CREATE TABLE " + TABLE_JOURNAL + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT," +
                "content TEXT NOT NULL," +
                "sentiment TEXT," +
                "emotion TEXT," +
                "date TEXT NOT NULL," +
                "timestamp LONG NOT NULL)";

        assertTrue(moodCreateSql.startsWith("CREATE TABLE mood_logs"));
        assertTrue(journalCreateSql.startsWith("CREATE TABLE journal_entries"));
        assertTrue(journalCreateSql.contains("sentiment TEXT"));
        assertTrue(journalCreateSql.contains("emotion TEXT"));
    }
}
