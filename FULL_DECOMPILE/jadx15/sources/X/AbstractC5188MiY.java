package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.MiY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5188MiY {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[PHI: r10
      0x0081: PHI (r10v2 boolean) = (r10v1 boolean), (r10v4 boolean) binds: [B:23:0x007d, B:17:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public static final 2JV A00(1Jx r23, AbstractC4252MIb abstractC4252MIb, Integer num) throws 0Up {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable laj;
        boolean z6;
        boolean z7;
        boolean z8;
        if (abstractC4252MIb instanceof M3P) {
            if (num != 0Rv.A00) {
                z6 = num == 0Rv.A0N;
            }
            z2 = num == 0Rv.A01 || num == 0Rv.A0N;
            M3P m3p = (M3P) abstractC4252MIb;
            float f = m3p.A00;
            float f2 = m3p.A01;
            int i = m3p.A03;
            int i2 = m3p.A02;
            if (z6) {
                z7 = true;
                if (z2) {
                    laj = new LAK(f, f2, 0.0f, 0.0f, i, i2, z7, z7);
                } else {
                    z8 = false;
                    laj = new LAK(f, f2, 0.0f, 0.0f, i, i2, z7, z8);
                }
            } else {
                z7 = false;
                if (z2) {
                    z8 = true;
                    laj = new LAK(f, f2, 0.0f, 0.0f, i, i2, z7, z8);
                } else {
                    laj = new LAK(f, f2, 0.0f, 0.0f, i, i2, z7, z7);
                }
            }
        } else {
            if (!(abstractC4252MIb instanceof M3O)) {
                throw 18k.A1A();
            }
            if (num != 0Rv.A00) {
                z = num == 0Rv.A0N;
            }
            z2 = num == 0Rv.A01 || num == 0Rv.A0N;
            M3O m3o = (M3O) abstractC4252MIb;
            float f3 = m3o.A01;
            int i3 = m3o.A02;
            float f4 = m3o.A00;
            if (z) {
                if (z2) {
                    z5 = true;
                    laj = new LAJ(f3, f4, i3, z5, z5);
                } else {
                    z3 = false;
                    z4 = true;
                    laj = new LAJ(f3, f4, i3, z4, z3);
                }
            } else if (z2) {
                z3 = true;
                z4 = false;
                laj = new LAJ(f3, f4, i3, z4, z3);
            } else {
                z5 = false;
                laj = new LAJ(f3, f4, i3, z5, z5);
            }
        }
        20X r2 = 1Rt.A02;
        1Rt r15 = 2H1.A0U(r2, Fv5.A0r());
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new 2JV(20Y.A02(laj, 2QL.A0Q(r2, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, ANS.A0v(r23), false));
        return new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final AbstractC4252MIb A01(2Gk r2, MAR mar) {
        r2.A09(-27365584, 0);
        try {
            return ((C4361MMn) 2Gp.A00(r2, C1664L9f.A03(mar, r2, 117), new Object[]{mar})).A00;
        } finally {
            r2.A07();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (X.QJb.A0c(((X.C6030Mze) r1).A00) == 1) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void A02(X.8ek r12, X.AbstractC4252MIb r13, kotlin.jvm.functions.Function1 r14) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC5188MiY.A02(X.8ek, X.MIb, kotlin.jvm.functions.Function1):void");
    }
}
