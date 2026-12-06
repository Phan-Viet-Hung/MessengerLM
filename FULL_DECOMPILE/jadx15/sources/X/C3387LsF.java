package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LsF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3387LsF extends 1NX {
    public static final CallerContext A06;
    public static final 2Qp A07;
    public static final AU3 A08;
    public FbUserSession A00;
    public 1Rt A01;
    public NTS A02;
    public MigColorScheme A03;
    public Function1 A04;
    public boolean A05;

    static {
        AU4 au4 = AU3.A00;
        long jA0c = 2J6.A0c(18.0f);
        AU3 au3 = AU4.A00;
        A08 = new AU6(jA0c);
        A06 = CallerContext.A0A("CloseFriendsFeedExternalLink");
        2Qr r1 = HqC.A0K();
        r1.A0c = true;
        A07 = Fv3.A0I(r1);
    }

    public 1Jx render(2Gk r81) {
        csz.A0q(r81, 0);
        NTS nts = this.A02;
        String strDP6 = nts.DP6();
        String strDJW = nts.DJW();
        String strDBP = nts.DBP();
        String strDIC = nts.DIC();
        r81.A09(900271233, 0);
        try {
            Fqo fqoA0U = AbstractC1602L6v.A0U(r81, new C6508NKh(strDIC, 1), new Object[]{strDIC});
            String strA0I = 2ZT.A0I(r81, 2132020911);
            String strA0I2 = 2ZT.A0I(r81, 2132020895);
            r81.A09(900271234, 0);
            String strA15 = AbstractC1602L6v.A15(r81, new huT(strA0I2, strA0I, 1, this), new Object[]{nts, strA0I, strA0I2});
            1Rt r9 = this.A01;
            20X r10 = 1Rt.A02;
            1Rt r4 = 20Y.A0L(2H1.A02(r10), A08);
            MigColorScheme migColorScheme = this.A03;
            1Rt r5 = r9.A00(Fv4.A0U(r4, 1gz.A07, migColorScheme));
            if (strDP6 != null && !QJX.A19(strDP6)) {
                r5 = Fv3.A0U(20Y.A0T(r5, new NOZ(strDP6, this, 2)));
            }
            ArrayList arrayListA0z = 001.A0z();
            if (fqoA0U != null) {
                arrayListA0z.add(new C3414Lsg(this.A00, r10, AQE.A03, null, null, C6614NOl.A03(fqoA0U, 27), 1.7777778f, this.A05));
            }
            if (strA15 != null || strDJW != null || strDBP != null) {
                1S9 r71 = Fv6.A0o();
                1Rt r70 = 2H1.A0W(r10, Fv6.A0r());
                ArrayList arrayListA0z2 = 001.A0z();
                if (strA15 != null) {
                    20V r18 = 20V.A0A;
                    2QF r16 = 2QF.A0D;
                    arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r16, (5Dq) null, r18, migColorScheme, (4Yd) null, (4Yc) null, strA15, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                }
                if (strDJW != null) {
                    20V r34 = 20V.A0C;
                    2QF r32 = 2QF.A0B;
                    arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r32, (5Dq) null, r34, migColorScheme, (4Yd) null, (4Yc) null, strDJW, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, false));
                }
                if (strDBP != null) {
                    20V r50 = 20V.A04;
                    2QF r48 = 2QF.A0D;
                    arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r48, (5Dq) null, r50, migColorScheme, (4Yd) null, (4Yc) null, strDBP, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, false));
                }
                arrayListA0z.add(new 2IP(r70, r71, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
            return Fv5.A0d(r5, arrayListA0z, false);
        } catch (Throwable th) {
            r81.A07();
            throw th;
        }
    }
}
