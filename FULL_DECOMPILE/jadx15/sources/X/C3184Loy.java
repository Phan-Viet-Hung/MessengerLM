package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Loy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3184Loy extends 1NX {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public 1PX A05;
    public 1Rt A06;
    public C4731Maj A07;
    public C1739LCk A08;
    public String A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public fum A0E;
    public fum A0F;
    public fum A0G;
    public Yod A0H;
    public Yod A0I;

    public 1Jx render(2Gk r60) {
        csz.A0q(r60, 0);
        r60.A09(-315536244, 0);
        try {
            62i r22 = (62i) C6567NMp.A06(r60, new Object[0], 90);
            r60.A07();
            r60.A09(-315536243, 0);
            Yod yod = this.A0H;
            java.util.Map map = (java.util.Map) C1618L7l.A01(r60, this, new Object[]{yod}, 59);
            20X r1 = Fv3.A0R(r60);
            1Rt r37 = Fv5.A0T(2QL.A07(2H1.A0G(r1, Fv6.A0u(8)), this.A01), 100.0f);
            r60.A09(-315536242, 0);
            Drawable drawableA06 = Fv6.A06(r60, C1618L7l.A04(r60, 60), new Object[0]);
            r60.A09(-315536241, 0);
            C6567NMp c6567NMpA08 = C6567NMp.A08(88);
            Object[] objArr = 1OA.A00;
            2Vu r5 = Fv5.A0I(r60, c6567NMpA08, objArr);
            r60.A09(-315536240, 0);
            2Vu r25 = 2Vk.A01(r60, C1618L7l.A04(this, 58), objArr);
            r60.A07();
            r60.A09(-315536239, 0);
            2Vu r20 = C6567NMp.A05(r60, objArr, 89);
            r60.A09(-315536238, 0);
            2Vu r26 = C6567NMp.A05(r60, objArr, 87);
            r60.A09(-315536236, 0);
            2Vw.A00(r60, L7M.A00(r5, this, r60, r22, 43), new Object[]{this.A09, Integer.valueOf(this.A02), r5.getValue(), yod});
            r60.A07();
            r60.A09(-315536235, 0);
            2Vw.A00(r60, new C6560NMi(r5, r25, r26, r20, r22, this), new Object[]{Integer.valueOf(this.A04)});
            r60.A07();
            float f = AbstractC1601L6u.A0E().heightPixels * 0.75f;
            r60.A09(-1191688893, 0);
            LEN len = new LEN(C6567NMp.A02(r60, 91), r5, r20, r25, this, f);
            r60.A09(-1191688892, 0);
            Function1 function1A02 = C1612L7f.A02(r60, this, 84);
            1Rt r7 = this.A06;
            ArrayList arrayListA0z = 001.A0z();
            1Rt r28 = 2QL.A0Q(2H1.A08(r1, 100.0f), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            C1618L7l c1618L7lA04 = C1618L7l.A04(r5, 57);
            long jA07 = ANS.A07();
            6C6 r23 = 8et.A0U;
            1PS r11 = r60.A0D;
            04s r6 = r11.A03.A01;
            boolean z = r6.A0O;
            XTE xte = r6.A06;
            boolean z2 = r6.A0g;
            Integer num = 0Rv.A00;
            C5727MuZ c5727MuZ = new C5727MuZ(r11);
            C1739LCk c1739LCk = this.A08;
            int i = this.A03;
            Function1 function1 = this.A0B;
            fum fumVar = this.A0E;
            Function1 function2 = this.A0C;
            Function1 function3 = this.A0A;
            1Rt r13 = 4HX.A0L(2H1.A08(r1, 100.0f), (int) f);
            C4731Maj c4731Maj = this.A07;
            4HX.A0z(0, 1, c1739LCk, yod, function1);
            csz.A0q(fumVar, 4);
            csz.A0i(function2);
            csz.A0j(function3);
            csz.A0q(c4731Maj, 8);
            C3108Lnk c3108Lnk = new C3108Lnk();
            c3108Lnk.A03 = c1739LCk;
            c3108Lnk.A08 = yod;
            c3108Lnk.A00 = i;
            c3108Lnk.A05 = function1;
            c3108Lnk.A07 = fumVar;
            c3108Lnk.A06 = function2;
            c3108Lnk.A04 = function3;
            c3108Lnk.A01 = r13;
            c3108Lnk.A02 = c4731Maj;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C5727MuZ.A00(c3108Lnk, c5727MuZ, null, false, true);
            C5727MuZ.A00(new C3376Ls4(2H1.A0S(r1, Fv5.A0m()), c4731Maj, null, L81.A0K(r20, this, 45), this.A0I, Fv7.A04(r25)), c5727MuZ, null, false, true);
            C5727MuZ.A01(c5727MuZ, C5742Muo.A00, null, yod, L82.A01(96), new NP2(0, drawableA06, r37, this, map, function1A02));
            arrayListA0z.add(new 8er(r23, (6CF) null, (5yA) null, len, (2Cj) null, r28, (2rI) null, (5pK) null, 9Pv.A01(r11, xte, AbstractC1601L6u.A03(r11, 1, jA07), z, z2), c5727MuZ.A01, r22, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, c1618L7lA04, (1X4) null, (1X4) null, true, true, false, true, false));
            return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r60.A07();
            throw th;
        }
    }
}
