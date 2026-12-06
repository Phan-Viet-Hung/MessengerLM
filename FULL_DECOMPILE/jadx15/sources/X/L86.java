package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L86 extends 1NX {
    public static final 0V3 A0C = AbstractC1601L6u.A18(9);
    public static final 0V3 A0D = AbstractC1601L6u.A18(10);
    public static final 0V3 A0E = AbstractC1601L6u.A18(11);
    public static final 0V3 A0F = AbstractC1601L6u.A18(12);
    public static final 0V3 A0G = AbstractC1601L6u.A18(13);
    public static final 0V3 A0H = AbstractC1601L6u.A18(14);
    public static final 0V3 A0I = AbstractC1601L6u.A18(15);
    public static final 0V3 A0J = AbstractC1601L6u.A18(16);
    public int A00;
    public int A01;
    public 1Rt A02;
    public 5Dq A03;
    public 5Dq A04;
    public 20V A05;
    public 2ow A06;
    public MigColorScheme A07;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public /* synthetic */ L86(2ow r7, MigColorScheme migColorScheme, String str, int i, int i2, boolean z, boolean z2) {
        z2 = (i2 & 32) != 0 ? true : z2;
        2QF r5 = 2QF.A0B;
        2QF r4 = 2QF.A0D;
        20X r2 = 1Rt.A02;
        20V r1 = 20V.A0A;
        csz.A0o(migColorScheme);
        this.A08 = str;
        this.A07 = migColorScheme;
        this.A06 = r7;
        this.A01 = i;
        this.A0B = z;
        this.A0A = z2;
        this.A04 = r5;
        this.A03 = r4;
        this.A09 = false;
        this.A02 = r2;
        this.A05 = r1;
        this.A00 = 1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final GB6 A03(L7U l7u, String str) {
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(((2kK) l7u).A00.A02);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            return null;
        }
        GB6 gb6 = new GB6();
        gb6.A00 = uriA04;
        gb6.A01 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gb6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    public 1Jx render(2Gk r25) throws 0Up {
        FzV fzV;
        GB6 gb6;
        boolean z;
        0V3 r0;
        int iOrdinal;
        csz.A0q(r25, 0);
        2ow r9 = this.A06;
        6WE r3 = r9 != null ? r9.A02 : null;
        int i = this.A01;
        if (i > 0) {
            fzV = new FzV(Fv4.A0o(r25, i, 2132039862), true);
        } else if (r9 != null) {
            3Mn r6 = r9.A03;
            Context context = r25.A0D.A0B;
            csz.A0q(context, 0);
            fzV = new FzV(context.getString(r6.A00), false);
        } else {
            fzV = this.A0B ? new FzV(2ZT.A0I(r25, 2132039853), false) : null;
        }
        if (r3 != null) {
            aZ6 az6 = r9.A00;
            U9e u9e = r9.A01;
            asO aso = asO.$redex_init_class;
            int iOrdinal2 = r3.ordinal();
            if (iOrdinal2 == 0) {
                r0 = A0C;
            } else if (iOrdinal2 == 3 || iOrdinal2 == 1) {
                if (az6 != null) {
                    int iOrdinal3 = az6.ordinal();
                    if (iOrdinal3 == 0) {
                        r0 = A0D;
                    } else if (iOrdinal3 == 5) {
                        r0 = A0E;
                    } else if (iOrdinal3 == 1) {
                        r0 = A0F;
                    } else if (iOrdinal3 == 4) {
                        r0 = A0G;
                    } else if (iOrdinal3 == 3) {
                        r0 = A0H;
                    }
                }
                gb6 = null;
            } else if (iOrdinal2 == 2) {
                r0 = A0I;
            } else {
                if (iOrdinal2 != 4) {
                    throw 18k.A1A();
                }
                if (u9e == null || !((iOrdinal = u9e.ordinal()) == 14 || iOrdinal == 3)) {
                    r0 = A0I;
                } else {
                    r0 = A0J;
                }
            }
            gb6 = (GB6) r0.getValue();
        } else {
            gb6 = null;
        }
        r25.A09(1927308620, 0);
        try {
            2Vu r2 = ANR.A0U(r25, new Fvh(r3, 133), new Object[]{r3, gb6});
            r25.A09(1927308621, 0);
            GXk gXk = r3 != null ? new GXk(r3, gb6, this.A07, Fv3.A11(r25, new Fvh(r2, 134)), this.A09, 4HX.A1X(r2)) : null;
            String str = this.A08;
            MigColorScheme migColorScheme = this.A07;
            if (this.A0A) {
                z = 4HX.A1X(r2);
            }
            return new FzW(gXk, this.A02, this.A04, this.A03, this.A05, fzV, migColorScheme, str, this.A00, z);
        } catch (Throwable th) {
            r25.A07();
            throw th;
        }
    }
}
