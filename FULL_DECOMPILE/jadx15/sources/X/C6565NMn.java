package X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.format.DateFormat;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.ComponentHost;
import com.facebook.messaging.closefriendsfeed.components.CloseFriendsFeedGalleryCounterVisibilityState;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6565NMn extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6565NMn(C5303Mly c5303Mly) {
        super(0);
        this.$t = 35;
        this.A00 = c5303Mly;
        this.A01 = true;
    }

    public static C6565NMn A00(Object obj, int i, boolean z) {
        return new C6565NMn(i, obj, z);
    }

    public static void A01(2Gk r1, Object obj, Object[] objArr, int i, boolean z) {
        2Vw.A00(r1, new C6565NMn(i, obj, z), objArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0465  */
    /* JADX WARN: Code duplicated, block: B:285:0x072b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4, 0Up {
        Function0 function0;
        ComponentHost componentHost;
        Function1 function1;
        Object objA0L;
        1js r3;
        1js r2;
        1js r0;
        Function1 function2;
        Object value;
        N13 n13;
        boolean z;
        ArrayList arrayListA02;
        C3246Lpy c3246LpyA00;
        C3246Lpy c3246LpyA01;
        C5152Mhr c5152Mhr;
        Object obj;
        Yoq yoq;
        Object objA0L2;
        2Vu r1;
        int i;
        String str;
        PlayerOrigin playerOrigin;
        String str2;
        View viewA06;
        DeterministicThreadAIViewModel deterministicThreadAIViewModel;
        C5305Mm2 c5305Mm2;
        NEU neu;
        C6403NEb c6403NEb;
        boolean z2;
        String str3;
        FriendStatusViewerDelegate friendStatusViewerDelegate;
        boolean z3;
        boolean z4;
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment;
        FbUserSession fbUserSession;
        switch (this.$t) {
            case 0:
                if (this.A01) {
                    function0 = ((C3187Lp1) this.A00).A0C;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A01) {
                    function0 = ((C3132Lo8) this.A00).A07;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (this.A01) {
                    function0 = ((C3066Ln4) this.A00).A06;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 3:
                if (this.A01) {
                    return 4MF.A00(((C2665Lgb) this.A00).A00);
                }
                return null;
            case 4:
                int iOrdinal = ((C3622Lw3) this.A00).A01.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 3 || iOrdinal == 4) {
                        if (this.A01) {
                            r3 = 1js.A1b;
                            r2 = 1js.A1d;
                            r0 = 1js.A1c;
                        } else {
                            r3 = 1js.A0M;
                            r2 = 1js.A26;
                            r0 = 1js.A22;
                        }
                    } else if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw 18k.A1A();
                        }
                        if (this.A01) {
                            r3 = 1js.A1S;
                            r2 = 1js.A1Z;
                            r0 = 1js.A1V;
                        } else {
                            r3 = 1js.A08;
                            r2 = 1js.A1i;
                            r0 = 1js.A1f;
                        }
                    } else if (this.A01) {
                        r3 = 1js.A1T;
                        r2 = 1js.A1a;
                        r0 = 1js.A1W;
                    } else {
                        r3 = 1js.A08;
                        r2 = 1js.A1j;
                        r0 = 1js.A1g;
                    }
                } else if (this.A01) {
                    r3 = 1js.A1b;
                    r2 = 1js.A1d;
                    r0 = 1js.A1c;
                } else {
                    r3 = 1js.A08;
                    r2 = 1js.A26;
                    r0 = 1js.A22;
                }
                C2396LbJ c2396LbJ = new C2396LbJ();
                c2396LbJ.A00 = r3;
                c2396LbJ.A01 = r0;
                c2396LbJ.A02 = r2;
                obj = c2396LbJ;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 5:
                ((View) this.A00).setClickable(this.A01);
                return Unit.INSTANCE;
            case 6:
                ComponentHost componentHost2 = (View) this.A00;
                boolean z5 = this.A01;
                if (componentHost2 instanceof ComponentHost) {
                    componentHost = componentHost2;
                    if (componentHost != null) {
                        componentHost.A0I = true;
                    }
                } else {
                    componentHost = null;
                }
                try {
                    componentHost2.setEnabled(z5);
                    return Unit.INSTANCE;
                } finally {
                    if (componentHost != null) {
                        componentHost.A0I = false;
                    }
                }
            case 7:
                if (this.A01) {
                    Utm.A0C.A01();
                } else {
                    LFW lfw = (LFW) this.A00;
                    FragmentActivity activity = lfw.getActivity();
                    Window window = activity != null ? activity.getWindow() : null;
                    1ww r4 = AbstractC1602L6v.A0q(lfw);
                    String str4 = r4 != null ? ((MetaAiRsysSdkRealTimeSession) r4).A0G : null;
                    if (window != null && str4 != null) {
                        Utm.A00(window, (5k1) 195.A02(16402), Utm.A0C, str4, 1F0.A02(1GE.A00));
                    }
                }
                return Unit.INSTANCE;
            case 8:
                return this.A01 ? 1iX.A26 : 1iX.A2E;
            case 9:
                if (this.A01) {
                    return null;
                }
                yoq = ((CloseFriendsFeedGalleryCounterVisibilityState) this.A00).A02;
                objA0L2 = 001.A0L();
                Dhh.A1I(yoq, objA0L2);
                return null;
            case 10:
                if (this.A01) {
                    return null;
                }
                r1 = (2Vu) this.A00;
                i = 62;
                C6608NOf.A02(r1, i);
                return null;
            case 11:
                if (this.A01 && (function1 = ((C3583LvQ) this.A00).A0M) != null) {
                    objA0L = 001.A0L();
                    function1.invoke(objA0L);
                }
                return Unit.INSTANCE;
            case 12:
                boolean z6 = this.A01;
                if (z6 && (function2 = ((C3583LvQ) this.A00).A0M) != null) {
                    18l.A1V(true, function2);
                }
                return Fv3.A0K(A00(this.A00, 11, z6));
            case 13:
                ((View) this.A00).setHapticFeedbackEnabled(this.A01);
                return Unit.INSTANCE;
            case 14:
                if (!this.A01) {
                    return null;
                }
                r1 = (2Vu) this.A00;
                i = 113;
                C6608NOf.A02(r1, i);
                return null;
            case 15:
                C3469LtZ c3469LtZ = (C3469LtZ) this.A00;
                if (c3469LtZ.A08 == null || !this.A01) {
                    return null;
                }
                return new C6641NPm(c3469LtZ, 0);
            case 16:
                C3596Lvd c3596Lvd = (C3596Lvd) this.A00;
                long j = c3596Lvd.A00.A00;
                if (j > 0) {
                    Date dateA0q = Dhi.A0q(j);
                    return 02y.A00(AbstractC1602L6v.A17(DateFormat.getBestDateTimePattern(c3596Lvd.A02, "EEEEMMMd"), dateA0q, c3596Lvd.A02), AbstractC1602L6v.A17(DateFormat.getBestDateTimePattern(c3596Lvd.A02, this.A01 ? "Hm" : "hm"), dateA0q, c3596Lvd.A02));
                }
                return new 02y("", "");
            case 17:
                C3081LnJ c3081LnJ = (C3081LnJ) this.A00;
                if (c3081LnJ.A00.A00 > 0) {
                    return new SimpleDateFormat(DateFormat.getBestDateTimePattern(c3081LnJ.A02, this.A01 ? "EEEEMMMdHm" : "EEEEMMMdhm"), c3081LnJ.A02).format(Dhi.A0q(c3081LnJ.A00.A00));
                }
                return null;
            case 18:
                C3546Lup c3546Lup = (C3546Lup) this.A00;
                long j2 = c3546Lup.A00.A00;
                if (j2 > 0) {
                    Date dateA0q2 = Dhi.A0q(j2);
                    return 02y.A00(AbstractC1602L6v.A17(DateFormat.getBestDateTimePattern(c3546Lup.A02, "EEEEMMMd"), dateA0q2, c3546Lup.A02), AbstractC1602L6v.A17(DateFormat.getBestDateTimePattern(c3546Lup.A02, this.A01 ? "Hm" : "hm"), dateA0q2, c3546Lup.A02));
                }
                return new 02y("", "");
            case 19:
                ANS.A0J().A06(new NAS((MusicData) this.A00, this.A01), 100L);
                return Fv3.A0K(L75.A04(138));
            case 20:
                boolean z7 = this.A01;
                C3492Ltw c3492Ltw = (C3492Ltw) this.A00;
                InterfaceC6737NTf interfaceC6737NTf = c3492Ltw.A0A;
                if (z7) {
                    interfaceC6737NTf.Er1();
                } else {
                    interfaceC6737NTf.Er0();
                }
                4ax r10 = c3492Ltw.A08;
                GDF gdf = c3492Ltw.A09;
                8eU r5 = gdf.A03;
                Integer num = gdf.A0A;
                UAF uaf = gdf.A04;
                boolean z8 = gdf.A0C;
                long j3 = c3492Ltw.A06.A05;
                long jA0H = AbstractC1602L6v.A0H(gdf);
                long j4 = c3492Ltw.A06.A07;
                2bM r6 = 2bM.A09;
                2bQ r8 = 2bQ.A07;
                2lG r7 = 2lG.A1W;
                GDF gdf2 = c3492Ltw.A09;
                4ax.A06(r7, r5, r6, uaf, r8, gdf2.A00(), r10, num, gdf2.A00, j3, jA0H, j4, z8, gdf2.A0B);
                return Unit.INSTANCE;
            case 21:
                C5292Mlm c5292Mlm = (C5292Mlm) this.A00;
                boolean z9 = this.A01;
                c5292Mlm.A0T = z9;
                if (!z9) {
                    if (!c5292Mlm.A0X) {
                        return null;
                    }
                    c5292Mlm.A0X = false;
                    c5292Mlm.A06 = 7tW.A09;
                    if (c5292Mlm.A0J.getValue() != EnumC4095MBp.PAUSED) {
                        return null;
                    }
                    C5292Mlm.A01(c5292Mlm);
                    return null;
                }
                Yoq yoq2 = c5292Mlm.A0J;
                EnumC4095MBp enumC4095MBp = (EnumC4095MBp) yoq2.getValue();
                MS1 ms1 = MS1.$redex_init_class;
                int iOrdinal2 = enumC4095MBp.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 3) {
                    return null;
                }
                if (iOrdinal2 == 1) {
                    c5292Mlm.A0X = true;
                    Dhh.A1I(yoq2, EnumC4095MBp.PAUSED);
                    StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = c5292Mlm.A05;
                    if (statusElementModel$StatusAudioElementModel == null) {
                        return null;
                    }
                    C5292Mlm.A03(c5292Mlm, statusElementModel$StatusAudioElementModel);
                    return null;
                }
                if (iOrdinal2 != 2) {
                    throw 18k.A1A();
                }
                c5292Mlm.A0X = true;
                c5292Mlm.A04();
                Dhh.A1I(c5292Mlm.A0J, EnumC4095MBp.PAUSED);
                StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel2 = c5292Mlm.A05;
                if (statusElementModel$StatusAudioElementModel2 != null) {
                    C5292Mlm.A03(c5292Mlm, statusElementModel$StatusAudioElementModel2);
                }
                str = c5292Mlm.A09;
                playerOrigin = c5292Mlm.A07;
                NotesMusicGrootComponent.Companion.A00(playerOrigin, str);
                return null;
            case 22:
                if (!this.A01) {
                    return null;
                }
                C3604Lvl c3604Lvl = (C3604Lvl) this.A00;
                2Qp r9 = C3604Lvl.A0L;
                int i2 = c3604Lvl.A0I ? -1 : 452984831;
                LAU lau = new LAU();
                lau.A00 = i2;
                Paint paintA0A = AbstractC1601L6u.A0A();
                paintA0A.setColor(i2);
                AbstractC1600L6t.A1K(paintA0A);
                lau.A01 = paintA0A;
                obj = lau;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 23:
                boolean z10 = this.A01;
                MMI mmi = (MMI) this.A00;
                Fuk fuk = mmi.A0D;
                if (!z10) {
                    if (fuk.getValue() != EnumC4096MBq.PAUSED || (str2 = mmi.A09) == null) {
                        return null;
                    }
                    Tk1.A07.A07(mmi.A06, (Integer) null, str2);
                    return null;
                }
                int iOrdinal3 = ((EnumC4096MBq) fuk.getValue()).ordinal();
                if (iOrdinal3 != 0) {
                    if (iOrdinal3 != 2) {
                        return null;
                    }
                    yoq = mmi.A0C;
                    objA0L2 = EnumC4096MBq.PAUSED;
                    Dhh.A1I(yoq, objA0L2);
                    return null;
                }
                Dhh.A1I(mmi.A0C, EnumC4096MBq.PAUSED);
                str = mmi.A09;
                if (str == null) {
                    return null;
                }
                playerOrigin = mmi.A06;
                NotesMusicGrootComponent.Companion.A00(playerOrigin, str);
                return null;
            case 24:
                if (!this.A01) {
                    function1 = ((C3605Lvm) this.A00).A0E;
                    objA0L = C3862M0u.A00;
                    function1.invoke(objA0L);
                }
                return Unit.INSTANCE;
            case 25:
                if (!this.A01) {
                    function1 = ((C3605Lvm) this.A00).A0E;
                    objA0L = C3858M0q.A00;
                    function1.invoke(objA0L);
                }
                return Unit.INSTANCE;
            case 26:
                if (!this.A01) {
                    function1 = ((C3605Lvm) this.A00).A0E;
                    objA0L = C3859M0r.A00;
                    function1.invoke(objA0L);
                }
                return Unit.INSTANCE;
            case 27:
                if (!this.A01) {
                    function1 = ((C3605Lvm) this.A00).A0E;
                    objA0L = M1B.A00;
                    function1.invoke(objA0L);
                }
                return Unit.INSTANCE;
            case 28:
                if (!this.A01) {
                    function1 = ((C3605Lvm) this.A00).A0E;
                    objA0L = C3865M0x.A00;
                    function1.invoke(objA0L);
                }
                return Unit.INSTANCE;
            case 29:
                if (!this.A01) {
                    function1 = ((C3605Lvm) this.A00).A0E;
                    objA0L = C3866M0y.A00;
                    function1.invoke(objA0L);
                }
                return Unit.INSTANCE;
            case 30:
                friendStatusViewerDelegate = (FriendStatusViewerDelegate) this.A00;
                z3 = true;
                z4 = this.A01;
                statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
                if (statusViewerBottomSheetFragment != null) {
                    try {
                        190.A03(131417);
                        fbUserSession = friendStatusViewerDelegate.A05;
                        if (fbUserSession == null) {
                            AbstractC1600L6t.A1D();
                            throw 0S4.createAndThrow();
                        }
                        C5049Mg2.A00(18l.A0E(statusViewerBottomSheetFragment), null, fbUserSession, 6V4.A02, null, null, z3, z4);
                    } catch (Exception unused) {
                    }
                }
                return Unit.INSTANCE;
            case 31:
            case 32:
            default:
                friendStatusViewerDelegate = (FriendStatusViewerDelegate) this.A00;
                z3 = false;
                z4 = this.A01;
                statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
                if (statusViewerBottomSheetFragment != null) {
                    190.A03(131417);
                    fbUserSession = friendStatusViewerDelegate.A05;
                    if (fbUserSession == null) {
                        AbstractC1600L6t.A1D();
                        throw 0S4.createAndThrow();
                    }
                    C5049Mg2.A00(18l.A0E(statusViewerBottomSheetFragment), null, fbUserSession, 6V4.A02, null, null, z3, z4);
                }
                return Unit.INSTANCE;
            case 33:
                CallerContext callerContext = C3518LuN.A05;
                Context contextA06 = Fv3.A06(this.A00);
                boolean z11 = this.A01;
                csz.A0n(contextA06);
                Configuration configurationA09 = 18l.A09(contextA06);
                csz.A0a(configurationA09);
                int i3 = z11 ? 32 : 16;
                Configuration configuration = new Configuration(configurationA09);
                if (i3 != 16 && i3 != 32) {
                    throw 0SF.A05("Unknown day / night mode: ", i3);
                }
                int i4 = configurationA09.uiMode;
                if ((i4 & 48) != i3) {
                    configuration.uiMode = (i4 & (-49)) | i3;
                }
                Drawable drawable = contextA06.createConfigurationContext(configuration).getDrawable(2132542428);
                if (drawable == null) {
                    return null;
                }
                8f4 r11 = 8f3.A04;
                8vz r12 = new 8vz(drawable);
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                C4325MKw c4325MKw = new C4325MKw();
                c4325MKw.A02 = r12;
                c4325MKw.A01 = intrinsicWidth;
                c4325MKw.A00 = intrinsicHeight;
                obj = c4325MKw;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 34:
                C3424Lsq c3424Lsq = (C3424Lsq) this.A00;
                5lx r13 = C3424Lsq.A08;
                MPK mpk = c3424Lsq.A02;
                boolean z12 = c3424Lsq.A06;
                boolean z13 = this.A01;
                MQA mqa = c3424Lsq.A01;
                boolean z14 = c3424Lsq.A07;
                MB0 mb0 = c3424Lsq.A03;
                Function1 function3 = c3424Lsq.A04;
                boolean z15 = c3424Lsq.A05;
                csz.A0n(mpk);
                csz.A0g(mqa);
                csz.A0i(mb0);
                C3088LnQ c3088LnQ = new C3088LnQ();
                c3088LnQ.A01 = mpk;
                c3088LnQ.A05 = z12;
                c3088LnQ.A07 = z13;
                c3088LnQ.A00 = mqa;
                c3088LnQ.A06 = z14;
                c3088LnQ.A02 = mb0;
                c3088LnQ.A03 = function3;
                c3088LnQ.A04 = z15;
                obj = c3088LnQ;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 35:
                C5303Mly c5303Mly = (C5303Mly) this.A00;
                boolean z16 = this.A01;
                N13 n14 = (N13) (z16 ? c5303Mly.A0D.getValue() : null);
                if (z16) {
                    MQ8 mq8 = c5303Mly.A04;
                    value = ((mq8 == null || !mq8.A08) ? c5303Mly.A0S : c5303Mly.A0Q).getValue();
                } else {
                    value = null;
                }
                N13 n15 = (N13) value;
                C4819McB c4819McB = c5303Mly.A05;
                if (c4819McB != null) {
                    String strA0j = 0SF.A0j("#{1,", "}", c4819McB.A00);
                    n13 = new N13(new C6069N0r(c4819McB, c5303Mly, strA0j), new N1R(c5303Mly, strA0j), 0Rv.A05, AbstractC1601L6u.A17(c5303Mly, 0SF.A0o("(^", strA0j, "\\s\\S.*$)")), false, false, true, false);
                } else {
                    n13 = null;
                }
                MNK mnk = c5303Mly.A06;
                return 18r.A0L(new N13[]{n14, n15, n13, null, mnk != null ? new N13(new C6067N0p(mnk, c5303Mly, 1), N13.A08, 0Rv.A0B, AbstractC1601L6u.A17(c5303Mly, "(^.*$)"), false, false, false, true) : null, (N13) (c5303Mly.A0a ? c5303Mly.A0I.getValue() : null)});
            case 36:
                if (!this.A01) {
                    return null;
                }
                ((C3464LtU) this.A00).A01.A06();
                return null;
            case 37:
                if (this.A01 || (viewA06 = ((2Gk) this.A00).A0D.A06("CanvasPromptInput")) == null) {
                    return null;
                }
                viewA06.clearFocus();
                return null;
            case 38:
                if (this.A01) {
                    C3460LtQ c3460LtQ = (C3460LtQ) this.A00;
                    long j5 = C3460LtQ.A0B;
                    c3460LtQ.A02.A06();
                    function0 = c3460LtQ.A06;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 39:
                z = true;
                if (this.A01 && QJX.A19(((C3176Loq) this.A00).A03.A04())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 40:
                C3542Lul c3542Lul = (C3542Lul) this.A00;
                List list = c3542Lul.A03.A04;
                boolean z17 = this.A01;
                arrayListA02 = 39B.A02(list);
                int iA0B = 0;
                for (Object obj2 : list) {
                    int i5 = iA0B + 1;
                    if (iA0B < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4388MNp c4388MNp = (C4388MNp) obj2;
                    C6403NEb c6403NEb2 = c3542Lul.A02;
                    boolean z18 = true;
                    boolean zA1S = ANS.A1S(iA0B, c3542Lul.A03.A04.size() - 1);
                    if (iA0B != 0) {
                        z18 = false;
                    }
                    Function1 function4 = c3542Lul.A06;
                    Function1 function5 = c3542Lul.A04;
                    csz.A0n(c4388MNp);
                    csz.A0q(c6403NEb2, 1);
                    C3093LnV c3093LnV = new C3093LnV();
                    c3093LnV.A01 = c4388MNp;
                    c3093LnV.A00 = c6403NEb2;
                    c3093LnV.A06 = zA1S;
                    c3093LnV.A07 = z17;
                    c3093LnV.A04 = true;
                    c3093LnV.A05 = z18;
                    c3093LnV.A03 = function4;
                    c3093LnV.A02 = function5;
                    iA0B = AbstractC1600L6t.A0B(c3093LnV, arrayListA02, i5);
                }
                return arrayListA02;
            case 41:
                if (!this.A01) {
                    return null;
                }
                C3516LuL c3516LuL = (C3516LuL) this.A00;
                long j6 = C3516LuL.A04;
                deterministicThreadAIViewModel = c3516LuL.A01;
                deterministicThreadAIViewModel.A05();
                return null;
            case 42:
                if (!this.A01) {
                    return null;
                }
                C3298Lqo c3298Lqo = (C3298Lqo) this.A00;
                long j7 = C3298Lqo.A03;
                deterministicThreadAIViewModel = c3298Lqo.A01;
                deterministicThreadAIViewModel.A05();
                return null;
            case 43:
                M45 m45 = (M45) this.A00;
                ScheduleMessageViewModel scheduleMessageViewModelA0o = AbstractC1600L6t.A0o(m45.A03);
                C5305Mm2 c5305Mm3 = N0W.A00(m45).A04;
                boolean z19 = this.A01;
                1Rt r14 = null;
                if (z19) {
                    c3246LpyA00 = null;
                } else {
                    Context context = m45.getContext();
                    c3246LpyA00 = C6208N6m.A00(context == null ? new C5341Mml(r14, r14, r14, r14, "", r14, r14, 1073741822, false) : new C5341Mml(null, null, null, null, MEJ.Default, null, new C5161Mi0(7HS.A11, MGY.A2b, null, null, null, MGV.A02, context.getString(2132029746), 0Rv.A00, C6612NOj.A03(m45, 68), 2132029746), M9I.A00, null, MGY.A2d, null, MGV.A0E, context.getString(2132024073), null, null, QJa.A00, null, null, null, 2J6.A06(), false, true, false, true, true, false, false, false, true, false), m45, 4);
                }
                if (z19) {
                    c3246LpyA01 = null;
                } else {
                    Context context2 = m45.getContext();
                    c3246LpyA01 = C6208N6m.A00(context2 == null ? new C5341Mml(r14, r14, r14, r14, "", r14, r14, 1073741822, false) : new C5341Mml(null, null, null, null, MEJ.Default, null, new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6612NOj.A03(m45, 67), 2132029181), M9I.A00, null, MGY.A2d, null, MGV.A0E, context2.getString(2132024073), null, null, QJa.A00, null, null, null, 2J6.A06(), false, true, false, true, true, false, false, false, true, false), m45, 5);
                }
                if (!z19) {
                    Context context3 = m45.getContext();
                    r14 = C6208N6m.A00(context3 == null ? new C5341Mml(r14, r14, r14, r14, "", r14, r14, 1073741822, false) : new C5341Mml(null, null, null, null, MEJ.Default, null, new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6612NOj.A03(m45, 69), 2132029181), M9I.A00, null, MGY.A2d, null, MGV.A0E, context3.getString(2132024088), null, null, QJa.A00, null, null, null, 2J6.A06(), false, false, false, true, true, false, false, false, true, false), m45, 6);
                }
                csz.A0n(scheduleMessageViewModelA0o);
                C2971LlX c2971LlX = new C2971LlX();
                c2971LlX.A01 = scheduleMessageViewModelA0o;
                c2971LlX.A00 = c5305Mm3;
                c2971LlX.A03 = c3246LpyA00;
                c2971LlX.A02 = c3246LpyA01;
                c2971LlX.A04 = r14;
                obj = c2971LlX;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                boolean z20 = this.A01;
                ScheduleMessageViewModel scheduleMessageViewModel = ((C3025LmP) this.A00).A01;
                if (z20) {
                    scheduleMessageViewModel.A09(C6607NOe.A02(26), C6564NMm.A05(93));
                } else {
                    C6564NMm c6564NMmA05 = C6564NMm.A05(98);
                    C6564NMm c6564NMmA06 = C6564NMm.A05(99);
                    Yoq yoq3 = scheduleMessageViewModel.A08;
                    C5331Mmb c5331Mmb = (C5331Mmb) yoq3.getValue();
                    C4431MPg c4431MPg = c5331Mmb.A05;
                    if (c4431MPg != null) {
                        Date date = c5331Mmb.A08;
                        int i6 = c5331Mmb.A01;
                        int i7 = c5331Mmb.A02;
                        Calendar calendar = Calendar.getInstance(c5331Mmb.A09);
                        calendar.setTime(date);
                        AbstractC1602L6v.A1V(calendar, i6, i7);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        long timeInMillis = calendar.getTimeInMillis();
                        if (timeInMillis <= 4HX.A08()) {
                            yoq3.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq3.getValue(), null, null, null, null, null, 0, 0, 2132029751, 524255, false, false, false, false, false, false, false));
                            Yoq yoq4 = scheduleMessageViewModel.A07;
                            C6169N4x c6169N4x = new C6169N4x();
                            c6169N4x.A00 = 2132029751;
                            AbstractC1602L6v.A1Q(yoq4, null, c6169N4x);
                        } else {
                            yoq3.Fpa(C5331Mmb.A00(null, null, c5331Mmb, null, null, null, null, null, 0, 0, 0, 524271, true, false, false, false, false, false, false));
                            Yoq yoq5 = scheduleMessageViewModel.A07;
                            C6167N4v c6167N4v = new C6167N4v();
                            c6167N4v.A00 = 2132029757;
                            AbstractC1602L6v.A1Q(yoq5, null, c6167N4v);
                            1G9.A07(new L8J(c5331Mmb, scheduleMessageViewModel, c4431MPg, (5Bx) null, c6564NMmA06, c6564NMmA05, timeInMillis), scheduleMessageViewModel.A00);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 45:
                if (!this.A01 || (c5305Mm2 = ((C2809Liv) this.A00).A00) == null || c5305Mm2.A01) {
                    return null;
                }
                c5305Mm2.A01 = true;
                AoM aoMA0u = AbstractC1601L6u.A0u(C5305Mm2.A0A);
                C5305Mm2.A00(c5305Mm2, aoMA0u, "null_state", 4NS.A0N());
                aoMA0u.A03();
                return null;
            case 46:
                if (!this.A01) {
                    C6607NOe.A03((2Vu) this.A00, 34);
                }
                return Unit.INSTANCE;
            case 47:
                C2976Llc c2976Llc = (C2976Llc) this.A00;
                if (this.A01) {
                    MOO moo = c2976Llc.A01;
                    if (moo.A00 != EnumC4101MBv.IN_PROGRESS || moo.A02.isEmpty()) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                z = true;
                return Boolean.valueOf(z);
            case 48:
                return new V6Z(1, this.A00, this.A01);
            case 49:
                C3437Lt3 c3437Lt3 = (C3437Lt3) this.A00;
                C5135MhZ c5135MhZ = C3437Lt3.A0C;
                neu = c3437Lt3.A05;
                if (neu == null || (c6403NEb = c3437Lt3.A02) == null) {
                    return null;
                }
                z2 = this.A01;
                str3 = c3437Lt3.A04;
                AbstractC5276Ml3.A02(c6403NEb, str3, neu, z2, 001.A1T(c6403NEb.A0N));
                return null;
            case 50:
                C3299Lqp c3299Lqp = (C3299Lqp) this.A00;
                long j8 = C3299Lqp.A03;
                List<N6F> list2 = c3299Lqp.A02;
                boolean z21 = this.A01;
                arrayListA02 = 001.A0z();
                for (N6F n6f : list2) {
                    if (!z21 || (c5152Mhr = n6f.A04) == null) {
                        c5152Mhr = n6f.A06;
                    }
                    AbstractC1603L6w.A1P(C5152Mhr.A00(c5152Mhr), arrayListA02);
                }
                return arrayListA02;
            case 51:
                C3436Lt2 c3436Lt2 = (C3436Lt2) this.A00;
                C5135MhZ c5135MhZ2 = C3436Lt2.A0B;
                neu = c3436Lt2.A05;
                if (neu == null || (c6403NEb = c3436Lt2.A02) == null) {
                    return null;
                }
                z2 = this.A01;
                str3 = c3436Lt2.A04;
                AbstractC5276Ml3.A02(c6403NEb, str3, neu, z2, 001.A1T(c6403NEb.A0N));
                return null;
            case 52:
                6wt r15 = AbstractC1602L6v.A0x(((2Gk) this.A00).A0D);
                boolean z22 = this.A01;
                C5583MsF c5583MsF = new C5583MsF();
                c5583MsF.A00 = r15;
                c5583MsF.A01 = z22;
                obj = c5583MsF;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 53:
                C5338Mmi c5338Mmi = (C5338Mmi) ((Fuk) this.A00).getValue();
                C5159Mhy c5159MhyA00 = AbstractC5010MfJ.A00(new C5159Mhy(null, null, null, null, null, null, QJa.A00, 0L, 0L, false), c5338Mmi, this.A01);
                csz.A0q(c5338Mmi, 0);
                csz.A0o(c5159MhyA00);
                C4305MKc c4305MKc = new C4305MKc();
                c4305MKc.A01 = c5338Mmi;
                c4305MKc.A00 = c5159MhyA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4305MKc;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6565NMn(2Gk r2, int i, boolean z) {
        super(0);
        this.$t = i;
        switch (i) {
            case 33:
            case 52:
                this.A00 = r2;
                this.A01 = z;
                break;
            default:
                this.A01 = z;
                this.A00 = r2;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6565NMn(int i, Object obj, boolean z) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6565NMn(LFW lfw) {
        super(0);
        this.$t = 7;
        this.A01 = false;
        this.A00 = lfw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6565NMn(C2665Lgb c2665Lgb) {
        super(0);
        this.$t = 3;
        this.A01 = false;
        this.A00 = c2665Lgb;
    }
}
