import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

class SessionRulesBr04Test {

    @Test
    void noticeOf1h59m_isTooLate() {
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.minusMinutes(119);

        RuleViolationException error = assertThrows(
            RuleViolationException.class,
            () -> rules.checkNotice(now, start));

        assertEquals("TOO_LATE", error.getCode());
    }
    
}
