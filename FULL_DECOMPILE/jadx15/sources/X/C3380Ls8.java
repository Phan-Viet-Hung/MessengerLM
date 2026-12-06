package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ls8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3380Ls8 extends 1NX {
    public float A00;
    public C3246Lpy A01;
    public TaskViewModel A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;

    public static final C3489Ltt A03(String str) {
        MGV mgv = MGV.A03;
        MGY mgy = MGY.A2p;
        return new C3489Ltt(null, null, Fv6.A0M(1Rt.A02, 2J6.A0M()), 1QN.A07, null, 1RT.A03, mgy, mgv, C4035M9g.A00(2J6.A0S()), str, null, null, null, null, null, 0, 0, 0, false, false, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r63) throws 0S4, 0Up {
        8er r2;
        String strA0o;
        2IP r1;
        1PS r4 = Fv3.A0N(r63);
        6wt r3 = AbstractC1602L6v.A0x(r4);
        r63.A09(321753241, 0);
        try {
            C5308Mm6 c5308Mm6 = (C5308Mm6) 4a9.A01(r63, this.A02.A09);
            r63.A07();
            r63.A09(321753242, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r63, C6562NMk.A04(r63, 129), new Object[]{7HS.A1w});
            20X r5 = 1Rt.A02;
            long jA0G = 2J6.A0G();
            1Rt r52 = 2H1.A03(AbstractC1604L6x.A0L(2H1.A0H(r5, 1S9.A06(jA0G)), r3), this.A00);
            MUP mup = c5308Mm6.A05;
            if (mup instanceof C4033M9e) {
                List list = ((C4033M9e) mup).A00;
                ArrayList arrayListA0T = Dhq.A0T(list);
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    InterfaceC6718NSm interfaceC6718NSm = (InterfaceC6718NSm) obj;
                    if (interfaceC6718NSm instanceof N7B) {
                        long jA09 = 2J6.A09();
                        1Rt r20 = Fv6.A0W(r5, jA09);
                        ArrayList arrayListA0z = 001.A0z();
                        arrayListA0z.add(new C3432Lsy(AbstractC5321MmQ.A06(null, null, 1S9.A06(jA09), null, null, null, null), null, null, null, null, null, null, 0Rv.A00, i));
                        r1 = new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else if (interfaceC6718NSm instanceof N7A) {
                        r1 = A03(2ZT.A0I(r63, 2132029843));
                    } else if (interfaceC6718NSm instanceof N7C) {
                        r1 = A03(2ZT.A0I(r63, 2132029844));
                    } else {
                        if (!(interfaceC6718NSm instanceof N7D)) {
                            throw 18k.A1A();
                        }
                        N7D n7d = (N7D) interfaceC6718NSm;
                        int i3 = n7d.A00;
                        C4816Mc8 c4816Mc8 = n7d.A01;
                        boolean z = n7d.A02;
                        long j = C3531Lua.A07;
                        String str = c4816Mc8.A04;
                        MDQ mdq = c4816Mc8.A01;
                        if (mdq == MDQ.ONE_TIME) {
                            strA0o = iPi.A00.format(c4816Mc8.A05);
                            csz.A0a(strA0o);
                        } else {
                            strA0o = 0SF.A0o(2ZT.A0I(r63, mdq.displayNameRes), ", ", iPi.A01.format(c4816Mc8.A05));
                        }
                        r1 = AbstractC1600L6t.A0c(new C3531Lua(7HS.A0y, str, strA0o, C1655L8w.A01(56), true, z), 2H1.A0f(r5, 1S9.A06(jA0G), Fv6.A0u(10)), AbstractC1601L6u.A0m(), new Q4D(this, i3, 2, z), new NOK(this, i3, 16));
                    }
                    arrayListA0T.add(r1);
                    i = i2;
                }
                1Rt r22 = Fv6.A0L(2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), jA0G);
                long jA07 = ANS.A07();
                6C6 r17 = 8et.A0U;
                04s r6 = r4.A03.A01;
                XTE xte = r6.A06;
                boolean z2 = r6.A0O;
                boolean z3 = r6.A0g;
                Integer num = 0Rv.A00;
                8ek r7 = Fv3.A0b(r4);
                8ek.A05(r7, arrayListA0T, C6607NOe.A02(53), NPT.A01(41));
                r2 = new 8er(r17, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r22, (2rI) null, (5pK) null, 9Pv.A0A(r4, xte, AbstractC1601L6u.A03(r4, 1, jA07), z2, z3), r7.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
            } else if (mup instanceof C4034M9f) {
                1Rt r39 = 2QL.A04(2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null));
                2JR r44 = 2JR.A03;
                ArrayList arrayListA0z2 = 001.A0z();
                AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_INSIDE, 2QL.A04(Fv8.A0S(r5, 174)), arrayListA0z2);
                String strA0I = 2ZT.A0I(r63, 2132029848);
                MGV mgv = MGV.A0b;
                MGY mgy = MGY.A2d;
                1QN r21 = 1QN.A01;
                long jA0S = 2J6.A0S();
                C4035M9g c4035M9gA00 = C4035M9g.A00(jA0S);
                1RT r23 = 1RT.A03;
                arrayListA0z2.add(new C3489Ltt(null, null, null, r21, null, r23, mgy, mgv, c4035M9gA00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                String strA0I2 = 2ZT.A0I(r63, 2132029847);
                MGV mgv2 = MGV.A03;
                arrayListA0z2.add(new C3489Ltt(null, null, Fv6.A0O(Fv6.A0Y(r5, 1S9.A06(jA0G), jA0G), 2J6.A0J()), r21, null, r23, MGY.A2p, mgv2, C4035M9g.A00(jA0S), strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                String strA0I3 = 2ZT.A0I(r63, 2132029846);
                arrayListA0z2.add(new C3489Ltt(null, null, C6609NOg.A00(20Y.A0b(r5, true), this, 31), r21, null, r23, MGY.A1x, mgv2, C4035M9g.A00(jA0S), strA0I3, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                r2 = new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r44, (5tT) null, (String) null, arrayListA0z2, false);
            } else {
                r2 = new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            }
            ArrayList arrayListA0z3 = 001.A0z();
            C3246Lpy c3246Lpy = this.A01;
            if (c3246Lpy != null) {
                arrayListA0z3.add(c3246Lpy);
            }
            arrayListA0z3.add(r2);
            return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
