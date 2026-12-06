package X;

import android.graphics.Typeface;
import android.graphics.drawable.LayerDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LsK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3392LsK extends 1NX {
    public int A00;
    public emx A01;
    public Integer A02;
    public Integer A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    public static final LayerDrawable A03(C3392LsK c3392LsK, 2Gk r6, Integer num) throws 0Up {
        C4850Mch c4850Mch;
        1js r0;
        int iIntValue;
        int iIntValue2;
        int iIntValue3 = c3392LsK.A03.intValue();
        if (iIntValue3 != 0) {
            if (iIntValue3 != 1) {
                throw 18k.A1A();
            }
            if (!c3392LsK.A05) {
                c4850Mch = c3392LsK.A01.A0O;
                r0 = 1js.A0e;
            } else if (num == null || !((iIntValue2 = num.intValue()) == 2 || iIntValue2 == 0)) {
                c4850Mch = c3392LsK.A01.A0O;
                r0 = 1js.A1y;
            } else {
                c4850Mch = c3392LsK.A01.A0O;
                r0 = 1js.A25;
            }
        } else if (!c3392LsK.A05) {
            c4850Mch = c3392LsK.A01.A0O;
            r0 = 1js.A0e;
        } else if (num == null || !((iIntValue = num.intValue()) == 2 || iIntValue == 0)) {
            c4850Mch = c3392LsK.A01.A0O;
            r0 = 1js.A1R;
        } else {
            c4850Mch = c3392LsK.A01.A0O;
            r0 = 1js.A1X;
        }
        return C5329MmZ.A00(null, AbstractC1601L6u.A03(r6.A0D, 1, 2J6.A09()), C4850Mch.A00(c4850Mch, r0), 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:22:0x00dd  */
    public 1Jx render(2Gk r34) throws 0Up {
        int iA00;
        Integer num;
        csz.A0q(r34, 0);
        boolean z = this.A06;
        String strA0I = 2ZT.A0I(r34, (!z || (num = this.A02) == null) ? this.A00 : num.intValue());
        20X r2 = 1Rt.A02;
        1Rt r1 = 20Y.A0W(C6610NOh.A00(r2, this, 47), C6616NOn.A02(r34, this, 4));
        long jA09 = 2J6.A09();
        1Rt r23 = Fv7.A0Z(20Y.A02(A03(this, r34, null), 2H1.A0V(r1, 1S9.A06(jA09))), strA0I);
        ArrayList arrayListA0z = 001.A0z();
        2JS r8 = 2JS.A04;
        1Rt r12 = 2QL.A0R(r2, r8);
        2JR r18 = 2JR.A03;
        1S9 r13 = 1S9.A06(jA09);
        ArrayList arrayListA0z2 = 001.A0z();
        if (z) {
            emx emxVar = this.A01;
            long jA0G = 2J6.A0G();
            csz.A0q(emxVar, 0);
            C2658LgU c2658LgU = new C2658LgU();
            c2658LgU.A01 = emxVar;
            c2658LgU.A00 = jA0G;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2658LgU);
        }
        C4850Mch c4850Mch = this.A01.A0O;
        1PS r0 = r34.A0D;
        Typeface typefaceA0N = AbstractC1602L6v.A0N(r0.A0B, 4MF.A01(r0), MEL.BUTTON2);
        long jA05 = 2J6.A05();
        int iIntValue = this.A03.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            if (this.A05) {
                iA00 = C4850Mch.A00(c4850Mch, 1js.A26);
            } else {
                iA00 = C4850Mch.A00(c4850Mch, 1js.A0i);
            }
        } else if (this.A05) {
            iA00 = C4850Mch.A00(c4850Mch, 1js.A1Y);
        } else {
            iA00 = C4850Mch.A00(c4850Mch, 1js.A0i);
        }
        arrayListA0z2.add(8hY.A0F(typefaceA0N, r34, strA0I, iA00, jA05));
        arrayListA0z.add(new 2JV(r12, r13, (1S9) null, (1S9) null, (2JS) null, r8, r18, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
