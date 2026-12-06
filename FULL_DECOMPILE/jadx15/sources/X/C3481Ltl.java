package X;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ltl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3481Ltl extends 1NX {
    public static final List A0F;
    public static final List A0G;
    public static final List A0H;
    public FbUserSession A00;
    public InterfaceC6655NQa A01;
    public InterfaceC6655NQa A02;
    public MigColorScheme A03;
    public VuZ A04;
    public VuZ A05;
    public String A06;
    public Function0 A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public fum A0B;
    public fum A0C;
    public boolean A0D;
    public boolean A0E;

    static {
        List listAsList = Arrays.asList(4HW.A0l(), 4, 5, AbstractC1600L6t.A0v(), 18l.A0X(), 1);
        A0H = listAsList;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : listAsList) {
            int iA00 = 001.A00(obj);
            if (iA00 >= 0 && iA00 < eY0.A00.size()) {
                arrayListA0z.add(obj);
            }
        }
        1L5 r0 = 3Bc.A0J(eY0.A00);
        List list = A0H;
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj2 : r0) {
            if (!list.contains(Integer.valueOf(001.A00(obj2)))) {
                arrayListA0z2.add(obj2);
            }
        }
        ArrayList arrayListA1D = QJb.A1D(arrayListA0z2, arrayListA0z);
        A0G = arrayListA1D;
        A0F = QJb.A18(arrayListA1D, 4);
    }

    public 1Jx render(2Gk r101) {
        csz.A0q(r101, 0);
        r101.A09(393010740, 0);
        try {
            C1629L7w c1629L7wA03 = C1629L7w.A03(this, 120);
            Object[] objArr = 1OA.A00;
            2Vu r7 = Fv5.A0I(r101, c1629L7wA03, objArr);
            r101.A09(393010741, 0);
            2Vu r26 = ANR.A0U(r101, C1629L7w.A03(this, 119), objArr);
            r101.A09(393010742, 0);
            1Pz r24 = (1Pz) L75.A02(r101, new Object[0], 28);
            r101.A07();
            r101.A09(393010743, 0);
            Handler handler = (Handler) L75.A02(r101, new Object[0], 27);
            r101.A07();
            r101.A09(393010744, 0);
            2Vw.A00(r101, C6571NMt.A02(r24, handler, r101, 34), new Object[]{handler, r24});
            r101.A07();
            r101.A09(393010745, 0);
            MigColorScheme migColorScheme = this.A03;
            1PS r2 = r101.A0D;
            Drawable drawableA07 = Fv6.A07(r101, C6569NMr.A03(r101, this, 107), new Object[]{migColorScheme, Float.valueOf(18m.A00(r2.A0B))});
            r101.A09(393010746, 0);
            Function1 function1A02 = C6614NOl.A02(r101, r26, 117);
            r101.A09(393010747, 0);
            Function1 function1A03 = C6614NOl.A02(r101, function1A02, 118);
            r101.A09(393010748, 0);
            62i r20 = AbstractC1601L6u.A0b(r101);
            r101.A09(393010749, 0);
            Function1 function1A01 = C6616NOn.A01(r101, r20, this, 66);
            r101.A09(-701568869, 0);
            Function1 function1A04 = C6616NOn.A01(r101, function1A02, this, 68);
            r101.A09(-701568868, 0);
            Function1 function1A05 = C6616NOn.A01(r101, function1A02, this, 67);
            r101.A09(-701568867, 0);
            Function1 function1A06 = C6614NOl.A02(r101, this, 116);
            r101.A09(-701568866, 0);
            Function1 function1A0r = Fv4.A0r(r101, L89.A00(r26, this, r7, 36));
            r101.A09(-701568865, 0);
            Function1 function1A07 = C6616NOn.A01(r101, r26, this, 65);
            r101.A09(-701568864, 0);
            2LP r19 = new 2LP((1PS) null, (Function0) null, C6614NOl.A02(r101, r7, 119));
            20X r6 = 1Rt.A02;
            1Rt r4 = Fv6.A0Y(2H1.A09(r6, 2J6.A0C()), Fv5.A0n(), 2J6.A0J());
            long jA0G = 2J6.A0G();
            1Rt r79 = 20Y.A02(drawableA07, Fv6.A0O(r4, jA0G));
            r101.A09(-701568863, 0);
            LEK lek = (LEK) C1629L7w.A01(r101, this, new Object[]{this.A0C}, 121);
            r101.A07();
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r90 = Fv5.A0X(2QL.A0Q(r6, (1S9) null, fValueOf, (Float) null, (Float) null), migColorScheme);
            ArrayList arrayListA0z = 001.A0z();
            boolean z = !Fv7.A1b(r7);
            2LP r13 = new 2LP((1PS) null, (Function0) null, function1A06);
            2LP r14 = new 2LP((1PS) null, (Function0) null, function1A0r);
            2JS r73 = 2JS.A04;
            1Rt r68 = Fv6.A0O(2H1.A09(r6, 2J6.A0D()), jA0G);
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r101, 2132025844);
            MigColorScheme migColorScheme2 = this.A03;
            long jA0d = 2J6.A0d(80);
            1Rt r60 = 2H1.A0E(r6, jA0d);
            8fq r61 = 8fq.A02;
            arrayListA0z2.add(new Tix(r13, r60, r61, migColorScheme2, strA0I, (CharSequence) null, true));
            String strA0I2 = 2ZT.A0I(r101, 2132025849);
            20V r41 = 20V.A0C;
            2QF r39 = 2QF.A0B;
            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2QL.A0Q(r6, (1S9) null, fValueOf, fValueOf, (Float) null), 2Qs.A02, 2QN.A04, r39, (5Dq) null, r41, migColorScheme2, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z2.add(new Tix(r14, 2H1.A0E(r6, jA0d), r61, migColorScheme2, 2ZT.A0I(r101, 2132025845), (CharSequence) null, z));
            arrayListA0z.add(new 2JV(r68, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r73, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            1Rt r32 = Fv9.A0N(2QL.A0Q(r6, (1S9) null, fValueOf, fValueOf, (Float) null), jA0G);
            long jA07 = ANS.A07();
            6C6 r27 = 8et.A0U;
            04s r5 = r2.A03.A01;
            XTE xte = r5.A06;
            boolean z2 = r5.A0O;
            boolean z3 = r5.A0g;
            Integer num = 0Rv.A00;
            8ek r8 = Fv3.A0b(r2);
            ArrayList arrayListA0z3 = 001.A0z();
            Object value = r26.getValue();
            2LP r15 = new 2LP((1PS) null, (Function0) null, function1A07);
            2JR r40 = 2JR.A03;
            long jA0d2 = 2J6.A0d(28);
            1Rt r34 = ANS.A0P(r6, jA0d2);
            ArrayList arrayListA0z4 = 001.A0z();
            boolean zAreEqual = csz.areEqual(value, this.A01);
            arrayListA0z4.add(new 2IM(Fv8.A0S(r6, 100), (2JS) null, (2JR) null, new NOR(2, r15, this, value, !csz.areEqual(value, C5768MvE.A00) && (!zAreEqual || this.A0E), !zAreEqual)));
            ArrayList arrayListA10 = Fv5.A10(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r40, (5tT) null, (String) null, arrayListA0z4, false), arrayListA0z3);
            arrayListA10.add(new Tji(this.A00, r19, (5nA) null, (5nA) null, (5nA) null, r24, Fv4.A0V(2QL.A0Q(r6, (1S9) null, fValueOf, (Float) null, (Float) null), r8, 2132025853), 20V.A09, JDu.A03, U6w.A02, migColorScheme, "", this.A06, (List) null, 100, 1, 6, 0, true, false));
            arrayListA0z3.add(new 2JV(r79, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r73, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
            1Rt r35 = ANS.A0P(r6, jA0d2);
            ArrayList arrayListA0z5 = 001.A0z();
            if (this.A0D) {
                arrayListA0z5.add(new GWe(1i4.A44, r6, this.A03, 2ZT.A0I(r8, 2132025847), function1A05));
            }
            1i4 r93 = 1i4.A5H;
            String strA0I3 = 2ZT.A0I(r8, 2132025851);
            MigColorScheme migColorScheme3 = this.A03;
            arrayListA0z5.add(new GWe(r93, r6, migColorScheme3, strA0I3, function1A04));
            arrayListA0z5.add(new GWe(1i4.A2t, r6, migColorScheme3, 2ZT.A0I(r8, 2132025846), function1A01));
            arrayListA0z3.add(new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r40, (5tT) null, (String) null, arrayListA0z5, false));
            8ek.A02(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), r8, "controls");
            8ek.A06(r8, A0F, NPT.A01(6), new C6631NPc(2, this, r26, function1A03));
            arrayListA0z.add(new 8er(r27, (6CF) null, (5yA) null, lek, (2Cj) null, r32, (2rI) null, (5pK) null, 9Pv.A0A(r2, xte, AbstractC1601L6u.A03(r2, 1, jA07), z2, z3), r8.A01, r20, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            return new 2IP(r90, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r101.A07();
            throw th;
        }
    }
}
