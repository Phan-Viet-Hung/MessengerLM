package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lux, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3554Lux extends 1NX {
    public static final Set A09 = 18r.A0O(new Byte[]{(byte) 1, (byte) 2, (byte) 6, (byte) 16, (byte) 17});
    public final N5F A00;
    public final Function0 A01;
    public final boolean A02;
    public final 1Rt A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C3554Lux(1Rt r2, N5F n5f, Function0 function0, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        csz.A0n(n5f);
        this.A00 = n5f;
        this.A05 = z;
        this.A04 = true;
        this.A03 = r2;
        this.A06 = z2;
        this.A02 = z3;
        this.A01 = function0;
        this.A08 = z4;
        this.A07 = z5;
    }

    public 1Jx render(2Gk r48) {
        boolean z;
        csz.A0q(r48, 0);
        r48.A09(228493194, 0);
        try {
            Boolean boolValueOf = Boolean.valueOf(this.A02);
            N5F n5f = this.A00;
            1Rt r10 = (1Rt) C6568NMq.A00(r48, this, new Object[]{boolValueOf, n5f}, 12);
            1Rt r8 = Fv3.A0R(r48);
            1Rt r9 = AbstractC5346Mmq.A0H(r48, 20Y.A0b(r8, true), MGY.A0V, null);
            if (this.A08) {
                String str = n5f.A00;
                csz.A0q(str, 0);
                r9 = 2Jv.A07(r9, 39B.A01("\n", QJb.A1S(QJX.A11(str), 7)));
            }
            1Rt r2 = this.A03;
            boolean z2 = this.A07;
            if (z2) {
                r2 = null;
            }
            1Rt r37 = AbstractC1601L6u.A0V(r9, r2, r10);
            r48.A09(228493195, 0);
            List list = n5f.A02;
            List listA15 = Fv6.A15(r48, C6563NMl.A03(this, 152), new Object[]{list});
            1PS r5 = r48.A0D;
            if (1VG.A00(r5.A0B)) {
                z = true;
            } else {
                if (!(listA15 instanceof Collection) || !listA15.isEmpty()) {
                    Iterator it = listA15.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (001.A1V(it.next())) {
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            }
            ArrayList arrayListA0z = 001.A0z();
            2D0 r17 = new 2D0();
            1xf r11 = new 1xf();
            r11.element = true;
            C1697LAn c1697LAnA00 = AbstractC5254Mkg.A00(r48, new NNW(6, listA15, r17, r11, this, list, !z2));
            MGV mgv = MGV.A0M;
            MGY mgy = MGY.A0X;
            1Rt r18 = null;
            if (z2) {
                r18 = r2;
            }
            5dD r3 = 1VA.A04;
            5dD r16 = null;
            if (z) {
                r16 = r3;
            }
            arrayListA0z.add(new C3489Ltt(null, r16, r18, 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, c1697LAnA00, null, null, null, null, null, 0, 0, 0, false, false, false, z2));
            AP2 ap2A01 = new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            if (this.A04) {
                ap2A01 = AP1.A01(r48, (this.A06 ? 2H1.A00(r8) : r8).A00(z ? 2QL.A0S(r8, 2Zs.A03) : null), C6612NOj.A03(ap2A01, 114), AbstractC1600L6t.A0D());
            }
            if (!this.A05) {
                return ap2A01;
            }
            if (z2) {
                1Rt r12 = 20Y.A0c(2H1.A00(r8), true);
                ArrayList arrayListA0z2 = 001.A0z();
                1Rt r14 = 2H1.A00(r8);
                C6612NOj c6612NOjA03 = C6612NOj.A03(ap2A01, 113);
                long jA07 = ANS.A07();
                arrayListA0z2.add(AbstractC5327MmX.A04(r48, r14, c6612NOjA03, jA07, jA07));
                return new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            long jA08 = ANS.A07();
            6C6 r13 = 8et.A0U;
            04s r4 = r5.A03.A01;
            XTE xte = r4.A06;
            boolean z3 = r4.A0O;
            boolean z4 = r4.A0g;
            Integer num = 0Rv.A00;
            8ek r6 = Fv3.A0b(r5);
            8ek.A00(ap2A01, r6);
            return new 8er(r13, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r8, (2rI) null, (5pK) null, 9Pv.A0A(r5, xte, AbstractC1601L6u.A03(r5, 1, jA08), z3, z4), r6.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
        } catch (Throwable th) {
            r48.A07();
            throw th;
        }
    }
}
