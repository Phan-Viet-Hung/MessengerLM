package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LvH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3574LvH extends 1NX {
    public FbUserSession A00;
    public 1PX A01;
    public 1PX A02;
    public 5nA A03;
    public EnumC4065MAk A04;
    public hVi A05;
    public 5OT A06;
    public 66S A07;
    public List A08;
    public Function1 A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    private final 2JV A03(65P r31, List list, boolean z) {
        float f;
        1Rt r18;
        boolean z2;
        hVi hvi = this.A05;
        if (hvi.A0u) {
            f = 44.0f;
        } else {
            boolean z3 = hvi.A0s;
            f = 36.0f;
            if (z3) {
                f = 40.0f;
            }
        }
        long jA03 = Fv3.A03(f);
        1PX r3 = this.A01;
        1Rt r11 = r3 != null ? 5H5.A00(r3, 1Rt.A02) : null;
        2JS r15 = 2JS.A04;
        2JR r10 = 2JR.A03;
        20X r9 = 1Rt.A02;
        1Rt r8 = 4bK.A02(r31.BMg(), r9, "qs_reply_aux_emoji");
        if (z) {
            r8 = r8.A00(this.A04 != null ? C2517LdS.A07 : 2Jv.A01(20Y.A0b(20Y.A0E(20Y.A0C(2QL.A0B(2QL.A06(r9), 1S9.A06(9221401712017801216L)), 0.0f), 0.0f), false)));
        }
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            02y r0 = 18k.A1B(it);
            String str = (String) r0.first;
            Drawable drawable = (Drawable) r0.second;
            1Rt r13 = Fv4.A0X(Fv4.A0S(r9, jA03), r31, str, 2132036032);
            boolean z4 = this.A0A;
            if (z4) {
                r13 = r13.A00(2Jv.A01(r9));
            }
            if (this.A0B) {
                if (!z) {
                    z2 = z4 ? false : true;
                }
                r18 = 20Y.A0X(r13, new NOZ(str, this, 9), z2).A00(r11);
            } else {
                r18 = 20Y.A0B(20Y.A0C(20Y.A0f(20Y.A0e(r13, false), false), 0.5f));
            }
            ArrayList arrayListA0z2 = 001.A0z();
            Fv4.A0v(drawable, Fv8.A0P(r9, 26.0f), arrayListA0z2);
            arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, r10, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return Fv5.A0e(r8, r15, r10, arrayListA0z);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    private final C3627Lw9 A04(boolean z, boolean z2) {
        boolean z3;
        FbUserSession fbUserSession = this.A00;
        5OT r6 = this.A06;
        66S r7 = this.A07;
        5nA r3 = this.A03;
        hVi hvi = this.A05;
        1PX r2 = this.A02;
        boolean z4 = this.A0D;
        boolean z5 = this.A0B;
        if (r6.A03) {
            z3 = this.A0C ? false : true;
        }
        return new C3627Lw9(fbUserSession, r2, r3, null, hvi, r6, r7, null, z4, z5, z, z2, z3);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d5  */
    public 1Jx render(2Gk r23) {
        2mN r1;
        boolean z;
        csz.A0q(r23, 0);
        r23.A09(755372767, 0);
        try {
            boolean z2 = this.A05.A0u;
            if (z2) {
                61W[] r0 = {2ae.A05, 2ae.A00};
                r1 = 1QY.A07("qs_reply_aux_emoji");
                r1.A07((61W[]) Arrays.copyOf(r0, 2));
                r1.A03(RPt.A00);
            } else {
                2mH r13 = 1QY.A04;
                2mN r12 = 1QY.A05(r13, "qs_reply_aux_emoji");
                61W r11 = 2ae.A05;
                float fA01 = Fv6.A01(r12, r11);
                r12.A02(fA01);
                5lx r9 = 1QY.A02;
                r12.A03(r9);
                2mN r7 = 1QY.A05(r13, "qs_reply_aux_emoji");
                61W r5 = 2ae.A00;
                AbstractC1604L6x.A0v(r9, r7, r5, fA01);
                2mN r2 = 1QY.A05(r13, "qs_reply_aux_send");
                AbstractC1604L6x.A0v(r9, r2, r11, fA01);
                2mN r3 = 1QY.A05(r13, "qs_reply_aux_send");
                AbstractC1604L6x.A0v(r9, r3, r5, fA01);
                r1 = 1QY.A01(new 2mN[]{r12, r7, r2, r3});
            }
            2mc.A00(r23, r1);
            r23.A07();
            19I r8 = 19H.A00(98844);
            r23.A09(755372768, 0);
            List list = this.A08;
            boolean z3 = true;
            List listA15 = Fv6.A15(r23, C6569NMr.A03(r8, this, 156), new Object[]{list});
            boolean zA0q = 002.A0q(listA15.size(), list.size());
            EnumC4065MAk enumC4065MAk = this.A04;
            if (enumC4065MAk != null) {
                if (zA0q) {
                    return A03(r23, listA15, enumC4065MAk != EnumC4065MAk.ICONS);
                }
                return AbstractC1600L6t.A0P();
            }
            if ((!this.A06.A03 || this.A0C) && zA0q) {
                z3 = false;
            }
            if (!z2) {
                if (!z3) {
                    return A03(r23, listA15, false);
                }
                2JS r16 = 2JS.A04;
                2JR r17 = 2JR.A03;
                1Rt r14 = 4bK.A02(r23.A0D, 1Rt.A02, "qs_reply_aux_send");
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(A04(false, false));
                return new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r16, r17, (5tT) null, (String) null, arrayListA0z, false);
            }
            2JS r18 = 2JS.A04;
            1Rt r15 = 4HX.A0L(1Rt.A02, this.A05.A0Z);
            ArrayList arrayListA0z2 = 001.A0z();
            boolean z4 = !z3;
            if (!z3) {
                z = this.A0C ? false : true;
            }
            arrayListA0z2.add(A04(z4, z));
            if (zA0q) {
                arrayListA0z2.add(A03(r23, listA15, z3 || this.A0C));
            }
            return new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r23.A07();
            throw th;
        }
    }
}
