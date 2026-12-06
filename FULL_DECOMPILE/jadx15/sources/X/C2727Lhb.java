package X;

import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lhb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2727Lhb extends 1NX {
    public FeedbackMedia A00;
    public Integer A01;

    public 1Jx render(2Gk r28) {
        csz.A0q(r28, 0);
        Integer num = this.A00.A00;
        float f = (num == null || 1 - num.intValue() == 0) ? 1.0f : 0.5625f;
        20X r2 = 1Rt.A02;
        long jA0F = 2J6.A0F();
        long jA07 = 2J6.A07();
        1Rt r5 = 2H1.A02(2H1.A0p(r2, 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA0F)));
        2JR r11 = 2JR.A03;
        2JS r9 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        1Rt r17 = 2QL.A07(2H1.A0A(r2, 2J6.A0d(180)), f);
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new C3322LrC(r2, null, C6562NMk.A04(this, 66), 2J6.A0H()));
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, r9, (2JS) null, r11, (5tT) null, (String) null, arrayListA0z, false);
    }
}
