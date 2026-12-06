package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6548NLw extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final boolean A0A;
    public final boolean A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6548NLw(4MF r2, 1kA r3, C3622Lw3 c3622Lw3, 2Gk r5, 2Vu r6, 9A6 r7, 9A6 r8, 9A6 r9, fum fumVar, float f, int i, boolean z, boolean z2) {
        super(0);
        this.$t = i;
        this.A01 = r7;
        this.A09 = c3622Lw3;
        if (i != 0) {
            this.A00 = f;
            this.A06 = r2;
            this.A07 = r5;
        } else {
            this.A07 = r5;
            this.A00 = f;
            this.A06 = r2;
        }
        this.A0A = z;
        this.A04 = r8;
        this.A08 = r9;
        this.A03 = r6;
        this.A02 = r3;
        this.A0B = z2;
        this.A05 = fumVar;
    }

    public final Object invoke() {
        Object obj;
        Object obj2;
        int i = this.$t;
        20X r1 = 1Rt.A02;
        1Rt r55 = 20Y.A02((Drawable) this.A01, r1);
        ArrayList arrayListA0z = 001.A0z();
        if (i == 0) {
            2Gk r11 = (2Gk) this.A07;
            1Rt r2 = Fv6.A0J(r1, this.A00);
            4MF r13 = (4MF) this.A06;
            1Rt r9 = 2H1.A0F(r2, AbstractC1603L6w.A0W(r13, 69D.A1E));
            C3622Lw3 c3622Lw3 = (C3622Lw3) this.A09;
            boolean z = this.A0A;
            9A6 r7 = (9A6) this.A04;
            9A6 r6 = (9A6) this.A08;
            arrayListA0z.add(AP1.A02(r11, r9, new C6594NNr(r13, (1kA) this.A02, c3622Lw3, (2Vu) this.A03, r7, r6, (fum) this.A05, z, this.A0B), AbstractC1600L6t.A0D()));
            return new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        1Rt r3 = Fv6.A0J(r1, this.A00);
        4MF r10 = (4MF) this.A06;
        1Rt r24 = 2H1.A0F(r3, AbstractC1603L6w.A0W(r10, 69D.A1E));
        69D r4 = 69D.A0e;
        long jA0G = AbstractC1602L6v.A0G(r10, r4);
        long jA0G2 = AbstractC1602L6v.A0G(r10, 69D.A1D);
        long jA0G3 = AbstractC1602L6v.A0G(r10, r4);
        2Gk r5 = (2Gk) this.A07;
        8ej r20 = 8ei.A00(r5, (1S9) null, 1S9.A06(jA0G2), 1S9.A06(jA0G), 1S9.A06(jA0G3));
        long jA07 = ANS.A07();
        6C6 r19 = 8et.A0U;
        1PS r8 = r5.A0D;
        04s r12 = r8.A03.A01;
        XTE xte = r12.A06;
        boolean z2 = r12.A0O;
        boolean z3 = r12.A0g;
        Integer num = 0Rv.A00;
        8ek r14 = Fv3.A0b(r8);
        if (this.A0A && (obj = this.A04) != null && (obj2 = this.A08) != null) {
            C3622Lw3 c3622Lw4 = (C3622Lw3) this.A09;
            8ek.A05(r14, ((LI3) c3622Lw4.A00).A01, NOH.A00, new YV7(0, r10, c3622Lw4, this.A02, obj2, obj, this.A05, this.A03, this.A0B));
        }
        arrayListA0z.add(new 8er(r19, r20, (5yA) null, (9S6) null, (2Cj) null, r24, (2rI) null, (5pK) null, 9Pv.A06(r8, xte, AbstractC1601L6u.A03(r8, 1, jA07), z2, z3), r14.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
        return new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
