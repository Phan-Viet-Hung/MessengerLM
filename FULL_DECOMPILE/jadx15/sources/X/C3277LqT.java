package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.LqT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3277LqT extends 1NX {
    public final MigColorScheme A00;
    public final Integer A01;
    public final String A02;

    public C3277LqT(MigColorScheme migColorScheme, Integer num, String str) {
        csz.A0n(migColorScheme);
        this.A00 = migColorScheme;
        this.A02 = str;
        this.A01 = num;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r35) throws 0Up {
        20V r14;
        5nA r8;
        1Rt r1;
        csz.A0q(r35, 0);
        String str = this.A02;
        if (str == null || QJX.A19(str)) {
            return null;
        }
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            r14 = 20V.A07;
            r8 = null;
            r1 = 2QL.A0G(AbstractC1600L6t.A0S(), Fv8.A0o(), 1S9.A06(2J6.A0c(-2.0f)));
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            r14 = 20V.A0C;
            r8 = null;
            r1 = 2QL.A0J(AbstractC1600L6t.A0S(), 1S9.A05(-6.0f), 1S9.A06(2J6.A0N()));
        }
        MigColorScheme migColorScheme = this.A00;
        2QF r12 = 2QF.A0B;
        return new C3677Lwx(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, r8, r8, r8, 2QN.A04, r12, r8, r14, migColorScheme, r8, r8, str, r8, r8, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, false, false, false, false, false), r1, 1.0f);
    }
}
