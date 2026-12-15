import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SessionRulesBr03Test {

	@Test
	void totalOf301Minutes_isRejected() {
	    SessionRules rules = new SessionRules();
	    RuleViolationException error = assertThrows(
	        RuleViolationException.class,
	        () -> rules.checkWeeklyLimit(181, 120));
	    assertEquals("WEEKLY_LIMIT_EXCEEDED", error.getCode());
	}
	
	
}
