package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lkj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2921Lkj extends 1NX {
    public int A00;
    public OId A01;
    public MigColorScheme A02;
    public Function1 A03;
    public boolean A04;

    public 1Jx render(2Gk r36) {
        csz.A0q(r36, 0);
        String strA0I = this.A04 ? 2ZT.A0I(r36, 2132020871) : Fv8.A11(r36, this.A00, 2131886151);
        r36.A09(-1689237183, 0);
        try {
            1Rt r4 = Fv7.A0Z(20Y.A0T(2H1.A0g(Fv3.A0T(), Fv6.A0o(), 1S9.A06(2J6.A0c(46.0f))), C6614NOl.A02(r36, this, 29)), strA0I);
            ArrayList arrayListA0z = 001.A0z();
            20V r15 = 20V.A0A;
            arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0D, (5Dq) null, r15, this.A02, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            return new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r36.A07();
            throw th;
        }
    }
}
