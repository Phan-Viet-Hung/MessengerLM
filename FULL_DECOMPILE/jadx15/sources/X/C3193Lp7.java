package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lp7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3193Lp7 extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public Drawable A0C;
    public TextUtils.TruncateAt A0D;
    public CallerContext A0E;
    public Fqo A0F;
    public 1Rt A0G;
    public MCS A0H;
    public C4744Maw A0I;
    public InterfaceC6731NSz A0J;
    public Float A0K;
    public Integer A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public boolean A0P;
    public boolean A0Q;

    public 1Jx render(2Gk r50) {
        csz.A0q(r50, 0);
        InterfaceC6731NSz interfaceC6731NSz = (InterfaceC6731NSz) AbstractC1601L6u.A0y(r50, AbstractC4595MVu.A00);
        if (interfaceC6731NSz == null) {
            interfaceC6731NSz = this.A0J;
        }
        float f = this.A00;
        long j = this.A08;
        int i = this.A02;
        int i2 = this.A01;
        String str = this.A0M;
        int i3 = this.A03;
        int i4 = this.A04;
        CallerContext callerContext = this.A0E;
        Fqo fqo = this.A0F;
        String str2 = this.A0N;
        Drawable drawable = this.A0C;
        C4744Maw c4744Maw = this.A0I;
        20X r16 = 1Rt.A02;
        csz.A0h(str);
        csz.A0k(callerContext);
        C3473Ltd c3473Ltd = new C3473Ltd();
        c3473Ltd.A00 = f;
        c3473Ltd.A05 = j;
        c3473Ltd.A02 = i;
        c3473Ltd.A01 = i2;
        c3473Ltd.A0C = str;
        c3473Ltd.A03 = i3;
        c3473Ltd.A04 = i4;
        c3473Ltd.A07 = callerContext;
        c3473Ltd.A08 = fqo;
        c3473Ltd.A0D = str2;
        c3473Ltd.A06 = drawable;
        c3473Ltd.A0A = c4744Maw;
        c3473Ltd.A09 = r16;
        c3473Ltd.A0B = interfaceC6731NSz;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2JS r31 = 2JS.A04;
        Float fA0d = 7Bs.A0d();
        1Rt r37 = 2QL.A0Q(r16, (1S9) null, fA0d, fA0d, (Float) null).A00(this.A0G);
        ArrayList arrayListA0z = 001.A0z();
        boolean z = this.A0Q;
        if (z) {
            arrayListA0z.add(c3473Ltd);
        }
        Float f2 = this.A0K;
        2JR r44 = f2 == null ? 2JR.A03 : 2JR.A08;
        1Rt r39 = 2H1.A0I(AbstractC1601L6u.A0T(2QL.A0Q(r16, Fv8.A0o(), fA0d, fA0d, (Float) null), this.A00), Fv7.A0x(z ? 8 : 0));
        ArrayList arrayListA0z2 = 001.A0z();
        ArrayList arrayListA0z3 = 001.A0z();
        if (this.A0P) {
            arrayListA0z3.add(interfaceC6731NSz != null ? interfaceC6731NSz.Dr8(new C5136Mhb(MWB.A00, null, Integer.valueOf(this.A07), 110, 0L)) : new C3462LtS(null, r16, null, 2QN.A04, null, MGR.A06, null, "✓ ", Integer.valueOf(this.A07), 0Rv.A00, Integer.MAX_VALUE, true));
        }
        arrayListA0z3.add(new C3428Lsu(this.A0D, 2QL.A0Q(r16, (1S9) null, fA0d, fA0d, (Float) null), null, this.A0H, this.A0J, this.A0O, this.A0L, this.A05, true));
        arrayListA0z2.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r31, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            int i5 = this.A06;
            long j2 = this.A0A;
            long j3 = this.A09;
            long j4 = this.A0B;
            1Rt r1 = ANS.A0P(r16, 2J6.A07());
            C3006Lm6 c3006Lm6 = new C3006Lm6();
            c3006Lm6.A00 = fFloatValue;
            c3006Lm6.A01 = i5;
            c3006Lm6.A03 = j2;
            c3006Lm6.A02 = j3;
            c3006Lm6.A04 = j4;
            c3006Lm6.A05 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3006Lm6);
        }
        arrayListA0z.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r44, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r31, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
