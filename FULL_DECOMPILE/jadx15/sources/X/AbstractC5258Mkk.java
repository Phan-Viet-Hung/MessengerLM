package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.util.TypedValue;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5258Mkk {
    public static int A00(Resources resources, 65P r4, MGX mgx) {
        return 20T.A01(TypedValue.applyDimension(1, AbstractC5346Mmq.A03(r4, mgx), resources.getDisplayMetrics()));
    }

    public static final SpannableStringBuilder A01(65P r30, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6708NSc interfaceC6708NSc, MGV mgv, CharSequence charSequence, MGN mgn, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        DQi dQi;
        SpannedString spannedString;
        csz.A0q(r30, 0);
        csz.A0q(charSequence, 1);
        csz.A0q(mgv, 2);
        if (!z4 || interfaceC6707NSb == null) {
            return A02(r30, interfaceC6708NSc, mgv, charSequence, mgn, f, z, z2, z3);
        }
        Resources resources = Fv3.A05(r30).getResources();
        Configuration configuration = resources.getConfiguration();
        StringBuilder sbA0q = 001.A0q();
        sbA0q.append(configuration.uiMode & 48);
        sbA0q.append('|');
        sbA0q.append(configuration.fontScale);
        sbA0q.append('|');
        sbA0q.append(resources.getDisplayMetrics().densityDpi);
        sbA0q.append('|');
        sbA0q.append(configuration.getLayoutDirection());
        sbA0q.append('|');
        sbA0q.append(Fv8.A14());
        String string = sbA0q.toString();
        C4651MXz c4651MXz = (C4651MXz) 1DJ.A06(interfaceC6707NSb, 131213);
        Object[] objArr = {mgv, mgn, true, true, true, true, false, Boolean.valueOf(z), true, true, true, true, null, 6, false, false, Boolean.valueOf(z2), Boolean.valueOf(z3), string, false, Float.valueOf(f)};
        StringBuilder sb = new StringBuilder(charSequence.length() + 64);
        sb.append(charSequence);
        for (int i = 0; i < 21; i++) {
            Object obj = objArr[i];
            sb.append((char) 1);
            sb.append(String.valueOf(obj));
        }
        String string2 = sb.toString();
        Object obj2 = c4651MXz.A01;
        synchronized (obj2) {
            dQi = c4651MXz.A00;
            spannedString = (SpannedString) dQi.get(string2);
        }
        if (spannedString != null) {
            return Fv3.A0A(spannedString);
        }
        SpannedString spannedString2 = new SpannedString(A02(r30, interfaceC6708NSc, mgv, charSequence, mgn, f, z, z2, z3));
        synchronized (obj2) {
            dQi.put(string2, spannedString2);
        }
        return Fv3.A0A(spannedString2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:22:0x01ae  */
    public static final SpannableStringBuilder A02(65P r37, InterfaceC6708NSc interfaceC6708NSc, MGV mgv, CharSequence charSequence, MGN mgn, float f, boolean z, boolean z2, boolean z3) throws 0Up {
        float f2;
        java.util.Map mapA0M;
        int i;
        MNK mnk;
        float f3 = AbstractC5346Mmq.A0F(r37, mgv).A00;
        Resources resourcesA04 = r37.BMg().A04();
        float f4 = f3 * resourcesA04.getDisplayMetrics().scaledDensity;
        2RC r2 = AbstractC5346Mmq.A0F(r37, mgv).A02;
        if (r2 instanceof 2RC) {
            f2 = r2.A00 * resourcesA04.getDisplayMetrics().scaledDensity;
        } else {
            if (!(r2 instanceof C1662L9d)) {
                throw 18k.A1A();
            }
            f2 = ((C1662L9d) r2).A00 * f4;
        }
        int i2 = (int) f2;
        boolean zA1W = 001.A1W(mgn, MGN.A02);
        1PS r3 = r37.BMg();
        Context context = r3.A0B;
        boolean zA0P = AbstractC5346Mmq.A0P(r37, MGU.A16);
        boolean zA0P2 = AbstractC5346Mmq.A0P(r37, MGU.A15);
        MGY mgy = MGY.A2d;
        int iA06 = AbstractC5346Mmq.A06(r37, mgy, null);
        Integer numValueOf = AbstractC5253Mkf.A03(r37) ? Integer.valueOf(AbstractC5346Mmq.A04(r37, MEJ.ForceLightMode, mgy)) : null;
        int iA07 = AbstractC5346Mmq.A06(r37, MGY.A1N, null);
        MGY mgy2 = MGY.A2p;
        int iA08 = AbstractC5346Mmq.A06(r37, mgy2, null);
        int iA09 = AbstractC5346Mmq.A06(r37, mgy2, null);
        int i3 = z2 ? i2 / 2 : 0;
        Integer numValueOf2 = zA1W ? Integer.valueOf(20T.A01(TypedValue.applyDimension(1, AbstractC5346Mmq.A03(r37, MGX.A0n), Fv5.A0A(r3)))) : null;
        MDU mdu = MDU.H1;
        float fA03 = AbstractC5346Mmq.A03(r37, MGX.A0i);
        Resources resourcesA05 = r3.A04();
        02y r30 = 02y.A00(mdu, new C4752Mb4(20T.A01(TypedValue.applyDimension(1, fA03, resourcesA05.getDisplayMetrics())), A00(resourcesA05, r37, MGX.A0h)));
        MDU mdu2 = MDU.H2;
        02y r31 = 02y.A00(mdu2, new C4752Mb4(A00(resourcesA05, r37, MGX.A0k), A00(resourcesA05, r37, MGX.A0j)));
        MDU mdu3 = MDU.H3;
        MGX mgx = MGX.A0m;
        int iA00 = A00(resourcesA05, r37, mgx);
        MGX mgx2 = MGX.A0l;
        02y r32 = 02y.A00(mdu3, new C4752Mb4(iA00, A00(resourcesA05, r37, mgx2)));
        MDU mdu4 = MDU.H4;
        02y r33 = 02y.A00(mdu4, new C4752Mb4(A00(resourcesA05, r37, mgx), A00(resourcesA05, r37, mgx2)));
        MDU mdu5 = MDU.H5;
        02y r34 = 02y.A00(mdu5, new C4752Mb4(A00(resourcesA05, r37, mgx), A00(resourcesA05, r37, mgx2)));
        MDU mdu6 = MDU.H6;
        02y[] r8 = {r30, r31, r32, r33, r34, 02y.A00(mdu6, new C4752Mb4(A00(resourcesA05, r37, mgx), A00(resourcesA05, r37, mgx2)))};
        05e r14 = new 05e(6);
        int i4 = 0;
        do {
            02y r4 = r8[i4];
            r14.put(r4.first, r4.second);
            i4++;
        } while (i4 < 6);
        if (zA1W) {
            C5119MhJ c5119MhJA03 = A03(r37, MGV.A0C);
            C5119MhJ c5119MhJ = new C5119MhJ(null, c5119MhJA03.A00, c5119MhJA03.A01);
            C5119MhJ c5119MhJA04 = A03(r37, MGV.A0A);
            C5119MhJ c5119MhJ2 = new C5119MhJ(null, c5119MhJA04.A00, c5119MhJA04.A01);
            mapA0M = 4NS.A0M(new 02y[]{02y.A00(mdu, c5119MhJ), 02y.A00(mdu2, c5119MhJ), 02y.A00(mdu3, c5119MhJ2), 02y.A00(mdu4, c5119MhJ2), 02y.A00(mdu5, c5119MhJ2), 02y.A00(mdu6, c5119MhJ2)});
        } else if (AbstractC5346Mmq.A0P(r37, MGU.A0Y)) {
            C5119MhJ c5119MhJ3 = new C5119MhJ(null, AbstractC5346Mmq.A0F(r37, mgv).A00, 700);
            Integer num = c5119MhJ3.A02;
            mapA0M = 4NS.A0M(new 02y[]{C5119MhJ.A00(num, mdu, 24.0f, 700), C5119MhJ.A00(num, mdu2, 20.0f, 700), 02y.A00(mdu3, c5119MhJ3), 02y.A00(mdu4, c5119MhJ3), 02y.A00(mdu5, c5119MhJ3), 02y.A00(mdu6, c5119MhJ3)});
        } else if (AbstractC5346Mmq.A0P(r37, MGU.A0b)) {
            02y r35 = 02y.A00(mdu, A03(r37, MGV.A0Z));
            02y r36 = 02y.A00(mdu2, A03(r37, MGV.A0b));
            02y r38 = 02y.A00(mdu3, A03(r37, MGV.A0d));
            02y r39 = 02y.A00(mdu4, A03(r37, MGV.A0f));
            java.util.Map map = C4819McB.A06;
            mapA0M = 4NS.A0M(new 02y[]{r35, r36, r38, r39, 02y.A00(mdu5, 39C.A01(mdu5, map)), 02y.A00(mdu6, 39C.A01(mdu6, map))});
        } else {
            mapA0M = C4819McB.A06;
        }
        C4819McB c4819McB = new C4819McB();
        c4819McB.A02 = i3;
        c4819McB.A01 = i3;
        c4819McB.A03 = numValueOf2;
        c4819McB.A00 = 6;
        c4819McB.A04 = r14;
        c4819McB.A05 = mapA0M;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean zA0P3 = AbstractC5346Mmq.A0P(r37, MGU.A0c);
        if (!zA1W) {
            i = AbstractC5346Mmq.A0P(r37, MGU.A0a) ? i2 : -1;
        }
        float fApplyDimension = TypedValue.applyDimension(2, AbstractC5346Mmq.A0F(r37, mgv).A00, resourcesA05.getDisplayMetrics());
        MGU mgu = MGU.A0Z;
        int iA01 = AbstractC5346Mmq.A0P(r37, mgu) ? A00(resourcesA05, r37, MGX.A0t) : 0;
        int iA02 = AbstractC5346Mmq.A0P(r37, mgu) ? A00(resourcesA05, r37, MGX.A0q) : 0;
        MGU mgu2 = MGU.A0d;
        Float fValueOf = AbstractC5346Mmq.A0P(r37, mgu2) ? Float.valueOf(AbstractC5346Mmq.A02(r37, MGW.A0l)) : null;
        Float fValueOf2 = AbstractC5346Mmq.A0P(r37, mgu2) ? Float.valueOf(AbstractC5346Mmq.A03(r37, MGX.A0s)) : null;
        MQ8 mq8 = new MQ8();
        mq8.A0A = true;
        mq8.A08 = true;
        mq8.A07 = zA0P3;
        mq8.A03 = i;
        mq8.A00 = fApplyDimension;
        mq8.A09 = true;
        mq8.A04 = iA01;
        mq8.A02 = iA02;
        mq8.A05 = fValueOf;
        mq8.A06 = fValueOf2;
        mq8.A01 = f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MGX mgx3 = MGX.A0u;
        if (AbstractC5346Mmq.A03(r37, mgx3) == 0.0f && AbstractC5346Mmq.A03(r37, MGX.A0r) == 0.0f) {
            mnk = null;
        } else {
            int iA03 = 20T.A01(TypedValue.applyDimension(1, AbstractC5346Mmq.A03(r37, mgx3), resourcesA05.getDisplayMetrics()));
            int iA04 = A00(resourcesA05, r37, MGX.A0r);
            mnk = new MNK();
            mnk.A01 = iA03;
            mnk.A00 = iA04;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C5303Mly c5303Mly = new C5303Mly(context, interfaceC6708NSc, mq8, c4819McB, mnk, AbstractC5346Mmq.A0N(r37, MGY.A1x, null), numValueOf, iA06, iA07, iA08, iA09, true, z, zA0P, true, true, true, true, true, z3, false, zA0P2);
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
        C5303Mly.A02(spannableStringBuilderA0A, c5303Mly);
        return spannableStringBuilderA0A;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C5119MhJ A03(65P r3, MGV mgv) throws 0Up {
        float fApplyDimension;
        2RE r4 = AbstractC5346Mmq.A0F(r3, mgv);
        2RC r1 = r4.A02;
        if (r1 instanceof 2RC) {
            fApplyDimension = TypedValue.applyDimension(2, r1.A00, Fv5.A0A(r3.BMg()));
        } else {
            if (!(r1 instanceof C1662L9d)) {
                throw 18k.A1A();
            }
            fApplyDimension = ((C1662L9d) r1).A00 * r4.A00;
        }
        int iA01 = 20T.A01(fApplyDimension);
        int iA00 = MQd.A00(r4.A03);
        return new C5119MhJ(Integer.valueOf(iA01), r4.A00, iA00);
    }
}
