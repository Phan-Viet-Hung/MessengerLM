package X;

import android.graphics.Path;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Ltj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3479Ltj extends 1NX {
    public final int A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final boolean A06;
    public final float A07;
    public final float A08;
    public final float A09;
    public final float A0A;
    public final 1PX A0B;
    public final 1PX A0C;
    public final 1PX A0D;
    public final String A0E;

    public C3479Ltj(FbUserSession fbUserSession, 1PX r2, 1PX r3, 1PX r4, MigColorScheme migColorScheme, Integer num, String str, String str2, String str3, float f, float f2, float f3, float f4, int i, boolean z) {
        csz.A0n(str);
        csz.A0h(migColorScheme);
        this.A04 = str;
        this.A09 = f;
        this.A00 = i;
        this.A0E = str2;
        this.A02 = migColorScheme;
        this.A07 = f2;
        this.A08 = f3;
        this.A0A = f4;
        this.A0C = r2;
        this.A0B = r3;
        this.A0D = r4;
        this.A06 = z;
        this.A01 = fbUserSession;
        this.A05 = str3;
        this.A03 = num;
    }

    public 1Jx render(2Gk r21) {
        int i = 7Bs.A0D(Fv3.A0N(r21).A0B).densityDpi;
        r21.A09(-1862561095, 0);
        try {
            int i2 = this.A00;
            Integer numValueOf = Integer.valueOf(i2);
            Integer numValueOf2 = Integer.valueOf(i);
            int iA03 = Fv8.A03(r21, C6569NMr.A03(r21, this, 144), new Object[]{numValueOf, numValueOf2});
            r21.A09(-1862561094, 0);
            Integer numValueOf3 = Integer.valueOf(iA03);
            Path path = (Path) NMB.A00(r21, new Object[]{numValueOf3}, iA03, 10);
            r21.A07();
            r21.A09(-1862561093, 0);
            float fA01 = Fv8.A01(r21, C1617L7k.A04(r21, 24), new Object[]{numValueOf2});
            r21.A09(-1862561092, 0);
            1Jx r13 = Fv9.A0L(r21, new NMI(iA03, 13, r21, this), new Object[]{this.A04, numValueOf3, this.A02, Boolean.valueOf(this.A06), this.A01, this.A05, this.A03});
            r21.A09(-1862561091, 0);
            1Jx r5 = (1Jx) 2Gp.A00(r21, new SXb(r21, fA01, 2), new Object[]{Float.valueOf(fA01)});
            20X r6 = Fv3.A0R(r21);
            long jA04 = Fv3.A04(i2);
            1Rt r9 = 20Y.A0R(2QL.A06(20Y.A0D(Fv4.A0S(r6, jA04), this.A09)), this.A0E);
            float f = this.A0A;
            if (f != 1.0f) {
                r9 = 20Y.A0E(r9, f);
            }
            1PX r0 = this.A0C;
            if (r0 != null) {
                r9 = 5H5.A05(r0, r9);
            } else {
                float f2 = this.A07;
                if (f2 != 0.0f) {
                    r9 = 2QL.A0D(r9, Fv7.A0w(f2));
                }
            }
            1PX r1 = this.A0B;
            if (r1 != null) {
                r9 = 5H5.A00(r1, r9);
            }
            1PX r2 = this.A0D;
            if (r2 != null) {
                r9 = 5H5.A06(r2, r9);
            }
            float f3 = this.A08;
            if (f3 != 0.0f) {
                r9 = 2QL.A0C(r9, Fv7.A0w(f3));
            }
            ArrayList arrayListA0z = 001.A0z();
            Fv6.A1a(new Qr9(path, r13, (ComponentTree) null, (3bF) null, 2QL.A06(Fv4.A0S(r6, jA04)), (RWr) null, false), r5, arrayListA0z);
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
