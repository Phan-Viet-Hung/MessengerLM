package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lqk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3294Lqk extends 1NX {
    public static final List A03 = QJb.A1O(XDj.A01.entrySet());
    public MigColorScheme A00;
    public List A01;
    public Function1 A02;

    public 1Jx render(2Gk r57) {
        20X r2 = Fv3.A0S(r57, 0);
        ArrayList arrayListA0z = 001.A0z();
        2JR r51 = 2JR.A09;
        long jA0E = 2J6.A0E();
        long jA09 = 2J6.A09();
        1Rt r45 = 2H1.A0m(r2, 1S9.A06(jA09), 1S9.A06(jA0E));
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator it = A03.iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(it);
            Object key = entryA1A.getKey();
            String str = (String) entryA1A.getValue();
            if ("SUPPORT".equals(key)) {
                1Rt r16 = 20Y.A0T(Fv6.A0X(r2, jA09), new NOZ(str, this, 7));
                ArrayList arrayListA0z3 = 001.A0z();
                ANT.A0t(2ZT.A0F(r57, 2132476200), Fv8.A0S(r2, 28), arrayListA0z3);
                arrayListA0z2.add(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            } else {
                20V r25 = 20V.A07;
                2QF r23 = 2QF.A0B;
                MigColorScheme migColorScheme = this.A00;
                1Rt r20 = 20Y.A0T(Fv6.A0X(r2, jA09), new NOZ(str, this, 8));
                arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r20, (2Qs) null, 2QN.A04, r23, (5Dq) null, r25, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
        }
        arrayListA0z.add(new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r51, (5tT) null, (String) null, arrayListA0z2, false));
        List<C2373Law> list = this.A01;
        if (!list.isEmpty()) {
            Fv4.A1J((1Rt) null, this.A00, arrayListA0z, 0);
            for (C2373Law c2373Law : list) {
                String str2 = c2373Law.A00;
                20V r24 = 20V.A02;
                2QF r21 = 2QF.A0B;
                MigColorScheme migColorScheme2 = this.A00;
                1Rt r18 = L8W.A00(Fv6.A0e(r2, Fv5.A0o(), 2J6.A0F()), c2373Law, 26);
                arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r18, (2Qs) null, 2QN.A04, r21, (5Dq) null, r24, migColorScheme2, (4Yd) null, (4Yc) null, str2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
        }
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
