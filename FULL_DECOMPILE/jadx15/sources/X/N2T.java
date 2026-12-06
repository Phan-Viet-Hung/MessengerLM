package X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2T implements NRK {
    public FeedbackSuggestionPreviewState A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2T) {
                N2T n2t = (N2T) obj;
                if (!csz.areEqual(this.A00, n2t.A00) || this.A03 != n2t.A03 || !csz.areEqual(this.A01, n2t.A01) || !csz.areEqual(this.A02, n2t.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A03, 002.A04(this.A00) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A00;
        boolean z = this.A03;
        String str = this.A01;
        String str2 = this.A02;
        StringBuilder sbA0t = 001.A0t(feedbackSuggestionPreviewState, "NegativeFeedbackClicked(suggestionPreviewState=");
        sbA0t.append(", isEditScreen=");
        sbA0t.append(z);
        sbA0t.append(", requestId=");
        sbA0t.append(str);
        return 4HX.A0l(", responseId=", str2, sbA0t);
    }
}
