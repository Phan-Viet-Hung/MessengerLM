package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6587NNk extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final boolean A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6587NNk(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, boolean z) {
        super(1);
        this.$t = i;
        this.A03 = obj4;
        this.A04 = obj;
        this.A06 = obj3;
        this.A05 = obj2;
        this.A07 = z;
        this.A02 = obj5;
        this.A00 = obj6;
        this.A01 = obj7;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:109:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:114:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:121:0x04e8  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        Object obj2;
        boolean z;
        boolean z2;
        boolean z3;
        Function1 function1;
        Drawable drawable;
        switch (this.$t) {
            case 0:
                2J3 r9 = (2J3) obj;
                csz.A0q(r9, 0);
                if (this.A07) {
                    2JS r20 = 2JS.A04;
                    2JR r21 = 2JR.A03;
                    20X r7 = 1Rt.A02;
                    long jA0D = 2J6.A0D();
                    1Rt r12 = Fv4.A0N((1PX) this.A01, Fv4.A0S(r7, jA0D));
                    Object obj3 = this.A05;
                    C2754Li2 c2754Li2 = (C2754Li2) this.A06;
                    MC0 mc0 = MC0.REACTION_PRACTICE;
                    if (obj3 == mc0) {
                        r12 = C6614NOl.A00(Fv7.A0a(r12, 2ZT.A0I(r9, 2132020889)), c2754Li2, 57);
                    }
                    ArrayList arrayListA0z = 001.A0z();
                    arrayListA0z.add(obj3 == MC0.REACTION_FEEDBACK ? new C3231Lpj("❤", 28.0f) : Fv6.A0k(1i4.A41, 1zw.A07, Fv7.A0V(r7), 2HT.A0K, c2754Li2.A01));
                    2JV r13 = new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r20, r21, (5tT) null, (String) null, arrayListA0z, false);
                    List list = r9.A01;
                    Fv4.A1E(r13, r9, (String) null, list);
                    if (obj3 != mc0) {
                        1Rt r11 = 2Jv.A03(AbstractC1601L6u.A0S((1PX) this.A02, 20Y.A0D(5H5.A06((1PX) this.A04, 5H5.A05((1PX) this.A03, 2QL.A0I(2QL.A06(r7), 1S9.A05(-8.0f), Fv5.A0l()))), -15.5f)));
                        ArrayList arrayListA0z2 = 001.A0z();
                        arrayListA0z2.add(new C3231Lpj("❤", 34.0f));
                        Fv4.A1E(new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), r9, (String) null, list);
                    } else {
                        1Rt r14 = 2Jv.A03(20Y.A0b(5H5.A06((1PX) this.A00, 2QL.A0C(2QL.A06(2H1.A0E(r7, jA0D)), Fv6.A0u(-36))), false));
                        ArrayList arrayListA0z3 = 001.A0z();
                        arrayListA0z3.add(Fv6.A0k(1i4.A0i, 1zw.A07, Fv4.A0S(r7, 2J6.A0A()), 2HT.A0J, c2754Li2.A01));
                        Fv4.A1E(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r21, (5tT) null, (String) null, arrayListA0z3, false), r9, (String) null, list);
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                C4343MLo c4343MLo = (C4343MLo) obj;
                csz.A0q(c4343MLo, 0);
                C3191Lp5 c3191Lp5 = (C3191Lp5) this.A06;
                long j = c3191Lp5.A05;
                String str = c3191Lp5.A0B.A02;
                Lc3 lc3 = c4343MLo.A05;
                float f = c4343MLo.A00;
                float f2 = c4343MLo.A01;
                float f3 = c4343MLo.A04;
                long jA04 = Fv3.A04(c3191Lp5.A04);
                boolean z4 = c4343MLo.A0C;
                boolean z5 = c4343MLo.A0D;
                boolean z6 = c3191Lp5.A0K;
                int i = 0;
                if (!z4 && z6) {
                    i = 30;
                }
                boolean z7 = c4343MLo.A0B;
                boolean z8 = c4343MLo.A0A;
                Function0 function0 = c4343MLo.A06;
                MigColorScheme migColorScheme = c3191Lp5.A0C;
                FbUserSession fbUserSession = c3191Lp5.A07;
                boolean z9 = c3191Lp5.A0M;
                Function0 function2 = c3191Lp5.A0D;
                Function0 function3 = c3191Lp5.A0E;
                Function1 function4 = c3191Lp5.A0I;
                long j2 = c3191Lp5.A06;
                float f4 = c3191Lp5.A00;
                KfH kfH = new KfH(c3191Lp5.A08, 27);
                C4612MWl c4612MWl = (C4612MWl) this.A00;
                C6616NOn c6616NOn = new C6616NOn(c4343MLo, (Function1) this.A03, 48);
                C6616NOn c6616NOn2 = new C6616NOn(c4343MLo, (Function1) this.A02, 49);
                C6616NOn c6616NOn3 = new C6616NOn(c4343MLo, (Function1) this.A01, 50);
                fum fumVar = (fum) this.A04;
                boolean z10 = this.A07;
                boolean zA1Z = ANS.A1Z(str, lc3);
                csz.A0q(function0, 12);
                Dhi.A19(c4612MWl, migColorScheme);
                csz.A0q(fbUserSession, 15);
                Dhm.A0w(17, function2, function3, function4);
                csz.A0q(fumVar, 23);
                QqJ qqJ = new QqJ();
                qqJ.A07 = j;
                qqJ.A0C = str;
                qqJ.A09 = lc3;
                qqJ.A00 = f;
                qqJ.A01 = f2;
                qqJ.A03 = f3;
                qqJ.A05 = jA04;
                qqJ.A0R = z4;
                qqJ.A0S = z5;
                qqJ.A04 = i;
                qqJ.A0P = z7;
                qqJ.A0N = z8;
                qqJ.A0F = function0;
                qqJ.A0A = c4612MWl;
                qqJ.A0B = migColorScheme;
                qqJ.A08 = fbUserSession;
                qqJ.A0O = z9;
                qqJ.A0D = function2;
                qqJ.A0E = function3;
                qqJ.A0K = function4;
                qqJ.A0J = c6616NOn;
                qqJ.A0I = c6616NOn2;
                qqJ.A0H = c6616NOn3;
                qqJ.A0L = fumVar;
                qqJ.A0M = zA1Z;
                qqJ.A0Q = z10;
                qqJ.A0G = kfH;
                qqJ.A06 = j2;
                qqJ.A02 = f4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3191Lp5.A0N ? new 2IM(3cq.A00(20Y.A0c(2QL.A0J(2QL.A06(Fv6.A0K(Fv5.A0P(1Rt.A02, c3191Lp5.A04), c3191Lp5.A04)), Fv7.A0w(c4343MLo.A03), Fv7.A0w(c4343MLo.A02)), false), new Fvj(58)), (2JS) null, (2JR) null, L89.A00(qqJ, c3191Lp5, c4343MLo, 33)) : qqJ;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Object obj4 = this.A03;
                if (obj4 != null && (drawable = (Drawable) this.A04) != null) {
                    2Gk r4 = (2Gk) this.A05;
                    StatusElementType statusElementType = StatusElementType.MUSIC;
                    ady adyVar = obj4 == statusElementType ? ady.AEK : ady.AG0;
                    int i2 = obj4 == statusElementType ? 2132038421 : 2132038426;
                    2JS r10 = 2JS.A04;
                    2JR r15 = 2JR.A03;
                    1Rt r5 = AbstractC1602L6v.A0Z(drawable, 1Rt.A02, 2J6.A0N());
                    ArrayList arrayListA0z4 = 001.A0z();
                    arrayListA0z4.add(new C1834LHb(adyVar, EnumC4248MHx.SIZE_24, EnumC4250MHz.FILLED, 1js.A09, (L78) L78.A00.A0G(2ZT.A0I(r4, i2)), MCA.ON_MEDIA, false));
                    return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r10, r15, (5tT) null, (String) null, arrayListA0z4, false);
                }
                C3607Lvo c3607Lvo = (C3607Lvo) this.A06;
                boolean z11 = this.A07;
                Function0 function5 = (Function0) this.A02;
                Function0 function6 = (Function0) this.A00;
                Function0 function7 = (Function0) this.A01;
                StatusElementModel.StatusMusicElementModel statusMusicElementModel = c3607Lvo.A0D;
                Function0 function0A03 = null;
                if (statusMusicElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                    FbUserSession fbUserSession2 = c3607Lvo.A02;
                    MigColorScheme migColorScheme2 = c3607Lvo.A09;
                    StatusElementModel.StatusMusicElementModel statusMusicElementModel2 = statusMusicElementModel;
                    C4356MMg c4356MMg = c3607Lvo.A0B;
                    C2518LdT c2518LdT = c3607Lvo.A0A;
                    csz.A0n(statusMusicElementModel);
                    if ((statusMusicElementModel instanceof StatusElementModel.StatusMusicElementModel) && statusMusicElementModel.A0K && (function1 = c3607Lvo.A0N) != null) {
                        function0A03 = C1664L9f.A03(function1, c3607Lvo, 40);
                    }
                    return new C3576LvJ(fbUserSession2, migColorScheme2, c2518LdT, c4356MMg, statusMusicElementModel2, c3607Lvo.A0E, c3607Lvo.A0F, function0A03, c3607Lvo.A0G, c3607Lvo.A0I, C6559NMh.A02(c3607Lvo, 63), c3607Lvo.A0J, c3607Lvo.A0S, c3607Lvo.A0W);
                }
                if (statusMusicElementModel instanceof StatusElementModel.StatusPhotoElementModel) {
                    return new C3591LvY(c3607Lvo.A02, (StatusElementModel.StatusPhotoElementModel) statusMusicElementModel, c3607Lvo.A0E, 60.0f, 8.0f, 1.0f);
                }
                if (statusMusicElementModel instanceof StatusElementModel.StatusActivityElementModel) {
                    C2518LdT c2518LdT2 = c3607Lvo.A0A;
                    boolean z12 = c2518LdT2.A0A;
                    if (z12 && c3607Lvo.A08 == null) {
                        throw 001.A0O("textInputHandle is required for StatusActivityElementModel");
                    }
                    StatusElementModel statusElementModel = c2518LdT2.A02;
                    StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel.StatusActivityElementModel) statusMusicElementModel;
                    boolean zAreEqual = csz.areEqual(statusElementModel != null ? statusElementModel.A01() : null, statusActivityElementModel.A06);
                    String str2 = statusActivityElementModel.A07;
                    if (str2 == null) {
                        str2 = "";
                    }
                    boolean zA0p = 002.A0p(str2.length());
                    if (!c2518LdT2.A0B && !zAreEqual && !zA0p) {
                        z = statusActivityElementModel.A09;
                    }
                    FbUserSession fbUserSession3 = c3607Lvo.A02;
                    1Pz r0 = c3607Lvo.A08;
                    C5421Mpc c5421Mpc = c3607Lvo.A0C;
                    Function1 function8 = c3607Lvo.A0Q;
                    Function1 function9 = c3607Lvo.A0O;
                    Function0 function10 = c3607Lvo.A0K;
                    Function3 function11 = c3607Lvo.A0R;
                    Function0 function12 = c3607Lvo.A0H;
                    if (zAreEqual) {
                        z2 = c3607Lvo.A0U;
                    }
                    boolean z13 = c3607Lvo.A0T;
                    boolean z14 = c2518LdT2.A0C;
                    C6611NOi c6611NOiA03 = z11 ? C6611NOi.A03(c3607Lvo, 23) : null;
                    if (z12) {
                        z3 = c2518LdT2.A0G;
                    }
                    C6559NMh c6559NMhA02 = C6559NMh.A02(c3607Lvo, 64);
                    csz.A0n(fbUserSession3);
                    4HX.A1N(function8, function9, function10);
                    csz.A0q(function5, 14);
                    Dhl.A1G(function6, function7);
                    C3617Lvy c3617Lvy = new C3617Lvy();
                    c3617Lvy.A01 = fbUserSession3;
                    c3617Lvy.A04 = statusActivityElementModel;
                    c3617Lvy.A02 = r0;
                    c3617Lvy.A03 = c5421Mpc;
                    c3617Lvy.A0D = function8;
                    c3617Lvy.A0B = function9;
                    c3617Lvy.A0A = function10;
                    c3617Lvy.A0E = function11;
                    c3617Lvy.A09 = function12;
                    c3617Lvy.A00 = 60;
                    c3617Lvy.A0H = z;
                    c3617Lvy.A0F = z2;
                    c3617Lvy.A0G = z13;
                    c3617Lvy.A0I = z14;
                    c3617Lvy.A07 = function5;
                    c3617Lvy.A05 = function6;
                    c3617Lvy.A06 = function7;
                    c3617Lvy.A0C = c6611NOiA03;
                    c3617Lvy.A0J = z3;
                    c3617Lvy.A08 = c6559NMhA02;
                    obj2 = c3617Lvy;
                } else if (statusMusicElementModel instanceof StatusElementModel.StatusLocationElementModel) {
                    StatusElementModel.StatusLocationElementModel statusLocationElementModel = (StatusElementModel.StatusLocationElementModel) statusMusicElementModel;
                    csz.A0n(statusLocationElementModel);
                    C2626Lfx c2626Lfx = new C2626Lfx();
                    c2626Lfx.A00 = statusLocationElementModel;
                    obj2 = c2626Lfx;
                } else {
                    if (statusMusicElementModel instanceof StatusElementModel.StatusGifElementModel) {
                        return new C3520LuP((StatusElementModel.StatusGifElementModel) statusMusicElementModel, c3607Lvo.A0E, 60.0f, 8.0f, 1.0f);
                    }
                    if (!(statusMusicElementModel instanceof StatusElementModel$StatusAudioElementModel)) {
                        if (statusMusicElementModel instanceof StatusElementModel.StatusEmojiElementModel) {
                            throw 001.A0O("Emoji element should not be rendered as a regular element");
                        }
                        throw 18k.A1A();
                    }
                    if (!c3607Lvo.A0S) {
                        return new C3530LuZ((StatusElementModel$StatusAudioElementModel) statusMusicElementModel, null, 0.0f, false, false, false);
                    }
                    FbUserSession fbUserSession4 = c3607Lvo.A02;
                    StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = (StatusElementModel$StatusAudioElementModel) statusMusicElementModel;
                    C4356MMg c4356MMg2 = c3607Lvo.A0B;
                    Function0 function13 = c3607Lvo.A0J;
                    C4356MMg c4356MMg3 = function13 == null ? c4356MMg2 : null;
                    Function0 function14 = c3607Lvo.A0G;
                    C6559NMh c6559NMhA03 = C6559NMh.A02(c3607Lvo, 65);
                    boolean z15 = c3607Lvo.A0W;
                    C2518LdT c2518LdT3 = c3607Lvo.A0A;
                    boolean z16 = c2518LdT3.A0A;
                    function0A03 = 18m.A1V(c3607Lvo.A0F, true) ? function13 : null;
                    Long l = c2518LdT3.A05;
                    C5326MmW c5326MmW = c3607Lvo.A0E;
                    csz.A0n(fbUserSession4);
                    csz.A0q(statusElementModel$StatusAudioElementModel, 1);
                    C3563Lv6 c3563Lv6 = new C3563Lv6();
                    c3563Lv6.A00 = fbUserSession4;
                    c3563Lv6.A02 = statusElementModel$StatusAudioElementModel;
                    c3563Lv6.A01 = c4356MMg3;
                    c3563Lv6.A05 = function14;
                    c3563Lv6.A07 = c6559NMhA03;
                    c3563Lv6.A09 = z15;
                    c3563Lv6.A08 = z16;
                    c3563Lv6.A06 = function0A03;
                    c3563Lv6.A04 = l;
                    c3563Lv6.A03 = c5326MmW;
                    obj2 = c3563Lv6;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj2;
            default:
                Uic uic = (Uic) obj;
                csz.A0n(uic);
                2np r1 = (2np) this.A02;
                String str3 = (String) Fv3.A0u(r1);
                r1.A03(uic.A00());
                GbE gbE = (GbE) this.A06;
                HnL hnL = gbE.A0F;
                ImmutableList immutableList = gbE.A0G;
                FbUserSession fbUserSession5 = (FbUserSession) this.A01;
                String strA00 = uic.A00();
                2Vu r6 = (2Vu) this.A00;
                2Vu r8 = (2Vu) this.A04;
                boolean z17 = this.A07;
                Function0 function15 = (Function0) this.A03;
                csz.A0n(str3);
                if (str3.length() == 0 && strA00.length() > 0 && function15 != null) {
                    function15.invoke();
                }
                if (strA00.length() > 0) {
                    hnL.Fc8(fbUserSession5, new HWn(r6, gbE, 2), strA00, z17 ? H1w.A00 : QJZ.A00);
                } else {
                    GbE.A04(r6, immutableList);
                }
                if (!strA00.equals(r8.getValue())) {
                    NOJ.A00(r8, strA00, 12);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
