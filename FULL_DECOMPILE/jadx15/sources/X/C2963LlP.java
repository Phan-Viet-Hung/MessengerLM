package X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LlP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2963LlP extends 1NX {
    public FeedbackSuggestionPreviewState A00;
    public Function1 A01;
    public Function1 A02;
    public Function1 A03;
    public boolean A04;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(66956681, 0);
        try {
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r20, "android.permission.WRITE_EXTERNAL_STORAGE", null);
            20X r6 = Fv3.A0R(r20);
            1Rt r9 = 2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new C3536Luf(r6, this.A00, null, this.A03, this.A02, C6615NOm.A04(ex6VarA01, this, 68), this.A04));
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
