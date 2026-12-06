package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lmf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3041Lmf extends 1NX {
    public 1Rt A00;
    public 2QF A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    public 1Jx render(2Gk r49) {
        1Rt r7;
        1Rt r0;
        1Rq r8;
        csz.A0q(r49, 0);
        String strA0I = 2ZT.A0I(r49, 2132035976);
        2JS r42 = 2JS.A04;
        2JR r43 = 2JR.A03;
        1Rt r9 = 2QR.A07(2Jv.A07(2Jv.A02(this.A00), strA0I), new Fxp(this, 44), 0.0f, 0.0f);
        Function0 function0 = this.A03;
        boolean z = this.A06;
        if (function0 == null) {
            r0 = 1Rt.A02;
            r7 = r0;
        } else {
            String strA0I2 = 2ZT.A0I(r49, z ? 2132035980 : 2132035977);
            r7 = 1Rt.A02;
            r0 = 20Y.A0T(Fv7.A0b(20Y.A0N(Fv3.A0U(r7), Fv6.A0u(17)), new FzE(strA0I2, 11)), new Fxp(function0, 45));
        }
        1Rt r37 = r9.A00(r0);
        ArrayList arrayListA0z = 001.A0z();
        Fv4.A0v(2ZT.A0F(r49, 2132542543), 2Jv.A03(Fv4.A0S(r7, 2J6.A0E())), arrayListA0z);
        1Rt r12 = 2Jv.A03(Fv6.A0V(r7, 2J6.A07()));
        if (this.A05) {
            r8 = 8hY.A06(2R4.A05(20V.A0A).A00(r49.A0D.A0B), r49, r12, strA0I, this.A02.FZ9(this.A01), -2097200, 2J6.A0b(11.0f));
        } else {
            20V r17 = 20V.A0A;
            MigColorScheme migColorScheme = this.A02;
            r8 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r12, (2Qs) null, 2QN.A04, this.A01, (5Dq) null, r17, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false);
        }
        arrayListA0z.add(r8);
        return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, r43, (5tT) null, (String) null, arrayListA0z, false);
    }
}
