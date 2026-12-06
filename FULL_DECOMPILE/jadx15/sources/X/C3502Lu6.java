package X;

import android.text.Layout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.facepile.FDSFacepile;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lu6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3502Lu6 extends 1NX {
    public static final CallerContext A02 = CallerContext.A0A("FbMuseHsdpFacepileBackground");
    public C2427Lbo A00 = null;
    public boolean A01 = false;

    public C3502Lu6() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[PHI: r6
      0x0052: PHI (r6v7 java.util.List) = (r6v0 java.util.List), (r6v8 java.util.List) binds: [B:15:0x0050, B:13:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[PHI: r6
      0x0063: PHI (r6v1 java.util.List) = (r6v0 java.util.List), (r6v7 java.util.List), (r6v7 java.util.List) binds: [B:15:0x0050, B:17:0x0054, B:19:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r57) {
        List list;
        CharSequence charSequenceA0I;
        Integer num;
        csz.A0q(r57, 0);
        r57.A09(71362254, 0);
        try {
            1js r1 = 1js.A2N;
            1PS r8 = r57.A0D;
            int iA04 = AbstractC5343Mmn.A04(r1, r8, r57);
            r57.A09(71362255, 0);
            long jA0B = AbstractC5343Mmn.A0B(69D.A1Q, r8, r57);
            r57.A09(71362256, 0);
            long jA0B2 = AbstractC5343Mmn.A0B(69D.A0X, r8, r57);
            r57.A09(71362257, 0);
            MKK mkk = (MKK) C1664L9f.A02(r57, this, new Object[]{this.A00}, 80);
            r57.A07();
            if (mkk == null || (list = mkk.A01) == null) {
                list = QJa.A00;
                if (mkk != null) {
                    charSequenceA0I = mkk.A00;
                    if (charSequenceA0I != null || QJX.A19(charSequenceA0I)) {
                        charSequenceA0I = 2ZT.A0I(r57, 2132026578);
                    }
                } else {
                    charSequenceA0I = 2ZT.A0I(r57, 2132026578);
                }
            } else {
                charSequenceA0I = mkk.A00;
                if (charSequenceA0I != null) {
                    charSequenceA0I = 2ZT.A0I(r57, 2132026578);
                } else {
                    charSequenceA0I = 2ZT.A0I(r57, 2132026578);
                }
            }
            r57.A09(71362258, 0);
            C5072MgU c5072MgU = (C5072MgU) L7G.A01(r57, charSequenceA0I, new Object[]{charSequenceA0I}, 41);
            r57.A07();
            r57.A09(71362259, 0);
            boolean z = this.A01;
            NQL nql = (NQL) L7G.A01(r57, this, new Object[]{Boolean.valueOf(z)}, 42);
            1Rt r3 = Fv3.A0R(r57);
            1Rt r11 = 2H1.A08(r3, 100.0f);
            long jA0M = 2J6.A0M();
            1Rt r44 = Fv8.A0W(r11, jA0M, jA0B);
            ArrayList arrayListA0z = 001.A0z();
            if (list.isEmpty()) {
                Integer num2 = 0Rv.A0C;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                MBF mbf = MBF.ON_SURFACE;
                num = 0Rv.A00;
                arrayListA0z.add(new LHX(alignment, null, null, null, null, c5072MgU, null, null, mbf, null, null, null, num2, num, false, true));
            } else {
                Integer num3 = 0Rv.A0N;
                int size = list.size();
                int size2 = list.size();
                CallerContext callerContext = A02;
                Integer num4 = 0Rv.A01;
                C5072MgU c5072MgU2 = null;
                if (z) {
                    c5072MgU2 = c5072MgU;
                }
                num = 0Rv.A00;
                FDSFacepile fDSFacepileA03 = FDSFacepile.A03(callerContext, null, nql, null, c5072MgU2, num3, num4, num, num, list, size, size2);
                if (z) {
                    arrayListA0z.add(fDSFacepileA03);
                } else {
                    2JS r37 = 2JS.A04;
                    1S9 r33 = 1S9.A06(jA0B2);
                    1Rt r32 = 2H1.A08(r3, 100.0f);
                    ArrayList arrayListA0w = 18l.A0w(fDSFacepileA03);
                    Float fA0d = 7Bs.A0d();
                    1Rt r46 = 2QL.A0Q(r3, Fv8.A0o(), fA0d, fA0d, (Float) null);
                    ArrayList arrayListA0z2 = 001.A0z();
                    arrayListA0z2.add(new LHX(Layout.Alignment.ALIGN_NORMAL, null, 1js.A2C, null, null, c5072MgU, null, null, MBF.ON_SURFACE, null, null, null, 0Rv.A0C, num, false, true));
                    arrayListA0w.add(new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    arrayListA0z.add(new 2JV(r32, r33, (1S9) null, (1S9) null, (2JS) null, r37, (2JR) null, (5tT) null, (String) null, arrayListA0w, false));
                }
            }
            2IP r2 = new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            1Rt r19 = Fv5.A0Q(r3, 100.0f).A00(z ? r3 : 20Y.A0G(r3, iA04));
            ArrayList arrayListA0z3 = 001.A0z();
            if (z) {
                1Rt r9 = Fv6.A0O(2H1.A08(r3, 100.0f), jA0M);
                ArrayList arrayListA0z4 = 001.A0z();
                C1818LGk c1818LGk = new C1818LGk(r8);
                c1818LGk.A01 = ME3.A02;
                c1818LGk.A00 = MD5.A03;
                c1818LGk.A03 = num;
                c1818LGk.A04 = 002.A0n(c1818LGk.A04 ? 1 : 0);
                c1818LGk.A0V(Fv4.A0Y(r2, ((LH3) c1818LGk).A02));
                c1818LGk.A01 = ME3.A05;
                c1818LGk.A02 = null;
                C1818LGk c1818LGkA0P = c1818LGk.A0P(charSequenceA0I);
                c1818LGkA0P.A00 = MD5.A02;
                LH3.A09(A02, c1818LGkA0P, arrayListA0z4);
                arrayListA0z3.add(new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            } else {
                arrayListA0z3.add(r2);
            }
            return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        } catch (Throwable th) {
            r57.A07();
            throw th;
        }
    }
}
