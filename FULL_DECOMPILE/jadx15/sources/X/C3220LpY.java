package X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LpY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3220LpY extends 1NX {
    public static final CallerContext A01 = CallerContext.A0A("PaymentsUriIconPileSpec");
    public ImmutableList A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r22) throws 0S4 {
        ArrayList arrayListA0m = Dhh.A0m(r22, 0);
        ImmutableList immutableList = this.A00;
        Iterator it = QJb.A1S(immutableList, 5).iterator();
        while (it.hasNext()) {
            arrayListA0m.add(09E.A04(001.A0n(it)));
        }
        if (arrayListA0m.isEmpty()) {
            return new 2JV(Fv5.A0P(20Y.A0B(1Rt.A02), (Math.min(immutableList.size(), 5) * 24.0f) + 8.0f), (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 001.A0z(), true);
        }
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        2Qr r3 = AbstractC1601L6u.A0K();
        r3.A0K = new 4u6(4.0f, 0.0f, migColorSchemeA0H.B7M(), false);
        2Qp r7 = AbstractC1601L6u.A0L(2Qt.A09, r3);
        Collections.reverse(arrayListA0m);
        ArrayList arrayListA02 = 39B.A02(arrayListA0m);
        int i = 0;
        for (Object obj : arrayListA0m) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            8f2 r1 = Fv4.A0D((Uri) obj, r22.A0D);
            r1.A28(A01);
            r1.A26(r7);
            r1.A0R(0.0f);
            r1.A0f(32.0f);
            r1.A0S(32.0f);
            r1.A1a(2J8.A04, i * (-8.0f));
            Fv7.A1I(r1, arrayListA02);
            i = i2;
        }
        2JS r15 = 2JS.A04;
        1Rt r10 = Fv5.A0P(20Y.A0B(1Rt.A02), (Math.min(immutableList.size(), 5) * 24.0f) + 8.0f);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it2 = arrayListA02.iterator();
        while (it2.hasNext()) {
            Fv7.A1Y(arrayListA0z, it2);
        }
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, true);
    }
}
