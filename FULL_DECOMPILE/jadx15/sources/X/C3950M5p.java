package X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M5p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3950M5p extends AbstractC4272MIv {
    public FeedbackSuggestionPreviewState A00 = null;

    public C3950M5p() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3950M5p) && csz.areEqual(this.A00, ((C3950M5p) obj).A00));
    }

    public int hashCode() {
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A00;
        if (feedbackSuggestionPreviewState == null) {
            return 0;
        }
        return feedbackSuggestionPreviewState.hashCode();
    }

    public String toString() {
        return 18n.A0V("BadOptionsFeedback(suggestionPreviewState=", this.A00);
    }
}
