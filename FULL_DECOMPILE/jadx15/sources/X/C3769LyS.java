package X;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3769LyS extends 1Nm {
    public static final Typeface A0E;
    public static final T5n A0F;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public TUi A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public TUi A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public InterfaceC6743NTl A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public VuZ A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A06;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09)
    public List A07;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0D;

    static {
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        csz.A0a(typefaceCreate);
        A0E = typefaceCreate;
        A0F = new T5n();
    }

    public C3769LyS() {
        super("InstantGameArcadeNavBarComponent");
    }

    public static final elT A04(1PS r3) {
        try {
            return (elT) 18n.A0Q(r3.A0B, 229639);
        } catch (Exception e) {
            ((0KK) 195.A02(164757)).softReport(css.A00(30), "QuicksilverLogger unavailable in the nav bar", e);
            return null;
        }
    }

    public static InterfaceC6743NTl A05(5nA r4) {
        1K1 r0 = r4.A00;
        C3769LyS c3769LyS = r0.A01;
        1PS r1 = r0.A00;
        C3769LyS c3769LyS2 = c3769LyS;
        FbUserSession fbUserSession = c3769LyS2.A01;
        InterfaceC6743NTl interfaceC6743NTl = c3769LyS2.A04;
        csz.A0n(r1);
        csz.A0o(fbUserSession);
        Object objOrNull = 1Q0.A00(r1.A0B, 487).orNull();
        Object objA02 = 195.A02(16420);
        if (objOrNull != null && objA02 != null) {
            new d8M(fbUserSession, objOrNull, 2).A03(new Object[0]);
        }
        return interfaceC6743NTl;
    }

    public static C2578LfB A06(1PS r7) {
        C3769LyS c3769LyS = new C3769LyS();
        C2578LfB c2578LfB = new C2578LfB(c3769LyS, r7, 0);
        c2578LfB.A03 = new String[]{"fbUserSession", "isLandscape", "isLandscapeGame", "shouldSeeScreenshotIcon", "showGameIcon"};
        BitSet bitSetA0y = Fv3.A0y(5);
        c2578LfB.A02 = bitSetA0y;
        c2578LfB.A01 = c3769LyS;
        c2578LfB.A00 = r7;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2578LfB;
    }

    public static final void A07(5Pd r11, 1PS r12, boolean z) {
        if (z) {
            return;
        }
        195.A02(147714);
        int iA01 = Fv5.A01(1js.A0P, r12);
        float fA00 = 0AL.A00(r12.A0B, 2.1324104E9f);
        5T1 r3 = new 5T1(r12, (String) null);
        ((2Ik) r3).A03 = 2JS.A04;
        ((2Ik) r3).A04 = 2JR.A03;
        r3.A10(2132410389);
        r3.A19(2132410389);
        r3.A1D(MSI.A00(fA00, iA01));
        r3.A1e(2J8.A0A, 2132410373);
        r3.A1A(2132410373);
        r3.A24(new GXo(r12.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", -1982213279), 2Jv.A07(1Rt.A02, r12.A0M(2132035902)), (Integer) null, 2132476502, 24, 24));
        r11.A23(r3);
    }

    public static final void A08(5Pd r27, 1PS r28, boolean z) {
        ((2Ik) r27).A04 = 2JR.A05;
        Context context = r28.A0B;
        int color = MaterialYouTheme.getColor(context, 2132345154);
        float fA00 = 0AL.A00(context, 2.1324105E9f);
        2JS r13 = 2JS.A04;
        2JR r14 = 2JR.A03;
        20X r7 = 1Rt.A02;
        1Rt r19 = 4bK.A02(r28, AbstractC1603L6w.A0M(20Y.A02(MSI.A00(fA00, color), 2Jv.A07(Fv3.A0U(2H1.A0C(20Y.A0T(2QL.A0Q(r7, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), new 4bJ(r28.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", 1941584776), true)), 2J6.A0R())), 8sO.A04(r28, 2132026601))), 8sO.A01(r28, 2132410373), 8sO.A01(r28, 2132410373)), "quit_transition_key");
        ArrayList arrayListA0z = 001.A0z();
        1Rt r8 = 2H1.A0D(20Y.A0D(r7, z ? 270 : 0), 2J6.A0c(145.0f));
        ArrayList arrayListA0z2 = 001.A0z();
        2RU r9 = 1Rq.A04(r28, 0);
        r9.A2E(2132026601);
        r9.A2C(Fv5.A01(1js.A1i, r28));
        r9.A2G(2132410439);
        r9.A2H(A0E);
        Fv3.A1S(r9, arrayListA0z2);
        arrayListA0z.add(new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z2, false));
        r27.A24(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0123  */
    /* JADX WARN: Code duplicated, block: B:33:0x0147  */
    /* JADX WARN: Code duplicated, block: B:36:0x0171  */
    /* JADX WARN: Code duplicated, block: B:41:0x0181  */
    /* JADX WARN: Code duplicated, block: B:42:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0186  */
    /* JADX WARN: Code duplicated, block: B:46:0x0194  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x01da  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:56:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x0279  */
    /* JADX WARN: Code duplicated, block: B:66:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x02f4  */
    public 1Jx A0w(1PS r34) {
        2pS r3;
        2pS r2;
        2pS r6;
        2JS r0;
        1Jx c3259LqB;
        2JR r1;
        boolean z;
        int i;
        2JR r9;
        2pS r4;
        C3807Lz4 c3807Lz4 = (C3807Lz4) Fv5.A0J(r34);
        FbUserSession fbUserSession = this.A01;
        InterfaceC6743NTl interfaceC6743NTl = this.A04;
        boolean z2 = this.A0A;
        boolean z3 = this.A0C;
        boolean z4 = this.A09;
        TUi tUi = this.A02;
        TUi tUi2 = this.A03;
        int i2 = this.A00;
        String str = this.A06;
        VuZ vuZ = this.A05;
        boolean z5 = this.A08;
        List list = this.A07;
        boolean z6 = c3807Lz4.A02;
        boolean z7 = c3807Lz4.A03;
        boolean z8 = c3807Lz4.A01;
        int i3 = c3807Lz4.A00;
        csz.A0q(fbUserSession, 1);
        18w r14 = 18w.A00(147921);
        1EF r7 = new 1EF(fbUserSession, 99030);
        try {
            if (z6) {
                csz.A0a(195.A02(99001));
                Object objA02 = 195.A02(229458);
                csz.A0a(objA02);
                InterfaceC6752NTz interfaceC6752NTz = (InterfaceC6752NTz) objA02;
                csz.A0a(195.A02(164757));
                if (z2) {
                    r3 = new 2pS(r34, (String) null, 0);
                    A08(r3, r34, z2);
                    MSJ.A00(interfaceC6752NTz, r3, r34, z2);
                } else {
                    r3 = new 5T1(r34, (String) null);
                    MSJ.A00(interfaceC6752NTz, r3, r34, false);
                    A08(r3, r34, false);
                }
            } else {
                if (z2) {
                    r3 = new 2pS(r34, (String) null, 0);
                    ((2Ik) r3).A03 = 2JS.A04;
                } else {
                    r3 = new 5T1(r34, (String) null);
                }
                csz.A0a(195.A02(229458));
                Object objA03 = 195.A02(99001);
                csz.A0a(objA03);
                8M6 r13 = (8M6) objA03;
                Object obj = r14.get();
                csz.A0a(obj);
                9BX r17 = (9BX) obj;
                BQY bqy = (BQY) r7.get();
                csz.A0a(bqy);
                Object objA04 = 195.A02(147715);
                csz.A0a(objA04);
                ((2Ik) r3).A04 = 2JR.A08;
                if (z2) {
                    r2 = new 2pS(r34, (String) null, 0);
                    r0 = 2JS.A04;
                    ((2Ik) r2).A03 = r0;
                    r6 = new 2pS(r34, (String) null, 0);
                } else {
                    r2 = new 5T1(r34, (String) null);
                    r2.A0Q(1.0f);
                    r6 = new 5T1(r34, (String) null);
                    r0 = 2JS.A04;
                }
                ((2Ik) r6).A03 = r0;
                C2411LbY c2411LbYA00 = MSK.A00(r13, list);
                if (c2411LbYA00 != null) {
                    L7G l7gA03 = L7G.A03(interfaceC6743NTl, 8);
                    L7G l7gA04 = L7G.A03(interfaceC6743NTl, 9);
                    long jA09 = 2J6.A09();
                    c3259LqB = new C3002Lm2();
                    c3259LqB.A02 = c2411LbYA00;
                    c3259LqB.A05 = z2;
                    c3259LqB.A01 = fbUserSession;
                    c3259LqB.A00 = jA09;
                    c3259LqB.A04 = l7gA03;
                    c3259LqB.A03 = l7gA04;
                } else {
                    if (z4 && objA04 == 0ry.A09 && r17.A02() && bqy.A0C) {
                        5lx r5 = C3263LqF.A02;
                        Handler handlerA07 = 001.A07();
                        c3259LqB = new C3263LqF();
                        c3259LqB.A01 = fbUserSession;
                        c3259LqB.A00 = handlerA07;
                    } else {
                        20X r12 = 1Rt.A02;
                        long jA010 = 2J6.A09();
                        1Rt r8 = z2 ? Fv6.A0W(r12, jA010) : Fv6.A0L(r12, jA010);
                        c3259LqB = new C3259LqB();
                        c3259LqB.A01 = r8;
                        c3259LqB.A00 = fbUserSession;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    r6.A24(c3259LqB);
                    if (18k.A1Y(1B2.A09(), 36316499704162937L)) {
                        if (tUi2 != null) {
                            1Rt r10 = 20Y.A0T(1Rt.A02, AbstractC1601L6u.A0P(r34, C3769LyS.class, "InstantGameArcadeNavBarComponent", -1671581625, true));
                            GK2 gk2 = new GK2();
                            gk2.A00 = fbUserSession;
                            gk2.A01 = tUi2;
                            gk2.A02 = r10;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r2.A24(gk2);
                        }
                        if (z2) {
                            r9 = 2JR.A06;
                        } else {
                            r9 = 2JR.A05;
                        }
                        5nA r11 = r34.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", -1982213279);
                        5nA r15 = r34.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", -42760930);
                        C3279LqV c3279LqV = new C3279LqV();
                        c3279LqV.A01 = r11;
                        c3279LqV.A00 = r15;
                        c3279LqV.A02 = z2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r2.A24(c3279LqV);
                        r4 = r2;
                        ((2Ik) r2).A04 = r9;
                        if (!z2) {
                            r4 = r6;
                            r6 = r2;
                        }
                        r3.A23(r4);
                    } else {
                        if (z2) {
                            r1 = 2JR.A06;
                        } else {
                            A07(r2, r34, z5);
                            r1 = 2JR.A05;
                        }
                        ((2Ik) r2).A04 = r1;
                        if (z2) {
                            1Rt r16 = 4bK.A02(r34, 20Y.A0T(1Rt.A02, AbstractC1601L6u.A0P(r34, C3769LyS.class, "InstantGameArcadeNavBarComponent", -42760930, true)), "game_icon_transition_key");
                            z = z2;
                            C2781LiT c2781LiT = new C2781LiT();
                            c2781LiT.A00 = fbUserSession;
                            c2781LiT.A02 = z2;
                            c2781LiT.A01 = r16;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r2.A24(c2781LiT);
                        } else {
                            z = false;
                        }
                        GMg gMg = new GMg();
                        gMg.A00 = fbUserSession;
                        gMg.A01 = tUi;
                        gMg.A03 = str;
                        gMg.A02 = vuZ;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r2.A24(gMg);
                        if (tUi != null) {
                            i = i3 + i2;
                            if (r34.A01 != null) {
                                r34.A0Q(new 2of(001.A1Y(i), -2147483647), C3769LyS.class);
                            }
                            if (r34.A01 != null) {
                                r34.A0Q(AbstractC1602L6v.A0Y(false), C3769LyS.class);
                            }
                        }
                        if (tUi2 != null) {
                            1Rt r18 = 20Y.A0T(1Rt.A02, AbstractC1601L6u.A0P(r34, C3769LyS.class, "InstantGameArcadeNavBarComponent", -1671581625, true));
                            GK2 gk3 = new GK2();
                            gk3.A00 = fbUserSession;
                            gk3.A01 = tUi2;
                            gk3.A02 = r18;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r2.A24(gk3);
                        }
                        if (z3 && z4) {
                            1Rt r21 = 20Y.A0S(20Y.A04(A0F, 4bK.A02(r34, 1Rt.A02, "screenshot_icon_transition_key")), "GS_SHARE_TAKE_SCREENSHOT_ICON_ARCADE");
                            ArrayList arrayListA0z = 001.A0z();
                            5nA r19 = r34.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", -1005641366);
                            C2782LiU c2782LiU = new C2782LiU();
                            c2782LiU.A00 = r19;
                            c2782LiU.A01 = z;
                            c2782LiU.A02 = z7;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c2782LiU);
                            r2.A24(new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                        }
                        if (!z) {
                            1Rt r20 = 4bK.A02(r34, 20Y.A0T(1Rt.A02, AbstractC1601L6u.A0P(r34, C3769LyS.class, "InstantGameArcadeNavBarComponent", -42760930, true)), "game_icon_transition_key");
                            C2781LiT c2781LiT2 = new C2781LiT();
                            c2781LiT2.A00 = fbUserSession;
                            c2781LiT2.A02 = false;
                            c2781LiT2.A01 = r20;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r2.A24(c2781LiT2);
                        }
                        if (!z8 && i3 > 0) {
                            1PW r22 = r34.A0E;
                            int iA03 = r22.A03(8.0f);
                            int iA01 = Fv5.A01(1js.A0o, r34);
                            int iA00 = 8sO.A00(r34, 2132345183);
                            int iA04 = r22.A03(1.0f);
                            1Rt r23 = AbstractC1600L6t.A0S();
                            long jA0V = 2J6.A0V();
                            r2.A24(new 33t(2QL.A0P(r23, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA0V), (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA0V)), iA03, iA01, iA00, iA04));
                        }
                        if (z2) {
                            A07(r2, r34, z5);
                        } else {
                            r3.A23(r6);
                        }
                        r3.A23(r2);
                        if (z2) {
                        }
                    }
                    r3.A23(r6);
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r6.A24(c3259LqB);
                if (18k.A1Y(1B2.A09(), 36316499704162937L)) {
                    if (tUi2 != null) {
                        1Rt r110 = 20Y.A0T(1Rt.A02, AbstractC1601L6u.A0P(r34, C3769LyS.class, "InstantGameArcadeNavBarComponent", -1671581625, true));
                        GK2 gk4 = new GK2();
                        gk4.A00 = fbUserSession;
                        gk4.A01 = tUi2;
                        gk4.A02 = r110;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r2.A24(gk4);
                    }
                    if (z2) {
                        r9 = 2JR.A06;
                    } else {
                        r9 = 2JR.A05;
                    }
                    5nA r111 = r34.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", -1982213279);
                    5nA r112 = r34.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", -42760930);
                    C3279LqV c3279LqV2 = new C3279LqV();
                    c3279LqV2.A01 = r111;
                    c3279LqV2.A00 = r112;
                    c3279LqV2.A02 = z2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r2.A24(c3279LqV2);
                    r4 = r2;
                    ((2Ik) r2).A04 = r9;
                    if (!z2) {
                        r4 = r6;
                        r6 = r2;
                    }
                    r3.A23(r4);
                } else {
                    if (z2) {
                        A07(r2, r34, z5);
                        r1 = 2JR.A05;
                    } else {
                        r1 = 2JR.A06;
                    }
                    ((2Ik) r2).A04 = r1;
                    if (z2) {
                        1Rt r113 = 4bK.A02(r34, 20Y.A0T(1Rt.A02, AbstractC1601L6u.A0P(r34, C3769LyS.class, "InstantGameArcadeNavBarComponent", -42760930, true)), "game_icon_transition_key");
                        z = z2;
                        C2781LiT c2781LiT3 = new C2781LiT();
                        c2781LiT3.A00 = fbUserSession;
                        c2781LiT3.A02 = z2;
                        c2781LiT3.A01 = r113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r2.A24(c2781LiT3);
                    } else {
                        z = false;
                    }
                    GMg gMg2 = new GMg();
                    gMg2.A00 = fbUserSession;
                    gMg2.A01 = tUi;
                    gMg2.A03 = str;
                    gMg2.A02 = vuZ;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r2.A24(gMg2);
                    if (tUi != null) {
                        i = i3 + i2;
                        if (r34.A01 != null) {
                            r34.A0Q(new 2of(001.A1Y(i), -2147483647), C3769LyS.class);
                        }
                        if (r34.A01 != null) {
                            r34.A0Q(AbstractC1602L6v.A0Y(false), C3769LyS.class);
                        }
                    }
                    if (tUi2 != null) {
                        1Rt r114 = 20Y.A0T(1Rt.A02, AbstractC1601L6u.A0P(r34, C3769LyS.class, "InstantGameArcadeNavBarComponent", -1671581625, true));
                        GK2 gk5 = new GK2();
                        gk5.A00 = fbUserSession;
                        gk5.A01 = tUi2;
                        gk5.A02 = r114;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r2.A24(gk5);
                    }
                    if (z3) {
                        1Rt r24 = 20Y.A0S(20Y.A04(A0F, 4bK.A02(r34, 1Rt.A02, "screenshot_icon_transition_key")), "GS_SHARE_TAKE_SCREENSHOT_ICON_ARCADE");
                        ArrayList arrayListA0z2 = 001.A0z();
                        5nA r115 = r34.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", -1005641366);
                        C2782LiU c2782LiU2 = new C2782LiU();
                        c2782LiU2.A00 = r115;
                        c2782LiU2.A01 = z;
                        c2782LiU2.A02 = z7;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z2.add(c2782LiU2);
                        r2.A24(new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    }
                    if (!z) {
                        1Rt r25 = 4bK.A02(r34, 20Y.A0T(1Rt.A02, AbstractC1601L6u.A0P(r34, C3769LyS.class, "InstantGameArcadeNavBarComponent", -42760930, true)), "game_icon_transition_key");
                        C2781LiT c2781LiT4 = new C2781LiT();
                        c2781LiT4.A00 = fbUserSession;
                        c2781LiT4.A02 = false;
                        c2781LiT4.A01 = r25;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r2.A24(c2781LiT4);
                    }
                    if (!z8) {
                        1PW r26 = r34.A0E;
                        int iA05 = r26.A03(8.0f);
                        int iA02 = Fv5.A01(1js.A0o, r34);
                        int iA06 = 8sO.A00(r34, 2132345183);
                        int iA07 = r26.A03(1.0f);
                        1Rt r27 = AbstractC1600L6t.A0S();
                        long jA0V2 = 2J6.A0V();
                        r2.A24(new 33t(2QL.A0P(r27, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA0V2), (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA0V2)), iA05, iA02, iA06, iA07));
                    }
                    if (z2) {
                        A07(r2, r34, z5);
                    } else {
                        r3.A23(r6);
                    }
                    r3.A23(r2);
                    if (z2) {
                    }
                }
                r3.A23(r6);
            }
            1Jx r28 = r3.A22();
            csz.A0a(r28);
            return r28;
        } catch (Throwable th) {
            throw th;
        }
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3807Lz4();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Object A11(5nA r10, Object obj) {
        switch (r10.A01) {
            case -1982213279:
                InterfaceC6743NTl interfaceC6743NTl = r10.A00.A01.A04;
                if (interfaceC6743NTl != null) {
                    interfaceC6743NTl.EUb();
                    return null;
                }
                return null;
            case -1671581625:
                1K1 r0 = r10.A00;
                C3769LyS c3769LyS = r0.A01;
                r0.A00.A0F();
                InterfaceC6743NTl interfaceC6743NTl2 = c3769LyS.A04;
                if (interfaceC6743NTl2 != null) {
                    interfaceC6743NTl2.FCj();
                    return null;
                }
                return null;
            case -1491953753:
                1K1 r1 = r10.A00;
                C3769LyS c3769LyS2 = r1.A01;
                r1.A00.A0F();
                InterfaceC6743NTl interfaceC6743NTl3 = c3769LyS2.A04;
                if (interfaceC6743NTl3 != null) {
                    interfaceC6743NTl3.Ejt();
                    return null;
                }
                return null;
            case -1048037474:
                7Bs.A1G(r10, obj);
                return null;
            case -1047175806:
                1K1 r2 = r10.A00;
                C3769LyS c3769LyS3 = r2.A01;
                1PS r4 = r2.A00;
                C3769LyS c3769LyS4 = c3769LyS3;
                FbUserSession fbUserSession = c3769LyS4.A01;
                InterfaceC6743NTl interfaceC6743NTl4 = c3769LyS4.A04;
                int iA1U = 18m.A1U(r4, fbUserSession);
                ecO eco = (ecO) 1Q0.A00(r4.A0B, 487).orNull();
                if (eco != null) {
                    eco.A01(fbUserSession, "resume_game", "top_bar");
                }
                elT eltA04 = A04(r4);
                if (eltA04 != null) {
                    elT.A04(eltA04, css.A00(372), 18j.A00(359));
                }
                if (r4.A01 != null) {
                    r4.A0R(new 2of(new Object[iA1U], 2), C3769LyS.class, "updateState:InstantGameArcadeNavBarComponent.onContinueClicked");
                }
                if (interfaceC6743NTl4 != null) {
                    interfaceC6743NTl4.EWf();
                    return null;
                }
                return null;
            case -1005641366:
                1K1 r3 = r10.A00;
                C3769LyS c3769LyS5 = r3.A01;
                1PS r5 = r3.A00;
                C3769LyS c3769LyS6 = c3769LyS5;
                C3807Lz4 c3807Lz4 = (C3807Lz4) Fv5.A0J(r5);
                FbUserSession fbUserSession2 = c3769LyS6.A01;
                InterfaceC6743NTl interfaceC6743NTl5 = c3769LyS6.A04;
                boolean z = c3807Lz4.A03;
                csz.A0q(fbUserSession2, 1);
                1DT r6 = 1Q0.A00(r5.A0B, 487);
                if (!z) {
                    ecO eco2 = (ecO) r6.orNull();
                    if (eco2 != null) {
                        eco2.A01(fbUserSession2, "take_screenshot", "nav_menu_screenshot_button");
                    }
                    if (interfaceC6743NTl5 != null) {
                        if (r5.A01 != null) {
                            r5.A0R(Fv6.A0I(true, 0), C3769LyS.class, "updateState:InstantGameArcadeNavBarComponent.toggleIsScreenshotIconClicked");
                        }
                        interfaceC6743NTl5.F3X(new C5848MwX(r5));
                        return null;
                    }
                }
                return null;
            case -42760930:
                1K1 r7 = r10.A00;
                C3769LyS c3769LyS7 = r7.A01;
                1PS r8 = r7.A00;
                C3769LyS c3769LyS8 = c3769LyS7;
                FbUserSession fbUserSession3 = c3769LyS8.A01;
                InterfaceC6743NTl interfaceC6743NTl6 = c3769LyS8.A04;
                boolean zA1Q = 18m.A1Q(r8, fbUserSession3);
                ecO eco3 = (ecO) 1Q0.A00(r8.A0B, 487).orNull();
                if (eco3 != null) {
                    eco3.A01(fbUserSession3, "open_arcade", "nav_menu_controller_button");
                }
                elT eltA05 = A04(r8);
                if (eltA05 != null) {
                    elT.A04(eltA05, "exit", "exit_icon");
                }
                if (r8.A01 != null) {
                    r8.A0R(new 2of(new Object[0], zA1Q ? 1 : 0), C3769LyS.class, "updateState:InstantGameArcadeNavBarComponent.onGameIconClicked");
                }
                if (interfaceC6743NTl6 != null) {
                    interfaceC6743NTl6.ENy();
                    return null;
                }
                return null;
            case 1278303427:
                InterfaceC6743NTl interfaceC6743NTlA05 = A05(r10);
                if (interfaceC6743NTlA05 != null) {
                    interfaceC6743NTlA05.Eyy();
                    return null;
                }
                return null;
            case 1577686927:
                InterfaceC6743NTl interfaceC6743NTlA06 = A05(r10);
                if (interfaceC6743NTlA06 != null) {
                    interfaceC6743NTlA06.Eyz();
                    return null;
                }
                return null;
            case 1941584776:
                InterfaceC6743NTl interfaceC6743NTlA07 = A05(r10);
                if (interfaceC6743NTlA07 != null) {
                    interfaceC6743NTlA07.Eyx();
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    public void A14(1PS r2, 2vS r3) {
        C3807Lz4 c3807Lz4 = (C3807Lz4) r3;
        c3807Lz4.A02 = !this.A0D;
        c3807Lz4.A01 = false;
        c3807Lz4.A03 = false;
        c3807Lz4.A00 = 0;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A04, this.A01, Boolean.valueOf(this.A08), this.A07, Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B), this.A06, Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D), this.A05, this.A02, this.A03};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
