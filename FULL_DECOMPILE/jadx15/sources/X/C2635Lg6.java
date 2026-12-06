package X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Lg6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2635Lg6 extends 1NX {
    public LCf A00;

    public 1Jx render(2Gk r27) {
        20X r4 = Fv3.A0S(r27, 0);
        1Rt r16 = 2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        LCf lCf = this.A00;
        List list = lCf.A07;
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = lCf.A05;
        NKM nkm = new NKM(lCf, 26);
        arrayListA0z.add(new C3477Lth(r4, 1QN.A01, feedbackSuggestionPreviewState, null, null, list, AbstractC1600L6t.A14(lCf, 103), null, null, nkm, false, true));
        return new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
