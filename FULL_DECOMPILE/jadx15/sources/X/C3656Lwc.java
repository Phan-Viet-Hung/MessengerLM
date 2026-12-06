package X;

import android.graphics.Typeface;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lwc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3656Lwc extends 579 {
    public long A00;
    public Typeface A01;
    public 4Zh A02;
    public String A03;
    public boolean A04;

    public 2L5 A08(2Ks r7) {
        csz.A0q(r7, 0);
        r7.A09(-1565270977, 0);
        try {
            2np r5 = C6566NMo.A02(r7, 135);
            String str = this.A03;
            long j = this.A00;
            Typeface typeface = this.A01;
            csz.A0q(str, 0);
            csz.A0f(typeface);
            C5943My4 c5943My4 = new C5943My4();
            c5943My4.A02 = str;
            c5943My4.A00 = j;
            c5943My4.A01 = typeface;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1600L6t.A0Q(null, c5943My4, AbstractC1602L6v.A0o(r7, AbstractC1602L6v.A0p(C5866Mwp.A00, null, true), L89.A00(r5, this, r7, 28)));
        } catch (Throwable th) {
            r7.A07();
            throw th;
        }
    }
}
