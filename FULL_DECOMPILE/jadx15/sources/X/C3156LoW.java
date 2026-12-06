package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3156LoW extends 1NX {
    public float A00;
    public int A01;
    public 1Rt A02;
    public 1Rt A03;
    public C4731Maj A04;
    public String A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public fum A09;
    public Yod A0A;
    public Yod A0B;
    public boolean A0C;

    /* JADX WARN: Code duplicated, block: B:28:0x0115  */
    public 1Jx render(2Gk r27) {
        boolean z;
        1S9 r8;
        iDD c3155LoV;
        csz.A0q(r27, 0);
        r27.A09(-1880293606, 0);
        try {
            C5304Mm0 c5304Mm0 = (C5304Mm0) C6567NMp.A06(r27, new Object[]{"autoplayCoordinator"}, 82);
            r27.A07();
            r27.A09(-1880293605, 0);
            List listA13 = Fv7.A13(r27, C1618L7l.A04(this, 46), new Object[]{this.A0A});
            r27.A09(-1880293604, 0);
            C1664L9f c1664L9fA03 = C1664L9f.A03(listA13, this, 152);
            Object[] objArr = 1OA.A00;
            2Vu r1 = 2Vk.A01(r27, c1664L9fA03, objArr);
            r27.A07();
            r27.A09(-1880293603, 0);
            2Vu r15 = ANR.A0U(r27, C1618L7l.A04(this, 45), objArr);
            r27.A09(-1880293602, 0);
            2Vu r17 = ANR.A0U(r27, C1664L9f.A03(listA13, this, 153), objArr);
            r27.A09(-1880293601, 0);
            int i = this.A01;
            2Vw.A00(r27, new C6554NMc(18, r1, r15, this, r17, listA13), new Object[]{Integer.valueOf(i), listA13});
            M4J m4j = (M4J) Fv4.A0i(r27, r1);
            if (m4j == null) {
                return AbstractC1600L6t.A0P();
            }
            C4799Mbq c4799Mbq = m4j.A00;
            1Rt r16 = 2QR.A04(this.A03, C1612L7f.A03(this, 77));
            ArrayList arrayListA0z = 001.A0z();
            Yod yod = this.A0B;
            String str = this.A05;
            1Rt r3 = this.A02;
            fum fumVar = this.A09;
            C4731Maj c4731Maj = this.A04;
            arrayListA0z.add(new C3376Ls4(r3, c4731Maj, str, fumVar, yod, i));
            MEK mek = c4799Mbq.A00;
            if (mek == MEK.Loading) {
                r8 = null;
                c3155LoV = new iDD(2QL.A0Q(Fv3.A0T(), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null));
            } else {
                float f = this.A00;
                M4J m4j2 = (M4J) r1.getValue();
                if (!"RECENTS_SECTION_ID".equals(m4j2 != null ? m4j2.A00.A02 : null)) {
                    z = c4799Mbq.A03;
                }
                M4J m4j3 = (M4J) r1.getValue();
                Yod yod2 = m4j3 != null ? m4j3.A01 : huj.A01;
                boolean z2 = this.A0C;
                r8 = null;
                1Rt r4 = 2QL.A0Q(Fv3.A0T(), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                Function1 function1 = this.A07;
                Function1 function2 = this.A08;
                C1664L9f c1664L9fA04 = C1664L9f.A03(c4799Mbq, this, 151);
                csz.A0k(function1);
                c3155LoV = new C3155LoV();
                c3155LoV.A00 = f;
                c3155LoV.A05 = mek;
                c3155LoV.A0C = z;
                c3155LoV.A0A = yod2;
                c3155LoV.A0B = z2;
                c3155LoV.A06 = str;
                c3155LoV.A02 = r4;
                c3155LoV.A08 = function1;
                c3155LoV.A01 = i;
                c3155LoV.A04 = c4731Maj;
                c3155LoV.A07 = c1664L9fA04;
                c3155LoV.A03 = c5304Mm0;
                c3155LoV.A09 = function2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            arrayListA0z.add(c3155LoV);
            return new 2IP(r16, r8, r8, r8, r8, r8, r8, r8, arrayListA0z, false);
        } catch (Throwable th) {
            r27.A07();
            throw th;
        }
    }
}
