package X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3537Lug extends 1NX {
    public 1Rt A00;
    public C3246Lpy A01;
    public TaskViewModel A02;
    public Function1 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    private final 1Rt A03(65P r7, MGY mgy) {
        Float fA0i = ANR.A0i();
        20X r3 = 1Rt.A02;
        GradientDrawable gradientDrawableA09 = Fv7.A09();
        if (mgy != null) {
            AbstractC5346Mmq.A0O(gradientDrawableA09, r7, mgy);
        }
        gradientDrawableA09.setCornerRadius(r7.Fzs(AbstractC5346Mmq.A07(r7, MGT.A0k)));
        1Rt r4 = 20Y.A02(gradientDrawableA09, r3);
        long jA0d = 2J6.A0d(16);
        return 2H1.A0U(2QL.A0Q(2H1.A0f(r4, 1S9.A06(jA0d), 1S9.A06(jA0d)), (1S9) null, (Float) null, fA0i, (Float) null), Fv7.A0x(mgy == null ? 0 : 16));
    }

    private final 2JV A04(65P r42, Function0 function0, int i, boolean z) {
        7HS r1;
        long jA0A;
        boolean z2 = this.A02.A04.A0G;
        if (z2) {
            r1 = 7HS.A1j;
            jA0A = 2J6.A0J();
        } else {
            r1 = 7HS.A0t;
            jA0A = 2J6.A0A();
        }
        2JR r36 = 2JR.A08;
        20X r2 = 1Rt.A02;
        1Rt r30 = C6609NOg.A00(AbstractC5346Mmq.A0J(r42, r2, MGW.A2A), function0, 28);
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r42, i);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        MGV mgv = MGV.A0l;
        MGY mgy = MGY.A2d;
        arrayListA0z.add(new C3489Ltt(truncateAt, null, 2QL.A04(r2), 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (z) {
            AbstractC1601L6u.A1R(2QL.A04(2H1.A0M(Fv5.A0W(r2, jA0A), Fv5.A0l())), r1, AbstractC5346Mmq.A0N(r42, MGY.A2b, null), arrayListA0z);
        } else if (z2) {
            AbstractC1601L6u.A1R(2QL.A04(2H1.A0M(Fv5.A0W(r2, 2J6.A0J()), Fv5.A0l())), 7HS.A1k, AbstractC5346Mmq.A0N(r42, MGY.A2b, null), arrayListA0z);
        }
        return new 2JV(r30, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r36, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:42:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x030f  */
    /* JADX WARN: Code duplicated, block: B:48:0x03be  */
    public 1Jx render(2Gk r70) throws 0Up {
        Yoq yoq;
        C4816Mc8 c4816Mc8A00;
        boolean z;
        6wt r11 = AbstractC1602L6v.A0x(Fv3.A0N(r70));
        Integer num = 0Rv.A00;
        MEJ mej = MEJ.Default;
        mej.A00();
        Integer num2 = (Integer) 6wt.A00(r11).FZH(r11.A00);
        r70.A09(1900840858, 0);
        try {
            L9P l9pA00 = AbstractC4943MeD.A00(r70);
            r70.A09(1900840859, 0);
            2Vw.A00(r70, C6568NMq.A01(l9pA00, this, 64), new Object[]{Unit.INSTANCE});
            r70.A07();
            r70.A09(1900840860, 0);
            TaskViewModel taskViewModel = this.A02;
            C5308Mm6 c5308Mm6 = (C5308Mm6) 4a9.A01(r70, taskViewModel.A09);
            r70.A07();
            C4816Mc8 c4816Mc8 = c5308Mm6.A01;
            C5175MiF c5175MiF = taskViewModel.A04;
            boolean z2 = c5175MiF.A02 == MCN.FDD;
            if (csz.areEqual(c5308Mm6.A04, C4032M9d.A00)) {
                20X r1 = 1Rt.A02;
                Float fValueOf = Float.valueOf(1.0f);
                1Rt r4 = 2QL.A0Q(r1, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new C3291Lqh(Fv5.A0V(2QL.A0Q(r1, (1S9) null, fValueOf, (Float) null, (Float) null), 200), C6217N6v.A00, false));
                return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            boolean z3 = this.A06;
            1Rt r7 = 1Rt.A02;
            if (z3) {
                r7 = 2H1.A00(r7);
            }
            1Rt r8 = this.A00.A00(r7);
            Float fValueOf2 = Float.valueOf(1.0f);
            1Rt r59 = r8.A00(20Y.A0G(2H1.A0R(2QL.A0Q(r7, (1S9) null, fValueOf2, (Float) null, (Float) null), Fv5.A0o()), r11.AYS(MGY.A1t, mej.A00())));
            ArrayList arrayListA0z2 = 001.A0z();
            C3246Lpy c3246Lpy = this.A01;
            if (c3246Lpy != null) {
                arrayListA0z2.add(c3246Lpy);
            }
            MJH mjh = c5308Mm6.A03;
            if (mjh instanceof C4029M9a) {
                1Rt r12 = A03(r70, c5175MiF.A03.A03.A00);
                MGW mgw = MGW.A29;
                1Rt r20 = C6609NOg.A00(AbstractC1601L6u.A0T(r12, r11.FuR(mgw)), this, 29);
                2JR r25 = 2JR.A03;
                ArrayList arrayListA0z3 = 001.A0z();
                arrayListA0z3.add(new C3291Lqh(Fv6.A0J(r7, r11.FuR(mgw)), C6217N6v.A00, false));
                arrayListA0z2.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r25, (5tT) null, (String) null, arrayListA0z3, false));
            } else {
                String str = null;
                if ((mjh instanceof M9Z) && ((c4816Mc8 == null || c4816Mc8.A04.length() == 0) && !c5308Mm6.A08)) {
                    csz.A0t(mjh, "null cannot be cast to non-null type com.meta.metaai.task.core.viewmodel.PromptSummarizedContentState.Created");
                    str = ((M9Z) mjh).A00;
                }
                csz.A0q(l9pA00, 1);
                C2904LkS c2904LkS = new C2904LkS();
                c2904LkS.A02 = taskViewModel;
                c2904LkS.A00 = l9pA00;
                c2904LkS.A01 = c4816Mc8;
                c2904LkS.A03 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c2904LkS);
            }
            MGY mgy = c5175MiF.A03.A03.A00;
            1Rt r5 = A03(r70, mgy);
            C3033LmX c3033LmX = new C3033LmX();
            c3033LmX.A02 = taskViewModel;
            c3033LmX.A01 = c4816Mc8;
            c3033LmX.A03 = num2;
            c3033LmX.A00 = r5;
            c3033LmX.A05 = new SimpleDateFormat("HH:mm", Locale.getDefault());
            c3033LmX.A04 = new SimpleDateFormat("h:mm a", Locale.getDefault());
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3033LmX);
            boolean z4 = this.A05;
            if (!z4 && !taskViewModel.A0D() && !z2) {
                arrayListA0z2.add(new C3489Ltt(null, null, AbstractC1603L6w.A0M(r7, 2J6.A0K(), 2J6.A09()), 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A05, GqK.A00, 2ZT.A0I(r70, 2132029825), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            1Rt r10 = A03(r70, mgy);
            C2905LkT c2905LkT = new C2905LkT();
            c2905LkT.A02 = taskViewModel;
            c2905LkT.A00 = r10;
            c2905LkT.A01 = c4816Mc8;
            c2905LkT.A03 = num2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2905LkT);
            if (!z4) {
                if (taskViewModel.A0D()) {
                    String strA0I = 2ZT.A0I(r70, 2132029849);
                    MGV mgv = MGV.A03;
                    MGY mgy2 = MGY.A2p;
                    1QN r23 = 1QN.A07;
                    long jA0G = 2J6.A0G();
                    long jA0K = 2J6.A0K();
                    1Rt r22 = Fv6.A0Y(r7, 1S9.A06(jA0K), jA0G);
                    1RT r26 = 1RT.A03;
                    GqK gqK = GqK.A00;
                    arrayListA0z2.add(new C3489Ltt(null, null, r22, r23, null, r26, mgy2, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    1Rt r44 = A03(r70, mgy);
                    MB7 mb7 = c4816Mc8 != null ? c4816Mc8.A02 : MB7.ALL_CHAT_MEMBERS;
                    2JR r49 = 2JR.A03;
                    ArrayList arrayListA0z4 = 001.A0z();
                    arrayListA0z4.add(A04(r70, C6568NMq.A01(mb7, this, 61), 2132029850, 001.A1W(mb7, MB7.ONLY_YOU)));
                    if (this.A02.A04.A03.A03.A03) {
                        arrayListA0z4.add(new 2JV(2H1.A09(2H1.A02(AbstractC5346Mmq.A0H(r70, r7, MGY.A11, null)), Double.doubleToRawLongBits(0.5d)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    arrayListA0z4.add(A04(r70, C6568NMq.A01(mb7, this, 62), 2132029819, 001.A1W(mb7, MB7.ALL_CHAT_MEMBERS)));
                    arrayListA0z2.add(AbstractC1600L6t.A0c(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r49, (5tT) null, (String) null, arrayListA0z4, false), r7, AbstractC1601L6u.A0m(), C6607NOe.A02(51), null));
                    arrayListA0z2.add(new C3489Ltt(null, null, AbstractC1603L6w.A0M(r7, jA0K, 2J6.A09()), r23, null, r26, mgy2, MGV.A05, gqK, 2ZT.A0I(r70, 2132029824), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                }
                if (z2) {
                    1Rt r410 = 2QL.A0Q(2QL.A01(r7), (1S9) null, fValueOf2, ANR.A0i(), (Float) null);
                    2JR r54 = 2JR.A05;
                    ArrayList arrayListA0z5 = 001.A0z();
                    String strA0I2 = 2ZT.A0I(r70, 2132029842);
                    Integer num3 = 0Rv.A01;
                    yoq = taskViewModel.A07;
                    c4816Mc8A00 = C5308Mm6.A00(yoq);
                    if (c4816Mc8A00 == null) {
                        z = false;
                    } else {
                        MJG mjg = ((C5308Mm6) yoq.getValue()).A02;
                        csz.A0t(mjg, "null cannot be cast to non-null type com.meta.metaai.task.core.viewmodel.FDDTaskConfirmationState.Active");
                        z = !c4816Mc8A00.equals(((M9X) mjg).A00.DEL());
                    }
                    MGV mgv2 = MGV.A0H;
                    long jA0G2 = 2J6.A0G();
                    1Rt r32 = AbstractC5321MmQ.A05(1S9.A06(jA0G2), 1S9.A06(jA0G2), null);
                    C6562NMk c6562NMkA04 = C6562NMk.A04(this, 126);
                    Integer numA0w = AbstractC1600L6t.A0w();
                    arrayListA0z5.add(new C3485Ltp(r32, null, null, null, null, null, null, mgv2, strA0I2, num3, num, num3, numA0w, numA0w, c6562NMkA04, z, false));
                    arrayListA0z5.add(new C3485Ltp(AbstractC5321MmQ.A05(1S9.A06(jA0G2), 1S9.A06(2J6.A09()), null), null, null, MGY.A2j, MGY.A2l, null, null, mgv2, 2ZT.A0I(r70, 2132029830), num3, num, num3, numA0w, numA0w, C6562NMk.A04(this, 128), true, false));
                    arrayListA0z2.add(new 2IP(r410, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r54, (5tT) null, (String) null, arrayListA0z5, false));
                }
            } else if (z2) {
                1Rt r411 = 2QL.A0Q(2QL.A01(r7), (1S9) null, fValueOf2, ANR.A0i(), (Float) null);
                2JR r55 = 2JR.A05;
                ArrayList arrayListA0z6 = 001.A0z();
                String strA0I3 = 2ZT.A0I(r70, 2132029842);
                Integer num4 = 0Rv.A01;
                yoq = taskViewModel.A07;
                c4816Mc8A00 = C5308Mm6.A00(yoq);
                if (c4816Mc8A00 == null) {
                    z = false;
                } else {
                    MJG mjg2 = ((C5308Mm6) yoq.getValue()).A02;
                    csz.A0t(mjg2, "null cannot be cast to non-null type com.meta.metaai.task.core.viewmodel.FDDTaskConfirmationState.Active");
                    z = !c4816Mc8A00.equals(((M9X) mjg2).A00.DEL());
                }
                MGV mgv3 = MGV.A0H;
                long jA0G3 = 2J6.A0G();
                1Rt r33 = AbstractC5321MmQ.A05(1S9.A06(jA0G3), 1S9.A06(jA0G3), null);
                C6562NMk c6562NMkA05 = C6562NMk.A04(this, 126);
                Integer numA0w2 = AbstractC1600L6t.A0w();
                arrayListA0z6.add(new C3485Ltp(r33, null, null, null, null, null, null, mgv3, strA0I3, num4, num, num4, numA0w2, numA0w2, c6562NMkA05, z, false));
                arrayListA0z6.add(new C3485Ltp(AbstractC5321MmQ.A05(1S9.A06(jA0G3), 1S9.A06(2J6.A09()), null), null, null, MGY.A2j, MGY.A2l, null, null, mgv3, 2ZT.A0I(r70, 2132029830), num4, num, num4, numA0w2, numA0w2, C6562NMk.A04(this, 128), true, false));
                arrayListA0z2.add(new 2IP(r411, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r55, (5tT) null, (String) null, arrayListA0z6, false));
            } else {
                if (18k.A1Y(AbstractC1603L6w.A0T(taskViewModel.A01), 72340550779542042L)) {
                    1Rt r6 = A03(r70, mgy);
                    Integer num5 = c5308Mm6.A07;
                    1Rt r41 = AbstractC5346Mmq.A0J(r70, r6, MGW.A2A);
                    ArrayList arrayListA0z7 = 001.A0z();
                    arrayListA0z7.add(new C3489Ltt(null, null, 2QL.A04(r7), 1QN.A07, null, 1RT.A03, MGY.A02, MGV.A0l, GqK.A00, 2ZT.A0I(r70, 2132029865), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    arrayListA0z2.add(AbstractC1600L6t.A0c(new 2JV(r41, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false), r7, AbstractC1601L6u.A0m(), C6615NOm.A04(num5, this, 154), null));
                }
                1Rt r9 = A03(r70, mgy);
                Integer num6 = c5308Mm6.A07;
                1Rt r42 = AbstractC5346Mmq.A0J(r70, r9, MGW.A2A);
                ArrayList arrayListA0z8 = 001.A0z();
                arrayListA0z8.add(new C3489Ltt(null, null, 2QL.A04(r7), 1QN.A07, null, 1RT.A03, MGY.A1O, MGV.A0l, GqK.A00, 2ZT.A0I(r70, 2132029829), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                arrayListA0z2.add(AbstractC1600L6t.A0c(new 2JV(r42, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false), r7, AbstractC1601L6u.A0m(), C6615NOm.A04(num6, this, 153), null));
            }
            return new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r70.A07();
            throw th;
        }
    }
}
