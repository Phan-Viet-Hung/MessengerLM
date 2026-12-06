package X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.Lrl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3357Lrl extends 1NX {
    public static final CallerContext A05 = CallerContext.A0A("CutoutStyleComponent");
    public FbUserSession A00;
    public 1Rt A01;
    public ZxI A02;
    public MigColorScheme A03;
    public boolean A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r24) throws 0Up {
        int i;
        csz.A0q(r24, 0);
        r24.A09(-1287258194, 0);
        try {
            MigColorScheme migColorScheme = this.A03;
            8w1 r13 = (8w1) C6569NMr.A02(r24, this, new Object[]{migColorScheme}, 117);
            r24.A07();
            r24.A09(-1287258193, 0);
            ZxI zxI = this.A02;
            int iA03 = Fv8.A03(r24, C6569NMr.A03(r24, this, 116), new Object[]{zxI});
            r24.A09(-1287258192, 0);
            float fA01 = Fv8.A01(r24, C1629L7w.A03(this, 141), new Object[]{zxI});
            2Qr r4 = new 2Qr(2Qp.A0i);
            1PS r9 = r24.A0D;
            Resources resourcesA04 = r9.A04();
            Fv3.A1M(r4, resourcesA04.getDimension(2132410395));
            r4.A06(r13);
            2Qp r7 = Fv3.A0I(r4);
            2JS r16 = 2JS.A04;
            1Rt r0 = this.A01;
            1Rz r6 = Fv3.A0a();
            8f2 r5 = 8f0.A05(r9);
            r5.A24(zxI.A00);
            r5.A28(A05);
            r5.A1Z(2J8.A02, fA01);
            boolean z = this.A04;
            1Oi r1 = null;
            if (z) {
                r1 = MR9.A00(r24, new C5073MgV(Fv4.A0d((int) resourcesA04.getDimension(2132410376)), Integer.valueOf(migColorScheme.DYZ())), AbstractC1600L6t.A0Z((int) resourcesA04.getDimension(2132410395)));
            }
            r5.A1H(r1);
            r5.A1D(r13);
            r5.A26(r7);
            r5.A18(iA03);
            r5.A0z(iA03);
            r5.A0B();
            r6.A00(r5.A00);
            2Qm r2 = 2Qk.A04(r9, 0);
            int iOrdinal = zxI.A01.ordinal();
            if (iOrdinal == 1) {
                i = 2132030274;
            } else if (iOrdinal == 0) {
                i = 2132030275;
            } else {
                if (iOrdinal != 3 && iOrdinal != 2) {
                    throw 18k.A1A();
                }
                i = 2132030276;
            }
            r2.A2T(resourcesA04.getText(i));
            r2.A2D();
            r2.A0o(ANR.A01(2QH.A05));
            r2.A2Q(z ? 2QF.A0B : 2QF.A07);
            r2.A2S(migColorScheme);
            Fv5.A1W(r6, r2);
            return new 2IP(r0, (1S9) null, (1S9) null, (2JS) null, r16, (2JR) null, (5tT) null, (String) null, r6.A00, false);
        } catch (Throwable th) {
            r24.A07();
            throw th;
        }
    }
}
