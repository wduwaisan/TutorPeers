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
	
	@Test
	void totalOfExactly300Minutes_isAccepted() {
	    SessionRules rules = new SessionRules();
	    assertDoesNotThrow(() -> rules.checkWeeklyLimit(180, 120));
	}

	@Test
	void firstBookingOf120Minutes_isAccepted() {
	    SessionRules rules = new SessionRules();
	    assertDoesNotThrow(() -> rules.checkWeeklyLimit(0, 120));
	}

	@Test
	void negativeMinutes_throwIllegalArgument() {
	    SessionRules rules = new SessionRules();
	    assertThrows(IllegalArgumentException.class,
	        () -> rules.checkWeeklyLimit(-10, 120));
	}
	
	
}
