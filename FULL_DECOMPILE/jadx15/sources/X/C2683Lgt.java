package X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lgt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2683Lgt extends 1NX {
    public C2422Lbj A00;
    public Function0 A01;

    public 1Jx render(2Gk r33) {
        csz.A0q(r33, 0);
        long jA0G = 2J6.A0G();
        C2422Lbj c2422Lbj = this.A00;
        int i = c2422Lbj.A00;
        String strA12 = 4HW.A12(3C9.A0H(3C9.A0H(3C9.A0H(c2422Lbj.A03, "[[subject]]", c2422Lbj.A02), "[[expiration]]", 2ZT.A0L(r33, new Object[]{Integer.valueOf(i)}, 2131886428, i)), "[[Change]]", ""));
        int iA01 = Fv5.A01(1js.A0E, r33.A0D);
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(strA12);
        spannableStringBuilderA0A.append((CharSequence) " ");
        int length = spannableStringBuilderA0A.length();
        AbstractC1600L6t.A1N(spannableStringBuilderA0A, r33, 2132038448);
        spannableStringBuilderA0A.setSpan(new C1705LAv(this, iA01), length, spannableStringBuilderA0A.length(), 33);
        2JS r26 = 2JS.A04;
        1Rt r22 = 2H1.A0R(1Rt.A02, Fv5.A0p());
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A0N;
        C5072MgU c5072MgU = new C5072MgU(spannableStringBuilderA0A, null);
        arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_CENTER, null, 1js.A2C, null, (L78) AbstractC1610L7d.A05(L78.A00, 1S9.A06(jA0G)), c5072MgU, null, null, MBF.ON_SURFACE, null, null, null, num, 0Rv.A00, false, true));
        return new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
