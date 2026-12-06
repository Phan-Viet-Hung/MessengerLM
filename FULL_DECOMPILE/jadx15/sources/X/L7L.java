package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.closefriendsfeed.components.CloseFriendsFeedGalleryCounterVisibilityState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7L extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7L(C4022M8t c4022M8t, AbstractC4272MIv abstractC4272MIv, int i, boolean z) {
        super(1);
        this.$t = i;
        if (10 - i != 0) {
            this.A00 = abstractC4272MIv;
            this.A01 = c4022M8t;
        } else {
            this.A01 = c4022M8t;
            this.A00 = abstractC4272MIv;
        }
        this.A02 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:139:0x034e  */
    /* JADX WARN: Code duplicated, block: B:192:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:194:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0487 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0197 A[PHI: r2
      0x0197: PHI (r2v47 X.LCy) = (r2v45 X.LCy), (r2v49 X.LCy) binds: [B:63:0x018e, B:47:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x019c A[PHI: r3
      0x019c: PHI (r3v24 X.M8t) = (r3v23 X.M8t), (r3v27 X.M8t) binds: [B:57:0x0177, B:41:0x0138] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        7HS r12;
        int i;
        Integer numValueOf;
        boolean z;
        int i2;
        FeedbackMedia feedbackMedia;
        C4022M8t c4022M8t;
        C1746LCy c1746LCy;
        int i3;
        int i4;
        switch (this.$t) {
            case 0:
                1Rz r0 = (1Rz) obj;
                csz.A0q(r0, 0);
                C3130Lo6 c3130Lo6 = (C3130Lo6) this.A01;
                02y r4 = MQZ.A00(c3130Lo6.A02.A00, c3130Lo6.A03);
                String str = (String) r4.first;
                String str2 = (String) r4.second;
                if (str.length() > 0 || str2.length() > 0) {
                    long j = C3526LuV.A06;
                    r0.A00(new C3526LuV(c3130Lo6.A03, null, C6557NMf.A02(c3130Lo6, 15), false, false, false));
                }
                r0.A00(new C3412Lse(c3130Lo6.A01, c3130Lo6.A03, c3130Lo6.A04, (Function0) this.A00, this.A02, c3130Lo6.A0A));
                String strA00 = AbstractC4450MQa.A00(c3130Lo6.A03, 4HW.A14(r0));
                if (strA00 == null) {
                    i4 = c3130Lo6.A08 ? 2132017245 : 2132017244;
                }
                AbstractC1602L6v.A1G(c3130Lo6.A03, r0, strA00, i4);
                AbstractC1601L6u.A1O(c3130Lo6.A03, r0);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                MZN mzn = (MZN) obj;
                csz.A0q(mzn, 0);
                Xfy.A05(mzn.A00(), (MigColorScheme) this.A00, (CharSequence) null, (Function0) null, (Function1) this.A01, this.A02, false);
                return 001.A0M();
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int iA00 = 001.A00(obj);
                C3461LtR c3461LtR = (C3461LtR) this.A01;
                if (QJb.A13(c3461LtR.A02, iA00) != null) {
                    Function0 function0 = c3461LtR.A04;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    if (this.A02) {
                        ((CloseFriendsFeedGalleryCounterVisibilityState) this.A00).A01.G16(Unit.INSTANCE);
                    }
                }
                return Unit.INSTANCE;
            case 3:
                if (!this.A02) {
                    ((C3167Loh) this.A01).A09.invoke(this.A00);
                }
                return Unit.INSTANCE;
            case 4:
                C2444LcB c2444LcB = (C2444LcB) this.A00;
                C3628LwA c3628LwA = (C3628LwA) this.A01;
                MigColorScheme migColorScheme = c3628LwA.A02;
                Locale locale = c3628LwA.A08;
                boolean z2 = this.A02;
                boolean z3 = c3628LwA.A0J;
                boolean z4 = c3628LwA.A0Q;
                boolean z5 = c3628LwA.A0L;
                C6524NKy c6524NKy = z5 ? new C6524NKy(7, c2444LcB, c3628LwA, z2) : null;
                18m.A1A(c2444LcB, migColorScheme, locale);
                C3102Lne c3102Lne = new C3102Lne();
                c3102Lne.A00 = c2444LcB;
                c3102Lne.A01 = migColorScheme;
                c3102Lne.A02 = locale;
                c3102Lne.A07 = z2;
                c3102Lne.A05 = z3;
                c3102Lne.A08 = z4;
                c3102Lne.A06 = z5;
                c3102Lne.A04 = c6524NKy;
                c3102Lne.A03 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3102Lne;
            case 5:
                C2453LcK c2453LcK = (C2453LcK) this.A00;
                C3628LwA c3628LwA2 = (C3628LwA) this.A01;
                MigColorScheme migColorScheme2 = c3628LwA2.A02;
                Locale locale2 = c3628LwA2.A08;
                boolean z6 = this.A02;
                boolean z7 = !c3628LwA2.A0K;
                boolean z8 = c3628LwA2.A0Q;
                C6524NKy c6524NKy2 = c3628LwA2.A0L ? new C6524NKy(8, c2453LcK, c3628LwA2, z6) : null;
                18m.A1A(c2453LcK, migColorScheme2, locale2);
                C3081LnJ c3081LnJ = new C3081LnJ();
                c3081LnJ.A00 = c2453LcK;
                c3081LnJ.A01 = migColorScheme2;
                c3081LnJ.A02 = locale2;
                c3081LnJ.A05 = z6;
                c3081LnJ.A07 = z7;
                c3081LnJ.A06 = z8;
                c3081LnJ.A04 = c6524NKy2;
                c3081LnJ.A03 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3081LnJ;
            case 6:
                1RE r5 = AbstractC1601L6u.A0j(obj);
                L7J l7j = (L7J) this.A01;
                L7H.A03(r5, l7j, ANR.A1b(l7j.A03), 67);
                2Ks.A03(l7j.A01, r5, new L7C(3));
                2Ks.A03(l7j.A00, r5, new L7C(4));
                r5.A02(new L7P(4, l7j, this.A02), new Object[]{Boolean.valueOf(l7j.A04), l7j.A02});
                return Unit.INSTANCE;
            case 7:
                c4022M8t = (C4022M8t) this.A01;
                C1745LCx c1745LCx = c4022M8t.A0B;
                if (c1745LCx == null) {
                    csz.A0x("editViewModel");
                    throw 0S4.createAndThrow();
                }
                NRF nrf = c1745LCx.A01;
                if (nrf != null) {
                    C6086N1k.A00((C6086N1k) nrf, "back_button_tap");
                }
                if (this.A00 instanceof C3937M5c) {
                    c4022M8t.A06.A04.A0V();
                    c1746LCy = c4022M8t.A0A;
                    if (c1746LCy == null) {
                        AbstractC1600L6t.A1B();
                        throw 0S4.createAndThrow();
                    }
                    if (this.A02) {
                        c1746LCy.A0E();
                    } else {
                        i3 = 132;
                        L82.A04(c4022M8t, i3);
                    }
                } else {
                    c4022M8t.A0M();
                }
                return Unit.INSTANCE;
            case 8:
                c4022M8t = (C4022M8t) this.A01;
                C1745LCx c1745LCx2 = c4022M8t.A0B;
                if (c1745LCx2 == null) {
                    csz.A0x("editViewModel");
                    throw 0S4.createAndThrow();
                }
                NRF nrf2 = c1745LCx2.A01;
                if (nrf2 != null) {
                    C6086N1k.A00((C6086N1k) nrf2, "back_button_tap");
                }
                if (this.A00 instanceof C3937M5c) {
                    c4022M8t.A06.A04.A0V();
                    c1746LCy = c4022M8t.A0A;
                    if (c1746LCy == null) {
                        AbstractC1600L6t.A1B();
                        throw 0S4.createAndThrow();
                    }
                    if (this.A02) {
                        c1746LCy.A0E();
                    } else {
                        i3 = 133;
                        L82.A04(c4022M8t, i3);
                    }
                } else {
                    c4022M8t.A0M();
                }
                return Unit.INSTANCE;
            case 9:
                boolean z9 = this.A02;
                C4022M8t c4022M8t2 = (C4022M8t) this.A01;
                ImagineEditParams imagineEditParams = c4022M8t2.A0D;
                ImagineFeature imagineFeature = imagineEditParams.A03;
                boolean z10 = true;
                if (imagineFeature != ImagineFeature.EDIT_BACKGROUND && imagineFeature != ImagineFeature.EDIT_BACKDROP) {
                    MediaEditParams mediaEditParams = imagineEditParams.A05;
                    if ((mediaEditParams != null ? mediaEditParams.A02 : null) == 0Rv.A00) {
                        z10 = imagineEditParams.A0G;
                    } else {
                        C1745LCx c1745LCx3 = c4022M8t2.A0B;
                        if (c1745LCx3 == null) {
                            csz.A0x("editViewModel");
                            throw 0S4.createAndThrow();
                        }
                        MediaEditParams mediaEditParams2 = c1745LCx3.A06;
                        if ((mediaEditParams2 != null ? mediaEditParams2.A02 : null) != 0Rv.A01) {
                            z10 = imagineEditParams.A0G;
                        } else if (!imagineEditParams.A0G || !C5340Mmk.A08(((MmD) c4022M8t2).A01)) {
                            z10 = false;
                        }
                    }
                }
                boolean zA1X = false;
                if (c4022M8t2.A0C.A0X) {
                    C3916M4g c3916M4g = C3916M4g.A00;
                    zA1X = HqD.A1X(1B2.A09(), 36318887700412476L);
                }
                boolean zA1W = 001.A1W(c4022M8t2.A0C.A06, ImagineFeature.EDIT_BACKDROP);
                C1745LCx c1745LCx4 = c4022M8t2.A0B;
                if (c1745LCx4 == null) {
                    csz.A0x("editViewModel");
                    throw 0S4.createAndThrow();
                }
                boolean zA04 = C5340Mmk.A04();
                C6570NMs c6570NMsA00 = c4022M8t2.A0W ? C6570NMs.A00(this.A00, c4022M8t2, 22) : null;
                C3090LnS c3090LnS = new C3090LnS();
                c3090LnS.A03 = z9;
                c3090LnS.A05 = z10;
                c3090LnS.A02 = zA1X;
                c3090LnS.A07 = true;
                c3090LnS.A04 = zA1W;
                c3090LnS.A00 = c1745LCx4;
                c3090LnS.A06 = zA04;
                c3090LnS.A01 = c6570NMsA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3090LnS;
            case 10:
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj;
                if (feedbackSuggestionPreviewState != null && (feedbackMedia = feedbackSuggestionPreviewState.A00) != null) {
                    C4022M8t c4022M8t3 = (C4022M8t) this.A01;
                    AbstractC4272MIv abstractC4272MIv = (AbstractC4272MIv) this.A00;
                    boolean z11 = this.A02;
                    C1746LCy c1746LCy2 = c4022M8t3.A0A;
                    if (c1746LCy2 == null) {
                        AbstractC1600L6t.A1B();
                        throw 0S4.createAndThrow();
                    }
                    String str3 = feedbackMedia.A01;
                    String str4 = feedbackMedia.A02;
                    ImagineGeneratedMedia imagineGeneratedMedia = ((C3948M5n) abstractC4272MIv).A00;
                    c1746LCy2.A0F(new N2Z(imagineGeneratedMedia.A00, imagineGeneratedMedia.A01, str3, str4, imagineGeneratedMedia.A0A, feedbackMedia.A03, feedbackMedia.A04, 0, 1, z11), false);
                }
                return Unit.INSTANCE;
            case 11:
                AbstractC4272MIv abstractC4272MIv2 = (AbstractC4272MIv) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia2 = ((C3948M5n) abstractC4272MIv2).A00;
                C4022M8t c4022M8t4 = (C4022M8t) this.A01;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewStateA00 = MTS.A00(imagineGeneratedMedia2, c4022M8t4.A0C.A04.value);
                boolean z12 = this.A02;
                C6604NOb c6604NOb = new C6604NOb(c4022M8t4, 16, z12);
                C6604NOb c6604NOb2 = new C6604NOb(c4022M8t4, 17, z12);
                L7L l7l = new L7L(c4022M8t4, abstractC4272MIv2, 10, z12);
                boolean zA05 = C5340Mmk.A04();
                C2963LlP c2963LlP = new C2963LlP();
                c2963LlP.A00 = feedbackSuggestionPreviewStateA00;
                c2963LlP.A03 = c6604NOb;
                c2963LlP.A02 = c6604NOb2;
                c2963LlP.A01 = l7l;
                c2963LlP.A04 = zA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2963LlP;
            case 12:
                65P r1 = (65P) obj;
                csz.A0q(r1, 0);
                boolean z13 = this.A02;
                C3139LoF c3139LoF = (C3139LoF) this.A01;
                1Rt r3 = 2H1.A02(c3139LoF.A01);
                if (!z13) {
                    r3 = Fv7.A0R(new G2i(r1.Fzs(2J6.A0G())), AbstractC5346Mmq.A0H(r1, r3, MGY.A3N, null));
                }
                2Vu r10 = (2Vu) this.A00;
                ArrayList arrayListA0z = 001.A0z();
                int iA0B = 0;
                for (Object obj2 : c3139LoF.A07) {
                    int i5 = iA0B + 1;
                    if (iA0B < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    EnumC4147MDq enumC4147MDq = (EnumC4147MDq) obj2;
                    if (iA0B > 0 && !z13) {
                        arrayListA0z.add(new 2JV(AbstractC5346Mmq.A0H(r1, Fv5.A0U(Fv3.A0T(), 1), MGY.A1N, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    1Rt r16 = 2H1.A0W(1Rt.A02, Fv5.A0m());
                    if (z13) {
                        int iOrdinal = enumC4147MDq.ordinal();
                        if (iOrdinal == 1) {
                            r12 = 7HS.A2B;
                        } else if (iOrdinal == 0) {
                            r12 = 7HS.A2C;
                        } else {
                            r12 = enumC4147MDq.icon;
                        }
                    } else {
                        r12 = enumC4147MDq.icon;
                    }
                    if (z13) {
                        int iOrdinal2 = enumC4147MDq.ordinal();
                        if (iOrdinal2 == 1) {
                            i = 2132026288;
                        } else if (iOrdinal2 == 2) {
                            i = 2132026286;
                        } else {
                            i = enumC4147MDq.titleRes;
                        }
                    } else {
                        i = enumC4147MDq.titleRes;
                    }
                    boolean zA1W2 = 001.A1W(enumC4147MDq, r10.getValue());
                    if (z13) {
                        int iOrdinal3 = enumC4147MDq.ordinal();
                        if (iOrdinal3 == 1) {
                            i2 = 2132026290;
                        } else if (iOrdinal3 != 2) {
                            if (iOrdinal3 != 3) {
                                numValueOf = null;
                            } else {
                                i2 = 2132026291;
                            }
                            z = true;
                            if (enumC4147MDq != EnumC4147MDq.A05) {
                            }
                            C6571NMt c6571NMtA02 = C6571NMt.A02(r10, enumC4147MDq, c3139LoF, 117);
                            csz.A0q(r12, 0);
                            C3057Lmv c3057Lmv = new C3057Lmv();
                            c3057Lmv.A02 = r12;
                            c3057Lmv.A00 = i;
                            c3057Lmv.A05 = zA1W2;
                            c3057Lmv.A04 = c6571NMtA02;
                            c3057Lmv.A03 = numValueOf;
                            c3057Lmv.A06 = z;
                            c3057Lmv.A01 = r16;
                            iA0B = AbstractC1600L6t.A0B(c3057Lmv, arrayListA0z, i5);
                        } else {
                            i2 = 2132026292;
                        }
                        numValueOf = Integer.valueOf(i2);
                        z = true;
                        if (enumC4147MDq != EnumC4147MDq.A05) {
                        }
                        C6571NMt c6571NMtA03 = C6571NMt.A02(r10, enumC4147MDq, c3139LoF, 117);
                        csz.A0q(r12, 0);
                        C3057Lmv c3057Lmv2 = new C3057Lmv();
                        c3057Lmv2.A02 = r12;
                        c3057Lmv2.A00 = i;
                        c3057Lmv2.A05 = zA1W2;
                        c3057Lmv2.A04 = c6571NMtA03;
                        c3057Lmv2.A03 = numValueOf;
                        c3057Lmv2.A06 = z;
                        c3057Lmv2.A01 = r16;
                        iA0B = AbstractC1600L6t.A0B(c3057Lmv2, arrayListA0z, i5);
                    } else {
                        numValueOf = null;
                    }
                    z = false;
                    C6571NMt c6571NMtA04 = C6571NMt.A02(r10, enumC4147MDq, c3139LoF, 117);
                    csz.A0q(r12, 0);
                    C3057Lmv c3057Lmv3 = new C3057Lmv();
                    c3057Lmv3.A02 = r12;
                    c3057Lmv3.A00 = i;
                    c3057Lmv3.A05 = zA1W2;
                    c3057Lmv3.A04 = c6571NMtA04;
                    c3057Lmv3.A03 = numValueOf;
                    c3057Lmv3.A06 = z;
                    c3057Lmv3.A01 = r16;
                    iA0B = AbstractC1600L6t.A0B(c3057Lmv3, arrayListA0z, i5);
                }
                return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 13:
                java.util.Map map = (java.util.Map) obj;
                C4338MLj c4338MLjA00 = MUF.A00(85X.A00());
                java.util.Map map2 = (java.util.Map) this.A00;
                1D6 r6 = new 1D6();
                r6.putAll(map2);
                String str5 = c4338MLjA00.A04;
                if (str5 != null) {
                    r6.put("cta_label", str5);
                }
                String str6 = c4338MLjA00.A03;
                if (str6 != null) {
                    r6.put("cta_action", str6);
                }
                String str7 = c4338MLjA00.A05;
                if (str7 != null) {
                    r6.put("cta_url", str7);
                }
                1D6 r7 = r6.A06();
                boolean z14 = this.A02;
                1D6 r2 = new 1D6();
                r2.putAll(r7);
                if (z14 && map != null) {
                    r2.putAll(map);
                }
                java.util.Map mapA06 = r2.A06();
                if (mapA06.isEmpty()) {
                    mapA06 = null;
                }
                ((K1K) this.A01).A02(86s.A0F, 86t.A02, mapA06);
                return Unit.INSTANCE;
            default:
                long j2 = C3592LvZ.A06;
                65P r8 = (65P) this.A00;
                C3592LvZ.A04(r8.BMg(), 2ZT.A0I(r8, this.A02 ? 2132029900 : 2132029899));
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7L(int i, Object obj, Object obj2, boolean z) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A02 = z;
        this.A00 = obj2;
    }
}
