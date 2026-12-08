package net.clementlevallois.umigon.heuristics.tools;

import net.clementlevallois.umigon.model.classification.BooleanCondition;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class LexiconLoaderTest {

    @Test
    public void olderEnglishLexiconsUseTheSameCondition() {
        BooleanCondition condition = new BooleanCondition("isImmediatelyPrecededByPriorPositiveAssociation");
        assertEquals(BooleanCondition.BooleanConditionEnum.isImmediatelyPrecededByPositivePriorAssociation,
                condition.getBooleanConditionEnum());
    }

    @Test
    public void missingLanguageReturnsControlToCaller() {
        for (String language : new String[]{null, "", "  "}) {
            LoaderOfLexiconsAndConditionalExpressions loader = new LoaderOfLexiconsAndConditionalExpressions(language);
            assertThrows(IllegalArgumentException.class, loader::load);
        }
    }
}
