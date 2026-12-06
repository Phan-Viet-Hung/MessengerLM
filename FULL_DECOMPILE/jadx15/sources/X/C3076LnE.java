package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3076LnE extends 1NX {
    public int A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public List A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;

    public 1Jx render(2Gk r51) {
        20X r1 = Fv3.A0S(r51, 0);
        1Rt r40 = 2H1.A0U(r1, Fv5.A0m());
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = this.A03;
        if (strA0I == null) {
            strA0I = 2ZT.A0I(r51, 2132037945);
        }
        20V r20 = 20V.A08;
        2QF r18 = 2QF.A0B;
        MigColorScheme migColorScheme = this.A01;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        long jA0d = 2J6.A0d(37);
        1Rt r15 = Fv6.A0L(r1, jA0d);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        5dD r13 = 1VA.A03;
        2QN r17 = 2QN.A04;
        arrayListA0z.add(new 2QO(alignment, truncateAt, r13, (5nA) null, r15, (2Qs) null, r17, r18, (5Dq) null, r20, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        String strA0I2 = this.A02;
        if (strA0I2 == null) {
            strA0I2 = 2ZT.A0I(r51, 2132037946);
        }
        20V r21 = 20V.A02;
        arrayListA0z.add(new 2QO(alignment, truncateAt, r13, (5nA) null, Fv6.A0Y(r1, 1S9.A06(jA0d), 2J6.A09()), (2Qs) null, r17, 2QF.A0D, (5Dq) null, r21, migColorScheme, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        List list = this.A04;
        if (!list.isEmpty() || this.A07) {
            Function1 function1 = this.A05;
            Function1 function2 = this.A06;
            boolean z = this.A07;
            int i = this.A00;
            1Rt r0 = 2H1.A0S(r1, Fv5.A0o());
            csz.A0f(function1);
            iDB idb = new iDB();
            idb.A02 = migColorScheme;
            idb.A03 = list;
            idb.A04 = function1;
            idb.A05 = function2;
            idb.A06 = z;
            idb.A00 = i;
            idb.A01 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(idb);
        }
        return new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
