package X;

import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3473Ltd extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public Drawable A06;
    public CallerContext A07;
    public Fqo A08;
    public 1Rt A09;
    public C4744Maw A0A;
    public InterfaceC6731NSz A0B;
    public String A0C;
    public String A0D;

    public static final 2IP A03(2Gk r25, C3473Ltd c3473Ltd, InterfaceC6731NSz interfaceC6731NSz) {
        1NX c3462LtS;
        2JS r22 = 2JS.A04;
        2JR r23 = 2JR.A03;
        20X r7 = 1Rt.A02;
        1Rt r2 = 2QL.A0Q(r7, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        float f = c3473Ltd.A00;
        1Rt r18 = 20Y.A02(AbstractC5187MiX.A01(r25, c3473Ltd.A03, Fv3.A03(f / 2.0f)), Fv7.A0X(r2, f));
        ArrayList arrayListA0z = 001.A0z();
        if (interfaceC6731NSz != null) {
            c3462LtS = new C3428Lsu(null, r7, null, MCS.TEXT_PRIMARY, interfaceC6731NSz, c3473Ltd.A0C, 0Rv.A02, Integer.MAX_VALUE, true);
        } else {
            String str = c3473Ltd.A0C;
            MGR mgr = MGR.A03;
            long jA0b = 2J6.A0b(10.0f);
            c3462LtS = new C3462LtS(null, r7, null, 2QN.A04, 1S9.A06(jA0b), mgr, null, str, Integer.valueOf(c3473Ltd.A04), 0Rv.A00, Integer.MAX_VALUE, true);
        }
        arrayListA0z.add(c3462LtS);
        return new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, r22, r23, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r25) {
        C3209LpN c3209LpNA01;
        C3332LrM c3332LrMA03;
        csz.A0q(r25, 0);
        InterfaceC6731NSz interfaceC6731NSz = (InterfaceC6731NSz) AbstractC1601L6u.A0y(r25, AbstractC4595MVu.A00);
        if (interfaceC6731NSz == null) {
            interfaceC6731NSz = this.A0B;
        }
        String str = this.A0D;
        if (str != null) {
            2Qp r0 = C3332LrM.A04;
            float f = this.A00;
            CallerContext callerContext = this.A07;
            2IP r1 = A03(r25, this, interfaceC6731NSz);
            csz.A0f(callerContext);
            c3332LrMA03 = new C3332LrM();
            c3332LrMA03.A03 = str;
            c3332LrMA03.A00 = f;
            c3332LrMA03.A01 = callerContext;
            c3332LrMA03.A02 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            Fqo fqo = this.A08;
            if (fqo != null) {
                8f2 r2 = Fv3.A0G(r25);
                r2.A27(fqo);
                r2.A26(MVO.A00);
                r2.A28(this.A07);
                float f2 = this.A00;
                r2.A0f(f2);
                r2.A0S(f2);
                r2.A0R(0.0f);
                c3332LrMA03 = Fv5.A0C(r2);
            } else {
                C4744Maw c4744Maw = this.A0A;
                if (c4744Maw == null && this.A06 == null) {
                    c3332LrMA03 = A03(r25, this, interfaceC6731NSz);
                } else {
                    2JS r18 = 2JS.A04;
                    2JR r19 = 2JR.A03;
                    20X r7 = 1Rt.A02;
                    1Rt r6 = 2QL.A0Q(r7, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                    float f3 = this.A00;
                    1Rt r14 = 20Y.A02(AbstractC5187MiX.A01(r25, this.A01, Fv3.A03(f3 / 2.0f)), Fv7.A0X(r6, f3));
                    ArrayList arrayListA0z = 001.A0z();
                    if (c4744Maw != null) {
                        c3209LpNA01 = C5136Mhb.A00(c4744Maw, 0Rv.A00, this.A02, this.A05);
                    } else {
                        Drawable drawable = this.A06;
                        if (drawable == null) {
                            throw 001.A0P();
                        }
                        c3209LpNA01 = 2ZU.A01(drawable, Fv4.A0S(r7, this.A05));
                    }
                    arrayListA0z.add(c3209LpNA01);
                    c3332LrMA03 = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z, false);
                }
            }
        }
        20X r5 = 1Rt.A02;
        return new 2IP(Fv7.A0X(2QL.A0Q(r5, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), this.A00).A00(r5).A00(this.A09), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3332LrMA03), false);
    }
}
