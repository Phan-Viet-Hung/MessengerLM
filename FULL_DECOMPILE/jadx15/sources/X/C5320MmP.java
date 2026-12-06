package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButton;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MmP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5320MmP {
    private final int A00(1PS r5, MQR mqr, boolean z) {
        MQM mqm = mqr.A00;
        Integer numA00 = mqm != null ? mqm.A00() : null;
        boolean z2 = false;
        if (numA00 != 0Rv.A0C && (z || numA00 == 0Rv.A01 || 18k.A1Y(1B2.A09(), 36310791697598130L))) {
            z2 = true;
        }
        int iA00 = (int) AbstractC4861Mcs.A00(69D.A0e, r5);
        return z2 ? iA00 - (((int) AbstractC4861Mcs.A00(69D.A19, r5)) / 2) : iA00;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0130  */
    public static final 1Jx A01(FbUserSession fbUserSession, 1PS r12, MQR mqr, CharSequence charSequence, boolean z, boolean z2, boolean z3) {
        MEL mel;
        if (18k.A1Y(1B2.A06(), 72339120568139911L)) {
            if (18k.A1Y(1B2.A06(), 72339120568598665L)) {
                mel = MEL.HEADLINE2;
            } else {
                mel = MEL.HEADLINE1;
            }
        } else if (z) {
            mel = MEL.HEADLINE3_EMPHASIZED;
        } else if (!z2 || 18k.A1Y(1B2.A06(), 72339120581443808L)) {
            mel = MEL.HEADLINE1;
        } else {
            mel = MEL.HEADLINE0;
        }
        CallerContext callerContext = C3765LyO.A04;
        C1826LGs c1826LGs = new C1826LGs(r12);
        if (charSequence == null) {
            ((AbstractC5347Mmr) c1826LGs).A00 = true;
        }
        c1826LGs.A06 = charSequence;
        c1826LGs.A03 = mel;
        c1826LGs.A0A = 18k.A1Y(1B2.A06(), 72342578013941418L);
        c1826LGs.A0T(z3);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        c5174MiEA00.A04 = TextUtils.TruncateAt.END;
        c5174MiEA00.A01 = 1;
        iNC incA00 = mqr.A00();
        csz.A0a(incA00);
        C5224Mk3 c5224Mk3A01 = incA00.A01();
        csz.A0a(c5224Mk3A01);
        1js r0 = c5224Mk3A01.A02;
        C5224Mk3.A00(c5174MiEA00, r0 != null ? Fv5.A01(r0, r12) : c5224Mk3A01.A01(r12.A0B));
        c1826LGs.A04 = c5174MiEA00.A01();
        c1826LGs.A0Q(null);
        c1826LGs.A0S("nav_bar_title");
        MQN mqn = mqr.A04;
        LH3.A08(c1826LGs).A1s(mqn != null ? mqn.A00 : null);
        LH3.A08(c1826LGs).A1W(2mH.A02);
        csz.A0n(fbUserSession);
        MobileConfigUnsafeContext mobileConfigUnsafeContextA0S = AbstractC1603L6w.A0S();
        double dBXy = mobileConfigUnsafeContextA0S.BXy(73184082356732018L);
        if (!4nZ.A00(r12.A0B) && dBXy != 0.0d && r12.A04().getConfiguration().fontScale >= dBXy && mobileConfigUnsafeContextA0S.BA3(72339657426734596L)) {
            MEL mel2 = c1826LGs.A03;
            5Hc r7 = mel2 != null ? 6jp.A05(mel2) : null;
            c1826LGs.A07 = Float.valueOf((float) dBXy);
            1Jx r2 = c1826LGs.A0D(callerContext);
            CharSequence charSequence2 = c1826LGs.A06;
            if (charSequence2 != null && r7 != null && r2 != null) {
                String string = charSequence2.toString();
                csz.A0n(string);
                LHl lHl = new LHl();
                lHl.A01 = string;
                lHl.A00 = r7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                EnumC4116MCl enumC4116MCl = EnumC4116MCl.NAVIGATION_BAR;
                C3342LrW c3342LrW = new C3342LrW();
                c3342LrW.A00 = fbUserSession;
                c3342LrW.A03 = r2;
                c3342LrW.A01 = lHl;
                c3342LrW.A04 = true;
                c3342LrW.A02 = enumC4116MCl;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3342LrW;
            }
        }
        return c1826LGs.A0D(callerContext);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:61:0x02d1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.AbstractCollection, java.util.AbstractList, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable, java.util.List] */
    public static final 2IP A02(FbUserSession fbUserSession, 1PS r53, 82C r54, MDH mdh, MQR mqr, Integer num, Runnable runnable, String str, WeakReference weakReference, Function1 function1, boolean z, boolean z2) throws 0Up {
        int i;
        ?? A0z;
        int size;
        MCG mcg;
        2JV r6;
        2JV r7;
        3Np r5;
        boolean z3;
        String str2;
        int iA00;
        C2665Lgb c2665LgbA01;
        Integer numA01;
        ady adyVar;
        int i2;
        ImmutableList immutableListA03;
        int i3;
        MQO mqo;
        2JV r1;
        C5320MmP c5320MmP = C3765LyO.A05;
        csz.A0q(fbUserSession, 1);
        1EF r14 = new 1EF(fbUserSession, 114946);
        Context context = r53.A0B;
        csz.A0q(context, 0);
        csz.A0q(mqr, 1);
        if (mqr.A03 != null) {
            A0z = Collections.singletonList(MCG.TEXT_ACTION);
        } else {
            190.A03(246089);
            82C r8 = new 82C(fbUserSession, context);
            Integer numA00 = mqr.A02().A00();
            if (numA00 != 0Rv.A0C) {
                i = 1;
                if (numA00 != 0Rv.A01) {
                    5yS r4 = 1B2.A06();
                    if (!z ? 18k.A1Y(r4, 72339120574038186L) : 18k.A1Y(r4, 72339120567222403L) || 001.A1V(19I.A0F(r8.A00))) {
                        i = 0;
                    }
                }
            } else {
                i = 0;
            }
            int i4 = 0;
            190.A03(246089);
            new 82C(fbUserSession, context);
            if (18k.A1Y(1B2.A06(), 72339120569843862L)) {
                if (18k.A1Y(1B2.A06(), 72339120572858529L)) {
                    i4 = 1;
                } else if (weakReference != null) {
                    weakReference.get();
                }
            }
            A0z = 001.A0z();
            int i5 = (3 - i) - i4;
            if (i5 < 0) {
                i5 = 0;
            }
            ImmutableList immutableListA04 = mqr.A03();
            int iMin = Math.min(i5, immutableListA04.size());
            Iterator it = immutableListA04.iterator();
            while (it.hasNext()) {
                it.next();
            }
            List listA1O = QJb.A1O(1Zw.A0H(0, iMin));
            ArrayList arrayListA0z = 001.A0z();
            Iterator it2 = listA1O.iterator();
            while (it2.hasNext()) {
                int iA03 = 18m.A03(it2);
                if (iA03 == 0) {
                    mcg = MCG.FIRST_ICON_ACTION;
                } else if (iA03 == 1) {
                    mcg = MCG.SECOND_ICON_ACTION;
                } else if (iA03 == 2) {
                    mcg = MCG.THIRD_ICON_ACTION;
                }
                arrayListA0z.add(mcg);
            }
            A0z.addAll(arrayListA0z);
            if (i != 0) {
                190.A03(246089);
                new 82C(fbUserSession, context);
                if (!18k.A1Y(1B2.A09(), 36310791706379977L)) {
                    190.A03(246089);
                    new 82C(fbUserSession, context);
                    if (!18k.A1Y(1B2.A09(), 36310791707231950L)) {
                        A0z.add(MCG.SEARCH);
                    }
                }
            }
            A0z.size();
            if (i != 0) {
                190.A03(246089);
                new 82C(fbUserSession, context);
                if (18k.A1Y(1B2.A09(), 36310791707231950L)) {
                    A0z.add(0, MCG.SEARCH);
                } else {
                    190.A03(246089);
                    new 82C(fbUserSession, context);
                    if (18k.A1Y(1B2.A09(), 36310791706379977L)) {
                        if (iMin < 2 || (size = A0z.size() - 1) < 0) {
                            size = 0;
                        }
                        A0z.add(size, MCG.SEARCH);
                    }
                }
            }
            if (i4 != 0) {
                int iIndexOf = A0z.indexOf(MCG.SEARCH);
                A0z.add(iIndexOf >= 0 ? iIndexOf + 1 : Math.min(iMin, A0z.size()), MCG.NOTIFICATION);
            }
            A0z.contains(MCG.RIGHT_ICON_ACTION);
            List listAsList = Arrays.asList(MCG.FIRST_ICON_ACTION, MCG.SECOND_ICON_ACTION, MCG.THIRD_ICON_ACTION);
            int size2 = listAsList.size();
            for (int i6 = 0; i6 < size2; i6++) {
                if (A0z.contains(listAsList.get(i6)) && i6 < immutableListA04.size()) {
                    immutableListA04.get(i6);
                }
            }
        }
        ArrayList arrayListA02 = 39B.A02((Iterable) A0z);
        for (MCG mcg2 : A0z) {
            int size3 = A0z.size();
            boolean z4 = mdh.followsLayoutDirection;
            int iOrdinal = mcg2.ordinal();
            switch (iOrdinal) {
                case 0:
                    MMb mMb = mqr.A03;
                    if (mMb == null) {
                        throw 001.A0P();
                    }
                    20X r9 = 1Rt.A02;
                    1Rt r10 = 2Jv.A0A(2H1.A00(r9), false);
                    if (z4) {
                        r10 = Fv8.A0O(r10);
                    }
                    float dimensionPixelSize = context.getResources().getDimensionPixelSize(2132410428);
                    Resources system = Resources.getSystem();
                    csz.A0a(system);
                    1Rt r2 = 2H1.A0D(r10, Fv3.A03(4al.A03(system, dimensionPixelSize) + AbstractC4861Mcs.A00(69D.A19, r53)));
                    2JS r27 = 2JS.A04;
                    2JR r28 = 2JR.A03;
                    1Rt r22 = r9.A00(r2);
                    ArrayList arrayListA0z2 = 001.A0z();
                    LGC lgc = new LGC(r53);
                    lgc.A0X(mMb.A02);
                    ((AbstractC1825LGr) lgc).A03 = r53.A0B(C3765LyO.class, "NavigationBarComponent", 9946304);
                    lgc.A0W(mMb.A01);
                    lgc.A06 = mMb.A03;
                    ((AbstractC1825LGr) lgc).A02 = EnumC4127MCw.ONE_LINE;
                    lgc.A0S("NavigationBarComponent_text_action_button");
                    LH3.A08(lgc).A1s("NavigationBarComponent_text_action_button");
                    LH3.A08(lgc).A1W(2mH.A02);
                    LH3.A09(C3765LyO.A04, lgc, arrayListA0z2);
                    r1 = new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z2, false);
                    arrayListA02.add(r1);
                    break;
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    immutableListA03 = mqr.A03();
                    i3 = 0;
                    mqo = (MQO) obj;
                    csz.A0p(mqo);
                    r1 = c5320MmP.A03(fbUserSession, r53, mqo, mqr, size3, z);
                    arrayListA02.add(r1);
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 3:
                    i3 = 1;
                    immutableListA03 = mqr.A03();
                    Object obj = iOrdinal != 2 ? immutableListA03.get(2) : immutableListA03.get(i3);
                    mqo = (MQO) obj;
                    csz.A0p(mqo);
                    r1 = c5320MmP.A03(fbUserSession, r53, mqo, mqr, size3, z);
                    arrayListA02.add(r1);
                    break;
                case 4:
                    C4769MbM c4769MbMA02 = mqr.A02();
                    csz.A0a(c4769MbMA02);
                    Integer numA02 = c4769MbMA02.A00();
                    csz.A0a(numA02);
                    1Pz r12 = new 1Pz();
                    boolean z5 = z ? false : true;
                    1Pz r11 = r12;
                    if (z5) {
                        r11 = null;
                    }
                    20X r35 = 1Rt.A02;
                    ArrayList arrayListA0z3 = 001.A0z();
                    arrayListA0z3.add(c5320MmP.A05(fbUserSession, ady.ADL, r53, r53.A0B(C3765LyO.class, "NavigationBarComponent", 1854838203), r53.A0C(C3765LyO.class, "NavigationBarComponent", new Object[]{r12, null, mqr}, -1502295378), r12, mqr, numA02 == 0Rv.A01 ? null : r53.A0M(2132017906), "nav_bar_search_button", "nav_bar_search_button", null, -1, false));
                    2JV r3 = new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                    if (r11 != null) {
                        ((1Jx) r3).mHandle = r11;
                    }
                    r1 = A04(r3, r53, z5 ? r12 : null, size3, z, false);
                    arrayListA02.add(r1);
                    break;
                case 5:
                    if (weakReference != null) {
                        weakReference.get();
                    }
                    19I r26 = 19H.A00(166175);
                    19I r25 = 19H.A00(131119);
                    HashSet hashSetA13 = 001.A13();
                    String strA00 = 18j.A00(1359);
                    ady adyVar2 = ady.AEh;
                    C4285MJi c4285MJi = new C4285MJi();
                    c4285MJi.A00 = adyVar2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    RvF rvF = new RvF(3, context, fbUserSession, r25, r26);
                    7OI r13 = 7OI.A04;
                    MQO mqo2 = new MQO();
                    mqo2.A05 = QJb.A1Z(hashSetA13);
                    mqo2.A03 = strA00;
                    mqo2.A04 = "notifications";
                    mqo2.A01 = c4285MJi;
                    mqo2.A02 = r13;
                    mqo2.A00 = rvF;
                    0Fp.A03(18r.A0O(new 1js[]{1js.A0a, 1js.A01}).contains(mqo2.A00()));
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mqo = mqo2;
                    r1 = c5320MmP.A03(fbUserSession, r53, mqo, mqr, size3, z);
                    arrayListA02.add(r1);
                    break;
                case 6:
                    throw 001.A0P();
                case 7:
                    throw 001.A0P();
                case 8:
                    MMb mMb2 = mqr.A03;
                    if (mMb2 == null) {
                        throw 001.A0P();
                    }
                    20X r15 = 1Rt.A02;
                    1Rt r16 = 2Jv.A0A(2H1.A00(r15), false);
                    if (z4) {
                        r16 = Fv8.A0O(r16);
                    }
                    2JS r29 = 2JS.A04;
                    2JR r210 = 2JR.A03;
                    1Rt r23 = r15.A00(r16);
                    ArrayList arrayListA0z4 = 001.A0z();
                    String str3 = mMb2.A02;
                    Integer num2 = 0Rv.A00;
                    arrayListA0z4.add(new FDSButton(null, (C1836LHj) C1836LHj.A00.A0I("NavigationBarComponent_fds_text_action_button"), num2, 0Rv.A01, num2, str3, L8W.A03(r53, 112), false, mMb2.A03, false));
                    r1 = new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r29, r210, (5tT) null, (String) null, arrayListA0z4, false);
                    arrayListA02.add(r1);
                    break;
                    break;
                default:
                    throw 18k.A1A();
            }
        }
        int size4 = A0z.size();
        MQM mqm = mqr.A00;
        Integer numA03 = mqm != null ? mqm.A00() : null;
        if (numA03 == 0Rv.A0C || !(z || numA03 == 0Rv.A01 || 18k.A1Y(1B2.A09(), 36310791697598130L))) {
            r6 = null;
        } else {
            MQM mqm2 = mqr.A00;
            if (mqm2 == null || (numA01 = mqm2.A01()) == null) {
                numA01 = 0Rv.A00;
            }
            boolean zA01 = 1tf.A01(context);
            int iIntValue = numA01.intValue();
            if (iIntValue == 0) {
                adyVar = zA01 ? ady.A5t : ady.A5r;
                i2 = 2132017903;
            } else {
                if (iIntValue != 1) {
                    throw 18k.A1A();
                }
                adyVar = ady.A76;
                i2 = 2132017904;
            }
            if (!z) {
                i2 = 2132017905;
            }
            r6 = A04(c5320MmP.A05(fbUserSession, adyVar, r53, r53.A0C(C3765LyO.class, "NavigationBarComponent", new Object[]{weakReference}, -1111243300), null, null, mqr, r53.A0M(i2), "nav_bar_back_button", "nav_bar_back_button", "NavigationBarComponent_close_button", -1, 001.A1W(numA01, 0Rv.A00)), r53, null, size4, z, false);
        }
        if (z2) {
            r14.get();
            2JR r211 = 2JR.A06;
            2JS r212 = 2JS.A04;
            1Rt r20 = Fv3.A0U(2QL.A0Q(2H1.A00(Fv5.A0P(1Rt.A02, 44.0f - ((int) AbstractC4861Mcs.A00(69D.A0d, r53)))), (1S9) null, (Float) null, ANR.A0i(), (Float) null));
            ArrayList arrayListA0z5 = 001.A0z();
            2LP r17 = new 2LP((1PS) null, (Function0) null, L8W.A03(runnable, 113));
            C3511LuG c3511LuG = new C3511LuG();
            c3511LuG.A00 = fbUserSession;
            c3511LuG.A03 = str;
            c3511LuG.A02 = num;
            c3511LuG.A01 = r17;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z5.add(c3511LuG);
            r7 = new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r212, r211, (5tT) null, (String) null, arrayListA0z5, false);
        } else {
            r7 = null;
        }
        1Jx r18 = null;
        if (mqr.A04 != null) {
            1B2.A06().BA3(72339120568139911L);
        }
        List listA0L = 18r.A0L(new 1Jx[]{r6, r7, null});
        ArrayList arrayListA0z6 = 001.A0z();
        20X r19 = 1Rt.A02;
        Iterator it3 = listA0L.iterator();
        while (it3.hasNext()) {
            ANR.A1T(arrayListA0z6, it3);
        }
        MQN mqn = mqr.A04;
        if (mqn != null && (str2 = mqn.A02) != null) {
            boolean z6 = false;
            if (!18k.A1Y(1B2.A06(), 72339120568139911L) && !z) {
                z6 = true;
            }
            if ((z6 && 18k.A1Y(1B2.A06(), 72339704681009011L)) || function1 == null) {
                iA00 = 0;
            } else {
                Iterator it4 = listA0L.iterator();
                int iA01 = 0;
                int iA02 = 0;
                while (it4.hasNext()) {
                    iA02 += 001.A00(function1.invoke(it4.next()));
                }
                int iA04 = iA02 + c5320MmP.A00(r53, mqr, z);
                Iterator it5 = arrayListA02.iterator();
                while (it5.hasNext()) {
                    iA01 += 001.A00(function1.invoke(it5.next()));
                }
                int size5 = arrayListA02.size();
                float fA00 = AbstractC4861Mcs.A00(69D.A0e, r53);
                iA00 = iA04 - (iA01 + (size5 > 0 ? ((int) fA00) - ((int) AbstractC4861Mcs.A00(69D.A19, r53)) : (int) fA00));
            }
            boolean zA0p = 002.A0p(str2.length());
            if (z || !csz.areEqual(Fv8.A14().getLanguage(), Locale.ENGLISH.getLanguage())) {
                c2665LgbA01 = A01(fbUserSession, r53, mqr, str2, z, false, zA0p);
            } else {
                4sq r110 = 4sq.A00(4MG.A06, 0Rv.A00);
                Hjo hjo = new Hjo(mqr, mqn, fbUserSession, r54, str2, 4, zA0p);
                c2665LgbA01 = new C2665Lgb();
                c2665LgbA01.A00 = r110;
                c2665LgbA01.A01 = hjo;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            5T1 r21 = new 5T1(r53, (String) null);
            r21.A27(c2665LgbA01);
            2JS r111 = 2JS.A04;
            ((2Ik) r21).A03 = r111;
            1Jx r24 = r21.A22();
            5T1 r30 = new 5T1(r53, (String) null);
            r30.A27(r24);
            float f = 0.0f;
            r30.A1Z(2J8.A08, (z6 || iA00 > 0) ? 0.0f : -iA00);
            2J8 r31 = 2J8.A04;
            if (!z6 && iA00 >= 0) {
                f = iA00;
            }
            r30.A1Z(r31, f);
            r30.A0Q(1.0f);
            ((2Ik) r30).A04 = z6 ? 2JR.A06 : 2JR.A03;
            ((2Ik) r30).A03 = r111;
            r30.A0T(100.0f);
            r30.A0N(1.0f);
            r30.A1m(str2);
            r30.A1t(zA0p);
            r30.A1z(zA0p);
            r18 = r30.A22();
        }
        arrayListA0z6.add(r18);
        Iterator it6 = arrayListA02.iterator();
        while (it6.hasNext()) {
            ANR.A1T(arrayListA0z6, it6);
        }
        2JS r213 = 2JS.A04;
        float fA01 = c5320MmP.A00(r53, mqr, z);
        int size6 = A0z.size();
        float fA02 = AbstractC4861Mcs.A00(69D.A0e, r53);
        float fA03 = size6 > 0 ? ((int) fA02) - ((int) AbstractC4861Mcs.A00(69D.A19, r53)) : (int) fA02;
        1Rt r32 = 4HX.A0L(r19, context.getResources().getDimensionPixelSize(2132410454));
        MDH mdh2 = MDH.CUSTOM;
        if (mdh != mdh2) {
            boolean z7 = mdh.followsLayoutDirection;
            long jA03 = Fv3.A03(fA01);
            r32 = z7 ? 2H1.A0h(r32, 1S9.A06(jA03), Fv7.A0w(fA03)) : 2H1.A0i(r32, 1S9.A06(jA03), Fv7.A0w(fA03));
        }
        1Rt r112 = 2Jv.A03(r19);
        iNC incA00 = mqr.A00();
        csz.A0a(incA00);
        C5224Mk3 c5224Mk3A00 = incA00.A00();
        1js r33 = c5224Mk3A00.A02;
        1Rt r34 = 2QR.A04(20Y.A0G(r112, r33 != null ? Fv5.A01(r33, r53) : c5224Mk3A00.A01(context)), AbstractC1601L6u.A0P(r53, C3765LyO.class, "NavigationBarComponent", 1803022739, true));
        boolean zA1Y = 18k.A1Y(1B2.A06(), 72342578014138027L);
        1Rt r36 = r19.A00(r32);
        if (zA1Y) {
            r36 = 2Jv.A03(20Y.A0B(r36));
        }
        1Rt r113 = r19.A00(r34);
        ArrayList arrayListA0z7 = 001.A0z();
        if (mdh == mdh2) {
            if (mqr.A04 == null) {
                z3 = false;
            } else {
                boolean z8 = false;
                if (!18k.A1Y(1B2.A06(), 72339120568139911L) && !z) {
                    z8 = true;
                }
                z3 = !z8;
            }
            long jA04 = Fv3.A03(fA01);
            long jA05 = Fv3.A03(fA03);
            ArrayList arrayListA1D = QJb.A1D(arrayListA02, QJb.A1D(3Bc.A0E(r18), listA0L));
            Object[] objArr = {r18, listA0L, arrayListA02, 1S9.A06(jA04), 1S9.A06(jA05), Boolean.valueOf(z3)};
            3k7 r37 = new 3k7(r18, listA0L, arrayListA02, jA04, jA05, z3);
            r5 = new 3Np();
            r5.A02 = arrayListA1D;
            r5.A00 = r36;
            r5.A03 = objArr;
            r5.A01 = r37;
            int size7 = arrayListA1D.size();
            for (int i7 = 0; i7 < size7; i7++) {
                if (r5.A02.get(i7) == null) {
                    throw 001.A0O(0SF.A0j("A Layout's children can't be null, but child ", " is.", i7));
                }
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            ArrayList arrayListA0z8 = 001.A0z();
            Iterator itA0p = Fv4.A0p(arrayListA0z6);
            while (itA0p.hasNext()) {
                Fv7.A1Y(arrayListA0z8, itA0p);
            }
            r5 = new 2JV(r36, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r213, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
        }
        AjZ.A00(r5, "Navbar");
        arrayListA0z7.add(r5);
        return new 2IP(r113, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final 2JV A03(FbUserSession fbUserSession, 1PS r32, MQO mqo, MQR mqr, int i, boolean z) throws 0Up {
        5T1 r1 = new 5T1(r32, (String) null);
        String quantityString = mqo.A03;
        String str = mqo.A04;
        7OI r8 = mqo.A02;
        int iBNq = r8 != null ? ((NTF) 195.A02(131119)).BNq(r8) : 0;
        if (iBNq > 0) {
            quantityString = r32.A04().getQuantityString(2131886513, iBNq, 001.A1Z(quantityString, iBNq));
        }
        csz.A0p(quantityString);
        Integer numA01 = mqo.A01();
        1Pz r15 = new 1Pz();
        C4285MJi c4285MJi = mqo.A01;
        if (c4285MJi == null) {
            throw 18k.A1A();
        }
        ady adyVar = c4285MJi.A00;
        Integer numValueOf = Integer.valueOf(iBNq);
        r1.A27(A05(fbUserSession, adyVar, r32, r32.A0C(C3765LyO.class, "NavigationBarComponent", new Object[]{mqo, str, numValueOf}, 1379797236), r32.A0C(C3765LyO.class, "NavigationBarComponent", new Object[]{str, numValueOf, null, mqo, r15}, -2130162364), r15, mqr, quantityString, "NavigationBarComponent_icon_action_button", "NavigationBarComponent_icon_action_button", null, 2131430591, false));
        Integer num = 0Rv.A00;
        1js r6 = mqo.A00();
        if (numA01 == num) {
            iNC incA00 = mqr.A00();
            csz.A0a(incA00);
            C5224Mk3 c5224Mk3A00 = incA00.A00();
            1js r2 = c5224Mk3A00.A02;
            int iA01 = r2 != null ? Fv5.A01(r2, r32) : c5224Mk3A00.A01(r32.A0B);
            if (iBNq > 0) {
                int iA02 = Fv5.A01(r6, r32);
                long jA01 = 8sO.A01(r32, 2132410381);
                1PW r7 = r32.A0E;
                r1.A27(new 33t(2QL.A0I(AbstractC1600L6t.A0S(), Fv6.A0v(r32, 2132410669), Fv6.A0v(r32, 2132410669)), AbstractC1600L6t.A08(r7, 1, jA01), iA02, iA01, r7.A03(2.0f)));
            }
        } else {
            C3327LrH c3327LrH = new C3327LrH();
            c3327LrH.A01 = fbUserSession;
            c3327LrH.A00 = iBNq;
            c3327LrH.A03 = r8;
            c3327LrH.A02 = r6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r1.A27(new 2JV(2Jv.A01(2H1.A02(2QL.A0V(2QL.A0C(AbstractC1600L6t.A0S(), Fv6.A0v(r32, 2132410668)), Float.valueOf(30.0f), (Float) null))), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, 2JR.A03, (5tT) null, (String) null, 18l.A0w(c3327LrH), false));
        }
        boolean z2 = z;
        1Jx r9 = r1.A22();
        if (z2) {
            r15 = null;
        }
        return A04(r9, r32, r15, i, z, 18k.A1Y(1B2.A06(), 72342578014138027L));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0070  */
    /* JADX WARN: Code duplicated, block: B:13:0x0073  */
    /* JADX WARN: Code duplicated, block: B:8:0x003b  */
    public static final 2JV A04(1Jx r24, 1PS r25, 1Pz r26, int i, boolean z, boolean z2) {
        4MF r1;
        5vf r0;
        int iA03;
        ArrayList arrayListA0z;
        2JV r14;
        2JR r21 = 2JR.A03;
        2JS r20 = 2JS.A04;
        20X r2 = 1Rt.A02;
        float fA00 = AbstractC4861Mcs.A00(69D.A19, r25);
        if (!z) {
            if (i == 1) {
                float dimensionPixelSize = r25.A0B.getResources().getDimensionPixelSize(2132410454);
                Resources system = Resources.getSystem();
                csz.A0a(system);
                iA03 = 4al.A03(system, dimensionPixelSize);
            } else {
                r1 = 4MF.A01(r25);
                r0 = 5vf.A0b;
            }
            1Rt r15 = 20Y.A0R(2QL.A0Q(2H1.A00(Fv5.A0P(r2, fA00 + iA03)), (1S9) null, (Float) null, ANR.A0i(), (Float) null), (Object) null);
            arrayListA0z = 001.A0z();
            if (z2) {
                arrayListA0z.add(new 2JV(2Jv.A03(20Y.A0B(r2)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r24), false));
            } else {
                arrayListA0z.add(r24);
            }
            r14 = new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r20, r21, (5tT) null, (String) null, arrayListA0z, false);
            if (r26 != null) {
                ((1Jx) r14).mHandle = r26;
            }
            return r14;
        }
        r1 = 4MF.A01(r25);
        r0 = 5vf.A0c;
        iA03 = (int) r1.A03(r0);
        1Rt r16 = 20Y.A0R(2QL.A0Q(2H1.A00(Fv5.A0P(r2, fA00 + iA03)), (1S9) null, (Float) null, ANR.A0i(), (Float) null), (Object) null);
        arrayListA0z = 001.A0z();
        if (z2) {
            arrayListA0z.add(new 2JV(2Jv.A03(20Y.A0B(r2)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r24), false));
        } else {
            arrayListA0z.add(r24);
        }
        r14 = new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r20, r21, (5tT) null, (String) null, arrayListA0z, false);
        if (r26 != null) {
            ((1Jx) r14).mHandle = r26;
        }
        return r14;
    }

    private final C3163Lod A05(FbUserSession fbUserSession, ady adyVar, 1PS r7, 5nA r8, 5nA r9, 1Pz r10, MQR mqr, String str, String str2, String str3, String str4, int i, boolean z) {
        if (str3.length() == 0) {
            str3 = str2;
        }
        iNC incA00 = mqr.A00();
        csz.A0a(incA00);
        C5224Mk3 c5224Mk3A01 = incA00.A01();
        csz.A0a(c5224Mk3A01);
        1js r0 = c5224Mk3A01.A02;
        int iA01 = r0 != null ? Fv5.A01(r0, r7) : c5224Mk3A01.A01(r7.A0B);
        1js r2 = 1js.A2N;
        EnumC4250MHz enumC4250MHz = adyVar != ady.AEh ? EnumC4250MHz.FILLED : EnumC4250MHz.OUTLINE;
        csz.A0h(adyVar);
        C3163Lod c3163Lod = new C3163Lod();
        c3163Lod.A02 = fbUserSession;
        c3163Lod.A0B = str3;
        c3163Lod.A07 = r8;
        c3163Lod.A04 = adyVar;
        c3163Lod.A0A = str;
        c3163Lod.A01 = iA01;
        c3163Lod.A06 = r2;
        c3163Lod.A09 = r10;
        c3163Lod.A08 = r9;
        c3163Lod.A0D = z;
        c3163Lod.A05 = enumC4250MHz;
        c3163Lod.A0C = str4;
        c3163Lod.A00 = i;
        c3163Lod.A03 = CallerContext.A0A("TransparentNavBarIconButtonComponent");
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3163Lod;
    }
}
