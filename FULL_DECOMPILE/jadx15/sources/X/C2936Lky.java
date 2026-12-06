package X;

import android.graphics.drawable.ColorDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lky, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2936Lky extends 1NX {
    public 1Jx A00;
    public 2lj A01;
    public MigColorScheme A02;
    public String A03;
    public Function0 A04;

    public 1Jx render(2Gk r56) {
        csz.A0q(r56, 0);
        r56.A09(853742401, 0);
        try {
            MigColorScheme migColorScheme = this.A02;
            ColorDrawable colorDrawable = (ColorDrawable) C1617L7k.A01(r56, this, new Object[]{migColorScheme}, 104);
            r56.A07();
            int iFZ9 = migColorScheme.FZ9(2BO.A04);
            1PS r4 = r56.A0D;
            DisplayMetrics displayMetricsA0D = 7Bs.A0D(r4.A0B);
            int iMax = Math.max(displayMetricsA0D.widthPixels, displayMetricsA0D.heightPixels);
            C1642L8j c1642L8j = new C1642L8j(r4, new C1640L8h());
            20X r5 = 1Rt.A02;
            1Rt r15 = 2QL.A0Q(r5, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A00;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            c1642L8j.A24(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
            C1640L8h c1640L8h = c1642L8j.A01;
            c1640L8h.A02 = colorDrawable;
            long jA0d = 2J6.A0d(96);
            c1640L8h.A01 = r56.Fzs(jA0d);
            1Rt r43 = L8W.A00(Fv3.A0U(20Y.A0G(r5, iFZ9)), this, 103);
            ArrayList arrayListA0z2 = 001.A0z();
            2JR r50 = 2JR.A03;
            2JS r49 = 2JS.A04;
            1Rt r45 = 2H1.A0U(2H1.A0E(r5, jA0d), Fv5.A0l());
            ArrayList arrayListA0z3 = 001.A0z();
            String strA0I = 2ZT.A0I(r56, 2132040566);
            20V r23 = 20V.A05;
            2QF r21 = 2QF.A0I;
            2Qs r19 = 2Qs.A02;
            arrayListA0z3.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, r19, 2QN.A04, r21, (5Dq) null, r23, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z2.add(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, r49, r50, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z2.add(new 2JV(Fv8.A0R(r5, iMax), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            c1640L8h.A06 = new 2JV(r43, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false).makeShallowCopy();
            c1640L8h.A09 = this.A01;
            c1640L8h.A0C = this.A03;
            c1640L8h.A0D = true;
            c1640L8h.A0A = new C5790Mva(this);
            return c1642L8j.A22();
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
