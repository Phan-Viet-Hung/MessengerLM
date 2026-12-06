package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3246Lpy extends 1NX {
    public final C5341Mml A00;
    public final InterfaceC6716NSk A01;

    public C3246Lpy(C5341Mml c5341Mml, InterfaceC6716NSk interfaceC6716NSk) {
        csz.A0n(c5341Mml);
        csz.A0o(interfaceC6716NSk);
        this.A00 = c5341Mml;
        this.A01 = interfaceC6716NSk;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:61:0x016a  */
    public 1Jx render(2Gk r79) throws 0S4 {
        1Rt r6;
        1Rt r5;
        boolean z;
        int i;
        QJa qJaA02;
        Gad c3064Ln2;
        CharSequence charSequence;
        1PS r24 = Fv3.A0N(r79);
        if (r24.A0L(7HR.class) == null) {
            throw 001.A0P();
        }
        C5341Mml c5341Mml = this.A00;
        C5161Mi0 c5161Mi0 = c5341Mml.A07;
        7HS r4 = 7HS.A1Y;
        r79.A09(298416678, 0);
        boolean z2 = true;
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r79, C6570NMs.A00(r4, r79, 166), new Object[]{r4});
            r79.A09(298416679, 0);
            Fuk fuk = c5341Mml.A0I;
            Fuk fuk2 = fuk;
            if (fuk == null) {
                fuk2 = AbstractC4577MVc.A00;
            }
            CharSequence charSequence2 = (CharSequence) 4a9.A01(r79, fuk2);
            r79.A07();
            if (charSequence2 == null) {
                charSequence2 = c5341Mml.A0D;
            }
            boolean z3 = (fuk == null && ((charSequence = c5341Mml.A0D) == null || charSequence.length() == 0)) ? false : true;
            MGW mgw = c5341Mml.A0B;
            if (mgw == null) {
                mgw = !z3 ? MGW.A04 : MGW.A05;
            }
            long jA08 = AbstractC5346Mmq.A08(r79, mgw);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(c5341Mml.A0J ? AbstractC5346Mmq.A03(r79, MGX.A02) : 0.0d);
            boolean z4 = c5341Mml.A0R;
            if (z4) {
                r6 = 1Rt.A02;
                r5 = r6;
            } else {
                r5 = 1Rt.A02;
                r6 = 2H1.A09(r5, jA08);
            }
            1Rt r13 = 2H1.A02(r5);
            Float fA0i = ANR.A0i();
            1Rt r22 = AbstractC1601L6u.A0V(ANS.A0P(2QL.A0Q(r13, (1S9) null, (Float) null, fA0i, (Float) null), jDoubleToRawLongBits), c5341Mml.A03, r6);
            MGY mgy = c5341Mml.A09;
            Gad c3064Ln3 = null;
            if (mgy != null) {
                20Y.A0G(r22, AbstractC5346Mmq.A06(r79, mgy, null));
            }
            if (c5161Mi0 == null || !c5341Mml.A0K) {
                z2 = false;
            } else if (c5161Mi0.A08 == 0Rv.A00) {
                7HS r2 = c5161Mi0.A01;
                String strA0I = 2ZT.A0I(r79, c5161Mi0.A00);
                int iA06 = AbstractC5346Mmq.A06(r79, c5161Mi0.A03, null);
                MGY mgy2 = c5161Mi0.A02;
                Integer numA0N = mgy2 != null ? AbstractC5346Mmq.A0N(r79, mgy2, null) : null;
                int iA00 = (int) AbstractC5346Mmq.A00(r79, MGT.A0R);
                MGW mgw2 = c5161Mi0.A04;
                MGW mgw3 = mgw2;
                if (mgw2 == null) {
                    mgw3 = MGW.A1C;
                }
                1Rt r3 = AbstractC5346Mmq.A0I(r79, r5, mgw3);
                if (mgw2 == null) {
                    mgw2 = MGW.A1C;
                }
                1Rt r14 = AbstractC5346Mmq.A0J(r79, r3, mgw2);
                long jA0E = z3 ? 2J6.A0E() : ANS.A07();
                1Rt r7 = 2H1.A0n(r14, AbstractC5346Mmq.A0K(r79, MGX.A1K), 1S9.A06(jA0E), 1S9.A06(jA0E));
                MGX mgx = c5161Mi0.A05;
                c3064Ln3 = new Gad(Fv6.A0X(r7, mgx != null ? AbstractC5346Mmq.A09(r79, mgx) : AbstractC5346Mmq.A09(r79, MGX.A1L)), r2, numA0N, Integer.valueOf(iA06), strA0I, C6615NOm.A04(c5161Mi0, this, 105), iA00, 1, true);
            } else {
                CharSequence charSequence3 = c5161Mi0.A07;
                if (charSequence3 != null) {
                    Integer num = 0Rv.A01;
                    MGY mgy3 = MGY.A1b;
                    C6570NMs c6570NMsA00 = C6570NMs.A00(c5161Mi0, this, 165);
                    c3064Ln3 = new C3064Ln2();
                    c3064Ln3.A03 = charSequence3;
                    c3064Ln3.A04 = num;
                    c3064Ln3.A06 = true;
                    c3064Ln3.A05 = c6570NMsA00;
                    c3064Ln3.A02 = mgy3;
                    c3064Ln3.A01 = null;
                    c3064Ln3.A00 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            2JS r53 = 2JS.A04;
            1S9 r8 = c5341Mml.A04;
            ArrayList arrayListA0v = ANS.A0v(c3064Ln3);
            Float fA0d = 7Bs.A0d();
            arrayListA0v.add(new 2JV(2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            boolean z5 = c5341Mml.A0P;
            int i2 = z2 ? 16 : 12;
            if (charSequence2 != null) {
                z = QJX.A19(charSequence2);
            }
            1Rt r59 = ((z2 && (c5341Mml.A08 instanceof M9J)) ? 2H1.A0I(r5, AbstractC5346Mmq.A0K(r79, MGX.A1M)) : r5).A00(!z4 ? 2H1.A0C(2QL.A06(r5), 2J6.A0H()) : r5).A00(2H1.A0U(2H1.A02(r5), Fv7.A0x(i2)));
            boolean z6 = c5341Mml.A08 instanceof M9J;
            2JR r65 = z6 ? 2JR.A06 : 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            boolean z7 = c5341Mml.A0M;
            if (z7 && !c5341Mml.A0N) {
                AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_CROP, Fv6.A0Q(AbstractC1602L6v.A0b(r5), 2J6.A08()), arrayListA0z);
            }
            2JS r71 = z6 ? 2JS.A07 : r53;
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r9 = 20Y.A0f(2Jv.A0A(2QL.A0Q(r5, (1S9) null, fA0d, fA0i, (Float) null), true), true);
            Function0 function0 = c5341Mml.A0G;
            1Rt r48 = r9.A00(function0 != null ? Fv3.A0U(C6612NOj.A00(r5, function0, 98)) : null);
            ArrayList arrayListA0z3 = 001.A0z();
            if (z7 && !z && c5341Mml.A0N) {
                AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_CROP, Fv6.A0Q(AbstractC1602L6v.A0b(r5), 2J6.A08()), arrayListA0z3);
            }
            if (c5341Mml.A0O) {
                CharSequence charSequence4 = c5341Mml.A0E;
                arrayListA0z3.add(new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, c5341Mml.A0A, c5341Mml.A0C, c5341Mml.A0Q ? GqK.A00 : new C4035M9g(2J6.A06(), c5341Mml.A00), charSequence4, null, null, null, null, null, 0, 0, 0, false, false, 001.A1W(c5341Mml.A05, MEJ.ForceDarkMode), false));
            }
            if (z5) {
                i = 4;
                AbstractC1601L6u.A1R(Fv6.A0V(Fv4.A0S(r5, 2J6.A0I()), 2J6.A07()), 7HS.A2P, AbstractC5346Mmq.A0N(r79, MGY.A3h, null), arrayListA0z3);
            } else {
                i = 4;
            }
            7HS r10 = c5341Mml.A06;
            if (r10 != null) {
                AbstractC1601L6u.A1R(2H1.A0I(Fv4.A0S(r5, 2J6.A0G()), Fv6.A0u(i)), r10, AbstractC5346Mmq.A0N(r79, c5341Mml.A0A, null), arrayListA0z3);
            }
            arrayListA0z2.add(new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r53, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            if (!z) {
                arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A07, c5341Mml.A0Q ? GqK.A00 : C4035M9g.A00(2J6.A0d(i)), charSequence2, null, null, null, null, null, 0, 0, 0, false, false, 001.A1W(c5341Mml.A05, MEJ.ForceDarkMode), false));
            }
            arrayListA0z.add(new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r71, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            arrayListA0v.add(new 2JV(r59, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r53, r65, (5tT) null, (String) null, arrayListA0z, false));
            C5110MhA c5110MhAA00 = C5110MhA.A00("metaai_bottomsheet_header_action_button");
            List list = c5341Mml.A0F;
            int size = list.size();
            ArrayList<1Jx> arrayListA02 = 39B.A02(list);
            Iterator it = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    qJaA02 = 39B.A02(arrayListA02);
                    for (1Jx r11 : arrayListA02) {
                        1Pz r12 = c5110MhAA00.A00;
                        csz.A0q(r11, 0);
                        r11.mHandle = r12;
                        qJaA02.add(r11);
                    }
                    break;
                }
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C4838McU c4838McU = (C4838McU) next;
                float fA03 = i3 == size + (-1) ? AbstractC5346Mmq.A03(r79, c4838McU.A06) : 0.0f;
                if (c4838McU.A09 != 0Rv.A00) {
                    CharSequence charSequence5 = c4838McU.A08;
                    if (charSequence5 == null) {
                        qJaA02 = QJa.A00;
                        break;
                    }
                    Integer num2 = 0Rv.A01;
                    MGY mgy4 = c4838McU.A02;
                    MGY mgy5 = c4838McU.A01;
                    boolean z8 = c4838McU.A0C;
                    1Rt r15 = new 1Rt((1Rt) null, (1Rx) null).A00(20Y.A0R(r5, "metaai_bottomsheet_header_action_button")).A00(2H1.A0M(r5, Fv7.A0w(fA03)));
                    C6571NMt c6571NMt = new C6571NMt(r24, c4838McU, c5110MhAA00, 138);
                    c3064Ln2 = new C3064Ln2();
                    c3064Ln2.A03 = charSequence5;
                    c3064Ln2.A04 = num2;
                    c3064Ln2.A06 = z8;
                    c3064Ln2.A05 = c6571NMt;
                    c3064Ln2.A02 = mgy4;
                    c3064Ln2.A01 = mgy5;
                    c3064Ln2.A00 = r15;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(c3064Ln2);
                    i3 = i4;
                } else {
                    7HS r16 = c4838McU.A00;
                    if (r16 == null) {
                        qJaA02 = QJa.A00;
                        break;
                    }
                    MGY mgy6 = c4838McU.A03;
                    String str = c4838McU.A0A;
                    int iA07 = AbstractC5346Mmq.A06(r79, mgy6, null);
                    MGY mgy7 = c4838McU.A01;
                    Integer numA0N2 = mgy7 != null ? AbstractC5346Mmq.A0N(r79, mgy7, null) : null;
                    int iA01 = (int) AbstractC5346Mmq.A00(r79, c4838McU.A04);
                    boolean z9 = c4838McU.A0C;
                    1Rt r17 = 2H1.A0x(Fv8.A0S(r5, 42), 1S9.A05(8.0f), (1S9) null, (1S9) null, (1S9) null, (1S9) null, Fv7.A0w(fA03 + 8.0f), (1S9) null);
                    MGX mgx2 = c4838McU.A05;
                    c3064Ln2 = new Gad(20Y.A0R(Fv6.A0Q(r17, mgx2 != null ? AbstractC5346Mmq.A09(r79, mgx2) : ANS.A07()), "metaai_bottomsheet_header_action_button"), r16, numA0N2, Integer.valueOf(iA07), str, new C6605NOc(11, c5110MhAA00, c4838McU, r24), iA01, 1, z9);
                    arrayListA02.add(c3064Ln2);
                    i3 = i4;
                }
            }
            Iterator it2 = qJaA02.iterator();
            while (it2.hasNext()) {
                Fv7.A1Y(arrayListA0v, it2);
            }
            1NX r1 = c5341Mml.A02;
            if (r1 != null) {
                arrayListA0v.add(r1);
            }
            return new 2JV(r22, r8, (1S9) null, (1S9) null, (2JS) null, r53, (2JR) null, (5tT) null, (String) null, arrayListA0v, false);
        } catch (Throwable th) {
            r79.A07();
            throw th;
        }
    }
}
