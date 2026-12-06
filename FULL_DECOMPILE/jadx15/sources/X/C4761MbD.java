package X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4761MbD {
    public FeedbackSuggestionPreviewState A00 = null;
    public String A01 = "WriteWithAIFeedbackBottomSheet";

    public C4761MbD() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4761MbD) {
                C4761MbD c4761MbD = (C4761MbD) obj;
                if (!csz.areEqual(this.A00, c4761MbD.A00) || !csz.areEqual(this.A01, c4761MbD.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A04(this.A00) * 31);
    }

    public String toString() {
        return 4HX.A0l(", screenName=", this.A01, 001.A0t(this.A00, "UIState(suggestionPreviewState="));
    }
}
