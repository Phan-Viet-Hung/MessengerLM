package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPE extends Vuw implements fum {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPE(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i, long j) {
        super(2);
        this.$t = i;
        this.A07 = obj6;
        this.A06 = obj;
        this.A04 = obj5;
        this.A02 = obj4;
        this.A00 = j;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A05 = obj7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        1Rt r0;
        1Rt r1;
        int i = this.$t;
        2Gk r2 = (2Gk) obj;
        long j = ((2Zc) obj2).A00;
        csz.A0q(r2, 0);
        if (i != 0) {
            C3581LvO c3581LvO = (C3581LvO) this.A07;
            ImageAspectRatio imageAspectRatio = c3581LvO.A03;
            ImageAspectRatio imageAspectRatio2 = ImageAspectRatio.PORTRAIT;
            20X r7 = 1Rt.A02;
            1Rt r24 = 2H1.A08(imageAspectRatio == imageAspectRatio2 ? 2H1.A03(r7, 100.0f) : 2QL.A07(r7, imageAspectRatio.value), 100.0f);
            if (c3581LvO.A03 == imageAspectRatio2) {
                2Vu r3 = (2Vu) this.A06;
                r3.A04(new KlH(j, 2));
                r1 = 2H1.A0A(r7, Fv5.A06(Fv7.A04(r3)));
            } else {
                r1 = 2QL.A05(r7);
            }
            1Rt r25 = 2H1.A0W(2H1.A08(r1, 100.0f), Fv5.A0t());
            1Rt r4 = c3581LvO.A01;
            Integer numA0v = AbstractC1600L6t.A0v();
            HqV hqV = new HqV(this.A01, 72);
            9S6 r5 = (9S6) this.A04;
            62i r6 = (62i) this.A02;
            1S9 r34 = 1S9.A06(this.A00);
            2Vu r8 = (2Vu) this.A03;
            Iterable iterable = (Iterable) this.A05;
            long jA07 = ANS.A07();
            1PS r9 = r2.A0D;
            04s r10 = r9.A03.A01;
            XTE xte = r10.A06;
            boolean z = r10.A0O;
            boolean z2 = r10.A0g;
            Integer num = 0Rv.A00;
            8ek r11 = Fv3.A0b(r9);
            8ek.A05(r11, iterable, new KlG(5), new NP8(1, j, r8, r24, r25, c3581LvO, 001.A1T(r8.getValue())));
            return new 8er((6C6) null, (6CF) null, (5yA) null, r5, (2Cj) null, r4, (2rI) null, (5pK) null, 9Pv.A05(r9, xte, 1, Integer.MAX_VALUE, Fv3.A02(r9, jA07), z, z2), r11.A01, r6, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, r34, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, numA0v, (Integer) null, (Integer) null, num, (List) null, (Function0) null, hqV, (1X4) null, (1X4) null, true, true, false, true, false);
        }
        C3580LvN c3580LvN = (C3580LvN) this.A07;
        ImageAspectRatio imageAspectRatio3 = c3580LvN.A02;
        ImageAspectRatio imageAspectRatio4 = ImageAspectRatio.PORTRAIT;
        20X r12 = 1Rt.A02;
        1Rt r26 = 2H1.A08(imageAspectRatio3 == imageAspectRatio4 ? 2H1.A03(r12, 100.0f) : 2QL.A07(r12, imageAspectRatio3.value), 100.0f);
        if (c3580LvN.A02 == imageAspectRatio4) {
            2Vu r13 = (2Vu) this.A06;
            r13.A04(new KlH(j, 1));
            r0 = 2H1.A0A(r12, Fv5.A06(Fv7.A04(r13)));
        } else {
            r0 = 2QL.A05(r12);
        }
        1Rt r27 = 2H1.A0W(2H1.A08(r0, 100.0f), Fv5.A0t());
        1Rt r14 = c3580LvN.A00;
        Integer numA0v2 = AbstractC1600L6t.A0v();
        HqV hqV2 = new HqV(this.A01, 71);
        9S6 r15 = (9S6) this.A04;
        62i r16 = (62i) this.A02;
        1S9 r35 = 1S9.A06(this.A00);
        2Vu r17 = (2Vu) this.A03;
        Iterable iterable2 = (Iterable) this.A05;
        long jA08 = ANS.A07();
        1PS r18 = r2.A0D;
        04s r19 = r18.A03.A01;
        XTE xte2 = r19.A06;
        boolean z3 = r19.A0O;
        boolean z4 = r19.A0g;
        Integer num2 = 0Rv.A00;
        8ek r20 = Fv3.A0b(r18);
        8ek.A05(r20, iterable2, new KlG(4), new NP8(0, j, r17, r26, r27, c3580LvN, 001.A1T(r17.getValue())));
        return new 8er((6C6) null, (6CF) null, (5yA) null, r15, (2Cj) null, r14, (2rI) null, (5pK) null, 9Pv.A05(r18, xte2, 1, Integer.MAX_VALUE, Fv3.A02(r18, jA08), z3, z4), r20.A01, r16, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, r35, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, numA0v2, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, hqV2, (1X4) null, (1X4) null, true, true, false, true, false);
    }
}
