package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Looper;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.dsp.core.ColorData;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRsysDelegate;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioDevice;
import com.facebook.rsys.appdrivenaudio.gen.NativeAppDrivenAudioDevice;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.facebook.xapp.messaging.message.quizstate.host.StudyQuizArgs;
import com.facebook.zero.zerobalance.ui.BloksOptinInterstitial;
import com.meta.arenafoa.market.models.ArenaMarket;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment;
import com.meta.arenafoa.takes.model.ArenaAttachedPhoto;
import com.meta.arenafoa.takes.model.ArenaGifAttachment;
import com.meta.arenafoa.takes.model.ArenaTake;
import com.meta.arenafoa.takes.model.ArenaTakeMarketContext;
import dalvik.annotation.optimization.NeverInline;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7G extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L7G(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public static C6019MzT A00(C6024MzY c6024MzY, NR7 nr7, Object obj) {
        Context context = c6024MzY.A00;
        0YG childFragmentManager = c6024MzY.B1j().getChildFragmentManager();
        csz.A0a(childFragmentManager);
        return new C6019MzT(context, AbstractC1735LCe.A0A(nr7, c6024MzY.A03, c6024MzY.A04), childFragmentManager, new L7G(obj, 128));
    }

    public static Object A01(2Gk r1, Object obj, Object[] objArr, int i) {
        return 2Gp.A00(r1, new L7G(obj, i), objArr);
    }

    public static 0V3 A02(Integer num, Object obj, int i) {
        return 0Uz.A00(num, new L7G(obj, i));
    }

    public static L7G A03(Object obj, int i) {
        return new L7G(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:169:0x0558  */
    /* JADX WARN: Code duplicated, block: B:172:0x0568  */
    /* JADX WARN: Code duplicated, block: B:175:0x0571  */
    /* JADX WARN: Code duplicated, block: B:298:0x0937  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:528:0x10da A[PHI: r0
      0x10da: PHI (r0v663 kotlin.jvm.functions.Function0) = 
      (r0v44 kotlin.jvm.functions.Function0)
      (r0v47 kotlin.jvm.functions.Function0)
      (r0v62 kotlin.jvm.functions.Function0)
      (r0v489 kotlin.jvm.functions.Function0)
      (r0v648 kotlin.jvm.functions.Function0)
      (r0v666 kotlin.jvm.functions.Function0)
     binds: [B:527:0x10d4, B:526:0x10cd, B:510:0x1071, B:113:0x0404, B:26:0x00c0, B:19:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x022f  */
    /* JADX WARN: Type inference failed for: r3v33, types: [android.app.Activity, com.facebook.base.activity.FbFragmentActivity, com.facebook.zero.zerobalance.ui.BloksOptinInterstitial] */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4, 0Up {
        Function0 function0;
        boolean zA1G;
        EnumC4246MHv enumC4246MHv;
        2RC r5;
        Float f;
        C4663MYl c4663MYl;
        EnumC4246MHv enumC4246MHv2;
        2RC r9;
        Float f2;
        EnumC4246MHv enumC4246MHv3;
        2RC r8;
        Float f3;
        int i;
        int i2;
        int i3;
        List<MQ7> list;
        ArrayList arrayListA02;
        java.util.Map mapA0N;
        boolean z;
        int i4;
        int i5;
        int i6;
        Long lValueOf;
        C4770MbN c4770MbN;
        long j;
        int i7;
        List list2;
        int size;
        List listSubList;
        List[] listArr;
        boolean z2;
        C5302Mlx c5302Mlx;
        InterfaceC6743NTl interfaceC6743NTl;
        InterfaceC6743NTl interfaceC6743NTl2;
        switch (this.$t) {
            case 0:
                ((C3192Lp6) this.A00).A0D.invoke(M1U.A00);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                ((C3192Lp6) this.A00).A0D.invoke(M1S.A00);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C3630LwC c3630LwC = (C3630LwC) this.A00;
                if (!c3630LwC.A0H) {
                    return null;
                }
                GradientDrawable gradientDrawableA0A = Fv7.A0A();
                gradientDrawableA0A.setColor(c3630LwC.A03.CyI());
                Drawable drawableA08 = Fv5.A08(1i4.A5Q, 4HX.A0I(), c3630LwC.A03);
                C2383Lb6 c2383Lb6 = new C2383Lb6();
                c2383Lb6.A01 = gradientDrawableA0A;
                c2383Lb6.A00 = drawableA08;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2383Lb6;
            case 3:
                Function0 function1 = ((C3170Lok) this.A00).A06;
                zA1G = false;
                if (function1 != null) {
                    zA1G = 18m.A1K(18m.A1b(function1) ? 1 : 0, false);
                }
                return Boolean.valueOf(zA1G);
            case 4:
                function0 = ((C3170Lok) this.A00).A07;
                function0.invoke();
                return Unit.INSTANCE;
            case 5:
                ((L9P) this.A00).A01.A00 = null;
                return Unit.INSTANCE;
            case 6:
                return Unit.INSTANCE;
            case 7:
                C3263LqF c3263LqF = (C3263LqF) this.A00;
                5lx r0 = C3263LqF.A02;
                c3263LqF.A00.removeCallbacksAndMessages(null);
                return Unit.INSTANCE;
            case 8:
                interfaceC6743NTl2 = (InterfaceC6743NTl) this.A00;
                if (interfaceC6743NTl2 != null) {
                    interfaceC6743NTl2.Ego();
                }
                return Unit.INSTANCE;
            case 9:
                interfaceC6743NTl = (InterfaceC6743NTl) this.A00;
                if (interfaceC6743NTl != null) {
                    interfaceC6743NTl.EgP();
                }
                return Unit.INSTANCE;
            case 10:
            case 13:
                function0 = ((C3002Lm2) this.A00).A03;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 11:
            case 12:
                function0 = ((C3002Lm2) this.A00).A04;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 14:
            case 16:
                interfaceC6743NTl2 = ((C3588LvV) this.A00).A00;
                if (interfaceC6743NTl2 != null) {
                    interfaceC6743NTl2.Ego();
                }
                return Unit.INSTANCE;
            case 15:
            case 17:
                interfaceC6743NTl = ((C3588LvV) this.A00).A00;
                if (interfaceC6743NTl != null) {
                    interfaceC6743NTl.EgP();
                }
                return Unit.INSTANCE;
            case 18:
                return new L8A(this.A00, 10);
            case 19:
                ExecutorService executorService = (ExecutorService) 18k.A0q(((MessengerMetaAiRealTimeSessionController) this.A00).A0E);
                C5302Mlx c5302Mlx2 = C5302Mlx.A0D;
                if (c5302Mlx2 != null) {
                    return c5302Mlx2;
                }
                synchronized (C5302Mlx.A0C) {
                    c5302Mlx = C5302Mlx.A0D;
                    if (c5302Mlx == null) {
                        AppDrivenAudioDevice appDrivenAudioDeviceCreate = NativeAppDrivenAudioDevice.CProxy.create();
                        csz.A0a(appDrivenAudioDeviceCreate);
                        c5302Mlx = new C5302Mlx();
                        c5302Mlx.A04 = executorService;
                        c5302Mlx.A03 = appDrivenAudioDeviceCreate;
                        c5302Mlx.A00 = 1000000;
                        c5302Mlx.A07 = new 1w6();
                        c5302Mlx.A06 = new 1Ea(executorService);
                        c5302Mlx.A05 = Dhh.A10(new 1Eg((5Jf) null), new 1Ea(executorService));
                        executorService.execute(new N93(c5302Mlx));
                        c5302Mlx.A09 = -1L;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C5302Mlx.A0D = c5302Mlx;
                    }
                    break;
                }
                return c5302Mlx;
            case 20:
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) this.A00;
                String str = messengerMetaAiRealTimeSessionController.A00.A02;
                3CK r10 = 1EX.A03(1EW.A04);
                MessengerMetaAiRsysDelegate messengerMetaAiRsysDelegate = (MessengerMetaAiRsysDelegate) messengerMetaAiRealTimeSessionController.A0G.getValue();
                5k2 r6 = 1B2.A09();
                BatteryStatsReader batteryStatsReader = (BatteryStatsReader) 19I.A0F(messengerMetaAiRealTimeSessionController.A02);
                NcT ncT = new NcT(159);
                L82 l82A01 = L82.A01(42);
                Be5 be5 = new Be5();
                DTs dTs = new DTs(1);
                18m.A1C(r10, messengerMetaAiRsysDelegate, r6);
                MetaAiRsysSdk metaAiRsysSdk = new MetaAiRsysSdk();
                metaAiRsysSdk.A04 = str;
                metaAiRsysSdk.A06 = r10;
                metaAiRsysSdk.A01 = messengerMetaAiRsysDelegate;
                metaAiRsysSdk.A00 = r6;
                metaAiRsysSdk.A02 = batteryStatsReader;
                metaAiRsysSdk.A08 = ncT;
                metaAiRsysSdk.A07 = l82A01;
                metaAiRsysSdk.A03 = be5;
                metaAiRsysSdk.A09 = dTs;
                metaAiRsysSdk.A05 = 4HW.A18();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return metaAiRsysSdk;
            case 21:
                Application applicationA00 = 0ZN.A00();
                Set setA1Z = QJb.A1Z(ANR.A10(18m.A0k(1B2.A09(), 36882894218134937L), ","));
                Set setA1Z2 = QJb.A1Z(ANR.A10(18m.A0k(1B2.A09(), 36882894218659226L), ","));
                MZX mzx = ((C5233MkC) this.A00).A07;
                csz.A0o(setA1Z);
                csz.A0f(setA1Z2);
                C5043Mfu c5043Mfu = new C5043Mfu();
                c5043Mfu.A01 = applicationA00;
                c5043Mfu.A06 = setA1Z;
                c5043Mfu.A07 = setA1Z2;
                c5043Mfu.A04 = mzx;
                c5043Mfu.A02 = 001.A07();
                c5043Mfu.A05 = new C5410MpR(c5043Mfu);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5043Mfu;
            case 22:
                return C6611NOi.A03(this.A00, 148);
            case 23:
                return ((C4675MYx) ((MetaAiRsysSdkRealTimeSession) this.A00).A0Q.getValue()).A05;
            case 24:
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A00;
                String str2 = metaAiRsysSdkRealTimeSession.A0G;
                Be5 be6 = metaAiRsysSdkRealTimeSession.A0F;
                AbstractC4334MLf abstractC4334MLf = metaAiRsysSdkRealTimeSession.A09;
                if (!abstractC4334MLf.A00) {
                    z2 = abstractC4334MLf.A05;
                }
                boolean z3 = metaAiRsysSdkRealTimeSession.A0l;
                C4675MYx c4675MYx = new C4675MYx();
                c4675MYx.A03 = str2;
                c4675MYx.A02 = be6;
                c4675MYx.A07 = z2;
                c4675MYx.A08 = z3;
                37n r3 = 4IE.A02(str2);
                c4675MYx.A01 = r3;
                3Bf r2 = 3Bd.A00(1xg.A00);
                c4675MYx.A04 = r2;
                c4675MYx.A00 = -1L;
                c4675MYx.A05 = r2;
                r3.A01(C6611NOi.A03(c4675MYx, 146), true);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4675MYx;
            case 25:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0E;
            case 26:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0J;
            case 27:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0K;
            case 28:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0L;
            case 29:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0M;
            case 30:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0F;
            case 31:
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) this.A00;
                String str3 = metaAiRsysSdkRealTimeSession2.A0G;
                5zU r7 = metaAiRsysSdkRealTimeSession2.A0b;
                AbstractC4334MLf abstractC4334MLf2 = metaAiRsysSdkRealTimeSession2.A09;
                boolean z4 = !abstractC4334MLf2.A04;
                boolean z5 = !abstractC4334MLf2.A02;
                C4342MLn c4342MLn = new C4342MLn();
                c4342MLn.A03 = r7;
                c4342MLn.A0B = z4;
                c4342MLn.A0A = z5;
                37n r4 = 4IE.A02(str3);
                c4342MLn.A00 = r4;
                3Bf r1 = Dhh.A0z(z4);
                c4342MLn.A06 = r1;
                3Bf r11 = Dhh.A0z(z5);
                c4342MLn.A05 = r11;
                c4342MLn.A09 = true;
                c4342MLn.A08 = r1;
                c4342MLn.A07 = r11;
                r4.A01(C6611NOi.A03(c4342MLn, 144), true);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4342MLn;
            case 32:
                String str4 = ((MetaAiRsysSdkRealTimeSession) this.A00).A0G;
                MLW mlw = new MLW();
                37n r12 = 4IE.A02(str4);
                mlw.A01 = r12;
                Object objComputeIfAbsent = MXM.A01.computeIfAbsent(str4, new fRP(2));
                csz.A0p(objComputeIfAbsent);
                MXM mxm = (MXM) objComputeIfAbsent;
                mlw.A00 = mxm;
                3Bf r13 = 3Bd.A00((Object) null);
                mlw.A02 = r13;
                3Bf r14 = 3Bd.A00((Object) null);
                mlw.A03 = r14;
                mlw.A04 = r13;
                mlw.A05 = r14;
                r12.A01(C6611NOi.A03(mlw, 145), true);
                mxm.A00 = L7H.A02(mlw, 63);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mlw;
            case 33:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0N;
            case 34:
                return new 1Eg(((MetaAiRsysSdkRealTimeSession) this.A00).A0b.getCoroutineContext().get(5Jf.A00));
            case 35:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0G;
            case 36:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0H;
            case 37:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A0D.A0O;
            case 38:
                return AbstractC1602L6v.A12(((C4341MLm) this.A00).A01);
            case 39:
                return 1F0.A02(((MLX) this.A00).A05);
            case 40:
                MLX mlx = (MLX) this.A00;
                Context context = mlx.A01;
                5zU r15 = AbstractC1600L6t.A16(mlx.A03);
                int i8 = mlx.A00;
                boolean zA1U = 18m.A1U(context, r15);
                C4341MLm c4341MLm = new C4341MLm();
                c4341MLm.A07 = r15;
                c4341MLm.A00 = i8;
                c4341MLm.A01 = Dhg.A08(context);
                c4341MLm.A03 = i8 != 3 ? i8 != 11 ? "system/volume_voice" : "system/volume_assistant" : "system/volume_music";
                c4341MLm.A05 = A02(0Rv.A0C, c4341MLm, 38);
                3Bf r16 = 3Bd.A00((Object) null);
                c4341MLm.A09 = r16;
                c4341MLm.A04 = new AtomicInteger(zA1U ? 1 : 0);
                c4341MLm.A08 = new 6Ca(new NIK(c4341MLm, null, 14), new 6Ca(NIE.A04(c4341MLm, null, 2), r16, 1), zA1U ? 1 : 0);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4341MLm;
            case 41:
                return new C5072MgU((CharSequence) this.A00, null);
            case 42:
                1js r17 = ((C3502Lu6) this.A00).A01 ? 1js.A0M : 1js.A2N;
                C5600MsW c5600MsW = new C5600MsW();
                c5600MsW.A00 = r17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5600MsW;
            case 43:
                C3518LuN c3518LuN = (C3518LuN) this.A00;
                CallerContext callerContext = C3518LuN.A05;
                function0 = c3518LuN.A02;
                function0.invoke();
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                View view = (View) this.A00;
                if (view.isEnabled() && view.performClick()) {
                    view.setEnabled(false);
                }
                return Unit.INSTANCE;
            case 45:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
            case 46:
                Wbg wbg = (YYM) this.A00;
                return Float.valueOf((!(wbg instanceof Wbg) || wbg == null) ? Dhh.A01(wbg instanceof Wbq ? 1 : 0) : wbg.A00());
            case 47:
                return 1ms.A00(Fv3.A06(this.A00), 0Rv.A01);
            case 48:
                ((LithoView) ((M28) this.A00).A00.getValue()).A13((ComponentTree) null);
                return Unit.INSTANCE;
            case 49:
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.A00;
                shimmerFrameLayout.A01();
                shimmerFrameLayout.A02(null);
                return Unit.INSTANCE;
            case 50:
                1PS r18 = ((2Gk) this.A00).A0D;
                20b r19 = ComponentTree.A05(1PS.A01(r18));
                r19.A02(r18.A03.A01.A0O);
                return r19.A00();
            case 51:
                return 1DJ.A06(((C3047Lml) this.A00).A01, 115824);
            case 52:
                C2866Ljq c2866Ljq = (C2866Ljq) this.A00;
                ShapeDrawable shapeDrawable = new ShapeDrawable();
                shapeDrawable.setShape(new OvalShape());
                shapeDrawable.getPaint().setColor(c2866Ljq.A01.FZA(0Rv.A0I));
                return shapeDrawable;
            case 53:
                return QJb.A15(":", "", "", ((C3086LnO) this.A00).A03, L82.A01(56));
            case 54:
                C3188Lp2 c3188Lp2 = (C3188Lp2) this.A00;
                arrayListA02 = null;
                if (c3188Lp2.A0J && !c3188Lp2.A0K) {
                    for (Object obj : c3188Lp2.A0E) {
                        if (((GD7) obj).A05 == 6VU.A03) {
                            return obj;
                        }
                    }
                }
                return arrayListA02;
            case 55:
                C3188Lp2 c3188Lp3 = (C3188Lp2) this.A00;
                if (c3188Lp3.A0J && !c3188Lp3.A0K) {
                    List list3 = c3188Lp3.A0E;
                    arrayListA02 = 001.A0z();
                    for (Object obj2 : list3) {
                        if (((GD7) obj2).A05 != 6VU.A03) {
                            arrayListA02.add(obj2);
                        }
                    }
                    return arrayListA02;
                }
                return QJa.A00;
            case 56:
                ((View) this.A00).setTranslationX(0.0f);
                return Unit.INSTANCE;
            case 57:
                Object value = ((C2784LiW) this.A00).A00.getValue();
                return value == null ? "" : value;
            case 58:
                C3417Lsj c3417Lsj = (C3417Lsj) this.A00;
                i7 = c3417Lsj.A00;
                list2 = c3417Lsj.A06;
                size = list2.size();
                if (i7 > size) {
                    i7 = size;
                }
                listSubList = list2.subList(0, i7);
                if (listSubList.size() == list2.size()) {
                    listArr = new List[]{listSubList};
                } else {
                    listArr = new List[]{listSubList, list2.subList(i7, list2.size())};
                }
                return 3Bc.A0B(listArr);
            case 59:
                C2950LlC c2950LlC = (C2950LlC) this.A00;
                i7 = c2950LlC.A00;
                list2 = c2950LlC.A02;
                size = list2.size();
                if (i7 > size) {
                    i7 = size;
                }
                listSubList = list2.subList(0, i7);
                if (listSubList.size() == list2.size()) {
                    listArr = new List[]{listSubList};
                } else {
                    listArr = new List[]{listSubList, list2.subList(i7, list2.size())};
                }
                return 3Bc.A0B(listArr);
            case 60:
                return ((34y) 190.A03(114798)).A01((Context) this.A00, 34z.A09);
            case 61:
                ((View) this.A00).setAlpha(0.0f);
                return Unit.INSTANCE;
            case 62:
                ((ImageView) this.A00).setImageDrawable(null);
                return Unit.INSTANCE;
            case 63:
                ShapeDrawable shapeDrawableA0B = Fv7.A0B();
                Paint paint = shapeDrawableA0B.getPaint();
                csz.A0a(paint);
                paint.setColor(((C3453LtJ) this.A00).A05.FZA(0Rv.A0I));
                AbstractC1600L6t.A1K(paint);
                paint.setAntiAlias(true);
                return shapeDrawableA0B;
            case 64:
                float[] fArr = new float[8];
                int i9 = 0;
                do {
                    fArr[i9] = 32.0f;
                    i9++;
                } while (i9 < 8);
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, fArr));
                Paint paint2 = shapeDrawable2.getPaint();
                csz.A0a(paint2);
                paint2.setColor(((C3453LtJ) this.A00).A05.FZA(0Rv.A0D));
                AbstractC1600L6t.A1K(paint2);
                paint2.setAntiAlias(true);
                return shapeDrawable2;
            case 65:
                1zx r20 = 4HX.A0I();
                C3453LtJ c3453LtJ = (C3453LtJ) this.A00;
                return r20.A07(c3453LtJ.A01, c3453LtJ.A02, c3453LtJ.A03);
            case 66:
                ((Animator) this.A00).cancel();
                return Unit.INSTANCE;
            case 67:
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                Object obj3 = this.A00;
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new L7F(obj3, 42));
                return valueAnimatorOfFloat;
            case 68:
                return Boolean.valueOf(((L7J) this.A00).A03);
            case 69:
                ((L7E) this.A00).A00 = L7B.A06(165);
                return Unit.INSTANCE;
            case 70:
                ((L7E) this.A00).A02(false);
                return Unit.INSTANCE;
            case 71:
                View view2 = (View) this.A00;
                view2.setOnClickListener(null);
                view2.setClickable(false);
                return Unit.INSTANCE;
            case 72:
                ((Function1) this.A00).invoke(MC2.CANCELLED);
                return Unit.INSTANCE;
            case 73:
                return ((AbstractC1734LCd) this.A00).A08();
            case 74:
            case 104:
            case 159:
            case 165:
                return this.A00;
            case 75:
            case 105:
            case 128:
            case 160:
            case 166:
            default:
                return ((Function0) this.A00).invoke();
            case 76:
            case 106:
            case 161:
            case 167:
                return Fv8.A0C(this.A00);
            case 77:
                M8S m8s = (M8S) this.A00;
                Context contextRequireContext = m8s.requireContext();
                InterfaceC6707NSb interfaceC6707NSbA0F = m8s.A0F();
                StudyQuizArgs studyQuizArgs = (StudyQuizArgs) m8s.A0D();
                InterfaceC6672NQs interfaceC6672NQs = m8s.A00;
                N5W n5w = m8s.A01;
                C5520MrD c5520MrD = new C5520MrD();
                c5520MrD.A00 = contextRequireContext;
                c5520MrD.A03 = interfaceC6707NSbA0F;
                c5520MrD.A02 = studyQuizArgs;
                c5520MrD.A01 = interfaceC6672NQs;
                c5520MrD.A04 = n5w;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5520MrD;
            case 78:
                C1608L7b c1608L7b = (C1608L7b) this.A00;
                return Boolean.valueOf(c1608L7b.A05.A02(c1608L7b.A04));
            case 79:
                C1631L7y c1631L7y = (C1631L7y) this.A00;
                float[] fArr2 = new float[8];
                c1631L7y.A02 = fArr2[0];
                c1631L7y.A03 = fArr2[2];
                c1631L7y.A01 = fArr2[4];
                c1631L7y.A00 = fArr2[6];
                C1631L7y.A00(c1631L7y);
                c1631L7y.invalidateSelf();
                c1631L7y.setColorFilter(null);
                Paint paint3 = c1631L7y.A04;
                if (0.0f != paint3.getStrokeWidth()) {
                    paint3.setStrokeWidth(0.0f);
                    C1631L7y.A00(c1631L7y);
                    c1631L7y.invalidateSelf();
                }
                return Unit.INSTANCE;
            case 80:
                NTU ntu = ((C3577LvK) this.A00).A0B;
                if (ntu != null) {
                    return new C5997Mz4(ntu);
                }
                return null;
            case 81:
                return Integer.valueOf(((C3577LvK) this.A00).A00);
            case 82:
                C3448LtE c3448LtE = (C3448LtE) this.A00;
                boolean z6 = c3448LtE.A09;
                int i10 = c3448LtE.A01;
                arrayListA02 = null;
                if (z6) {
                    float[] fArr3 = new float[8];
                    int i11 = 0;
                    do {
                        fArr3[i11] = 49.0f;
                        i11++;
                    } while (i11 < 8);
                    ShapeDrawable shapeDrawable3 = new ShapeDrawable(new RoundRectShape(fArr3, C3448LtE.A0B, null));
                    shapeDrawable3.setPadding(C3448LtE.A0A);
                    shapeDrawable3.mutate();
                    shapeDrawable3.setColorFilter(i10, PorterDuff.Mode.SRC_IN);
                    return shapeDrawable3;
                }
                return arrayListA02;
            case 83:
                return AbstractC1600L6t.A0I((CharSequence) this.A00);
            case 84:
                ?? r21 = (BloksOptinInterstitial) this.A00;
                if (!r21.isFinishing() && !r21.isDestroyed()) {
                    18m.A0v(ANS.A0K(), 18m.A0K().edit(), 18m.A0L(18m.A0N().A04));
                    C4772MbP c4772MbP = (C4772MbP) 18k.A0n(r21.A03);
                    if (r21.A00 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    c4772MbP.A02("optin_dialog_dismissed");
                    r21.finish();
                }
                return Unit.INSTANCE;
            case 85:
                ((LC9) this.A00).A06(null, null, null, null, 2.0f);
                return Unit.INSTANCE;
            case 86:
                C3457LtN c3457LtN = (C3457LtN) this.A00;
                EnumC4077MAx enumC4077MAx = c3457LtN.A04;
                EnumC4077MAx enumC4077MAx2 = EnumC4077MAx.DIAGONAL;
                int iMin = c3457LtN.A00;
                if (enumC4077MAx == enumC4077MAx2) {
                    iMin = Math.min(2, iMin);
                }
                List list4 = c3457LtN.A09;
                int i12 = c3457LtN.A01;
                if (i12 < 0) {
                    i12 = 0;
                }
                List listA1S = QJb.A1S(list4, Math.min(iMin, i12));
                arrayListA02 = 39B.A02(listA1S);
                Iterator it = listA1S.iterator();
                while (it.hasNext()) {
                    String strA0n = 001.A0n(it);
                    if (strA0n == null || QJX.A19(strA0n)) {
                        strA0n = null;
                    }
                    arrayListA02.add(8f3.A04(strA0n, (java.util.Map) null));
                }
                return arrayListA02;
            case 87:
                C3332LrM c3332LrM = (C3332LrM) this.A00;
                2Qp r22 = C3332LrM.A04;
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(c3332LrM.A03);
                    break;
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 != null) {
                    return 8f3.A03(uriA04, (java.util.Map) null);
                }
                return null;
            case 88:
                C3589LvW c3589LvW = (C3589LvW) this.A00;
                Function1 function2 = c3589LvW.A02.A0B;
                String str5 = c3589LvW.A03.A0D;
                if (str5 == null) {
                    str5 = "";
                }
                function2.invoke(2aC.A06(str5, 1));
                c3589LvW.A02.A0C.invoke("delete");
                return Unit.INSTANCE;
            case 89:
                return NumberFormat.getIntegerInstance(((C3589LvW) this.A00).A04.A0P);
            case 90:
                return new Bjt(2H1.A0H(2H1.A09(1Rt.A02, 2J6.A0A()), Fv5.A0m()), ((C3589LvW) this.A00).A01.A01, 1);
            case 91:
                Animator animator = (Animator) this.A00;
                if (animator != null) {
                    animator.cancel();
                }
                return Unit.INSTANCE;
            case 92:
                LCK lck = (LCK) this.A00;
                lck.setOnSeekBarChangeListener(null);
                lck.A02 = null;
                lck.A01 = null;
                lck.A00 = 0;
                lck.A03 = null;
                lck.setMax(100);
                lck.setProgress(0);
                lck.setEnabled(true);
                lck.A01();
                return Unit.INSTANCE;
            case 93:
                Function1 function3 = (Function1) this.A00;
                Unit unit = Unit.INSTANCE;
                function3.invoke(unit);
                return unit;
            case 94:
                C1747LDa c1747LDa = (C1747LDa) this.A00;
                C1747LDa.A06(EnumC4239MHo.IMPRESSION, MHW.ARENA_MARKET_DETAIL, c1747LDa, C1747LDa.A03(c1747LDa), c1747LDa.A0C);
                return Unit.INSTANCE;
            case 95:
                C1747LDa c1747LDa2 = (C1747LDa) this.A00;
                C1747LDa.A06(EnumC4239MHo.IMPRESSION, MHW.ARENA_MARKET_DETAIL, c1747LDa2, C1747LDa.A03(c1747LDa2), c1747LDa2.A0C);
                return Unit.INSTANCE;
            case 96:
                String str6 = ((ArenaMarketOutcome) this.A00).A0E;
                if (str6 == null || QJX.A19(str6)) {
                    return null;
                }
                return 8f3.A04(str6, (java.util.Map) null);
            case 97:
            case 98:
                return 001.A0L();
            case 99:
                C2693Lh3 c2693Lh3 = (C2693Lh3) this.A00;
                return AbstractC5293Mln.A04(c2693Lh3.A00, c2693Lh3.A01, 0Rv.A0N);
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                return new C6017MzR(MGR.A0E, (NTV) this.A00);
            case 101:
                L82.A02((2Vu) this.A00, 72);
                return Unit.INSTANCE;
            case 102:
                return null;
            case 103:
                return this.A00;
            case 107:
                BaseArenaMarketBottomSheetFragment baseArenaMarketBottomSheetFragment = (BaseArenaMarketBottomSheetFragment) this.A00;
                FbUserSession fbUserSessionA1n = baseArenaMarketBottomSheetFragment.A1n();
                String string = baseArenaMarketBottomSheetFragment.requireArguments().getString("ArenaMarketBottomSheetFragment.arg_market_id");
                if (string == null) {
                    throw 001.A0P();
                }
                ThreadKey threadKey = (ThreadKey) 081.A01(baseArenaMarketBottomSheetFragment.requireArguments(), ThreadKey.class, "ArenaMarketBottomSheetFragment.arg_thread_key");
                if (threadKey == null) {
                    lValueOf = null;
                } else {
                    if (threadKey.A1b()) {
                        j = threadKey.A04;
                    } else if (threadKey.A07 == 2Mq.A0P) {
                        j = threadKey.A02;
                    } else {
                        lValueOf = null;
                    }
                    lValueOf = Long.valueOf(j);
                    if (lValueOf.longValue() <= 0) {
                        lValueOf = null;
                    }
                }
                String string2 = baseArenaMarketBottomSheetFragment.requireArguments().getString("ArenaMarketBottomSheetFragment.arg_share_message_id");
                C6004MzE c6004MzE = new C6004MzE();
                c6004MzE.A00 = lValueOf;
                c6004MzE.A01 = string2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objA01 = 081.A01(baseArenaMarketBottomSheetFragment.requireArguments(), MsgrArenaLoggingContext.class, "ArenaMarketBottomSheetFragment.arg_logging_context");
                if (objA01 == null) {
                    throw 001.A0P();
                }
                MsgrArenaLoggingContext msgrArenaLoggingContext = (MsgrArenaLoggingContext) objA01;
                baseArenaMarketBottomSheetFragment.A1n();
                MobileConfigUnsafeContext mobileConfigUnsafeContextA09 = 1B2.A09();
                if (mobileConfigUnsafeContextA09.BA3(36322053091771999L)) {
                    int iA08 = (int) 1Zw.A08(mobileConfigUnsafeContextA09.C7V(36603528068406031L));
                    c4770MbN = new C4770MbN();
                    c4770MbN.A00 = 1;
                    c4770MbN.A01 = iA08;
                    if (iA08 <= 0) {
                        throw 001.A0O("Stake steps must be positive");
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c4770MbN = C4770MbN.A02;
                }
                C5507Mr0 c5507Mr0 = new C5507Mr0();
                c5507Mr0.A00 = fbUserSessionA1n;
                c5507Mr0.A04 = string;
                c5507Mr0.A02 = c6004MzE;
                c5507Mr0.A01 = msgrArenaLoggingContext;
                c5507Mr0.A03 = c4770MbN;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5507Mr0;
            case 108:
                return C1612L7f.A03(this.A00, 43);
            case 109:
                return L7H.A02(this.A00, 71);
            case 110:
                List listAsList = Arrays.asList(MDP.ALL, MDP.ONE_DAY, MDP.ONE_WEEK, MDP.ONE_MONTH);
                QJa qJa = QJa.A00;
                ArrayList arrayListA1D = QJb.A1D(qJa, listAsList);
                C2788Lia c2788Lia = (C2788Lia) this.A00;
                MDP mdp = c2788Lia.A00;
                Long l = c2788Lia.A01;
                if (l != null) {
                    ArrayList arrayListA0z = 001.A0z();
                    for (Object obj4 : arrayListA1D) {
                        MDP mdp2 = (MDP) obj4;
                        csz.A0n(mdp2);
                        long j2 = mdp2.seconds;
                        if (csz.areEqual(obj4, mdp) || j2 == Long.MAX_VALUE || j2 <= l.longValue()) {
                            arrayListA0z.add(obj4);
                        }
                    }
                    arrayListA1D = arrayListA0z;
                }
                return arrayListA1D.size() < 2 ? qJa : arrayListA1D;
            case 111:
                Hnn hnn = ((LEJ) this.A00).A01;
                if (hnn != null) {
                    hnn.cancel();
                }
                return Unit.INSTANCE;
            case 112:
                return Fv3.A0K(A03(this.A00, 111));
            case 113:
                C4845Mcc c4845Mcc = ((C3123Lnz) this.A00).A02;
                csz.A0q(c4845Mcc, 0);
                String str7 = c4845Mcc.A0E;
                String str8 = c4845Mcc.A0H;
                String str9 = c4845Mcc.A0C;
                String str10 = c4845Mcc.A0F;
                String str11 = c4845Mcc.A0B;
                String str12 = c4845Mcc.A0A;
                MCH mch = c4845Mcc.A02;
                long jA05 = 18n.A05(c4845Mcc.A09);
                Integer num = c4845Mcc.A05;
                Long l2 = c4845Mcc.A08;
                Long l3 = c4845Mcc.A06;
                String str13 = c4845Mcc.A0G;
                csz.A0q(str7, 0);
                csz.A0k(str8);
                csz.A0q(mch, 18);
                ArenaMarket arenaMarket = new ArenaMarket();
                arenaMarket.A0M = str7;
                arenaMarket.A0I = "";
                arenaMarket.A0G = "";
                arenaMarket.A0H = str11;
                arenaMarket.A0O = null;
                arenaMarket.A0P = null;
                arenaMarket.A0F = str12;
                arenaMarket.A0W = str8;
                arenaMarket.A0T = null;
                arenaMarket.A0S = null;
                arenaMarket.A0R = null;
                arenaMarket.A0Q = null;
                arenaMarket.A04 = null;
                arenaMarket.A0J = str9;
                arenaMarket.A0N = str10;
                arenaMarket.A08 = null;
                arenaMarket.A09 = null;
                arenaMarket.A0L = null;
                arenaMarket.A05 = mch;
                arenaMarket.A01 = jA05;
                arenaMarket.A00 = 0;
                arenaMarket.A0A = num;
                arenaMarket.A0E = l2;
                arenaMarket.A0Y = false;
                arenaMarket.A0B = l3;
                arenaMarket.A0C = null;
                arenaMarket.A0D = null;
                arenaMarket.A07 = null;
                arenaMarket.A02 = null;
                arenaMarket.A06 = null;
                arenaMarket.A0K = null;
                arenaMarket.A03 = null;
                arenaMarket.A0U = str13;
                arenaMarket.A0X = null;
                arenaMarket.A0V = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                QJa qJa2 = QJa.A00;
                ArenaTakeMarketContext arenaTakeMarketContext = new ArenaTakeMarketContext();
                arenaTakeMarketContext.A07 = str7;
                arenaTakeMarketContext.A09 = str8;
                arenaTakeMarketContext.A00 = mch;
                arenaTakeMarketContext.A03 = null;
                arenaTakeMarketContext.A06 = str10;
                arenaTakeMarketContext.A01 = null;
                arenaTakeMarketContext.A02 = null;
                arenaTakeMarketContext.A05 = str11;
                arenaTakeMarketContext.A08 = null;
                arenaTakeMarketContext.A04 = str12;
                arenaTakeMarketContext.A0A = qJa2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                List<MQ7> list5 = c4845Mcc.A0I;
                ArrayList arrayListA03 = 39B.A02(list5);
                Iterator it2 = list5.iterator();
                while (true) {
                    Integer numValueOf = null;
                    if (!it2.hasNext()) {
                        C4410MOl c4410MOl = c4845Mcc.A03;
                        if (c4410MOl == null || (mapA0N = c4410MOl.A03) == null) {
                            mapA0N = 4NS.A0N();
                        }
                        LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(list5));
                        for (MQ7 mq7 : list5) {
                            linkedHashMapA0m.put(mq7.A06, mq7.A08);
                        }
                        List list6 = c4845Mcc.A0J;
                        ArrayList<ArenaTake> arrayListA0z2 = 001.A0z();
                        for (Object obj5 : list6) {
                            if (!QJX.A19(((ArenaTake) obj5).A0Q)) {
                                arrayListA0z2.add(obj5);
                            }
                        }
                        ArrayList arrayListA04 = 39B.A02(arrayListA0z2);
                        for (ArenaTake arenaTake : arrayListA0z2) {
                            String str14 = arenaTake.A0T;
                            String str15 = arenaTake.A0Q;
                            String str16 = arenaTake.A0R;
                            String str17 = arenaTake.A0N;
                            String str18 = arenaTake.A0O;
                            String str19 = arenaTake.A0P;
                            long j3 = arenaTake.A04;
                            String str20 = arenaTake.A0W;
                            String str21 = arenaTake.A0U;
                            String str22 = arenaTake.A0V;
                            Integer num2 = arenaTake.A0K;
                            Integer num3 = arenaTake.A0M;
                            Integer num4 = arenaTake.A0J;
                            String str23 = arenaTake.A0Z;
                            String str24 = arenaTake.A0X;
                            String str25 = arenaTake.A0b;
                            String str26 = arenaTake.A0Y;
                            String str27 = arenaTake.A0c;
                            ArenaGifAttachment arenaGifAttachment = arenaTake.A09;
                            ArenaAttachedPhoto arenaAttachedPhoto = arenaTake.A08;
                            boolean z7 = arenaTake.A0i;
                            boolean z8 = arenaTake.A0h;
                            EnumC4122MCr enumC4122MCr = arenaTake.A0E;
                            String str28 = arenaTake.A0a;
                            int i13 = arenaTake.A02;
                            int i14 = arenaTake.A00;
                            List list7 = arenaTake.A0d;
                            String str29 = arenaTake.A0S;
                            arrayListA04.add(new ArenaTake(arenaTake.A05, arenaTake.A06, arenaTake.A07, arenaAttachedPhoto, arenaGifAttachment, arenaTake.A0A, arenaTake.A0B, arenaTakeMarketContext, arenaTake.A0D, enumC4122MCr, arenaTake.A0F, arenaTake.A0G, arenaTake.A0H, arenaTake.A0I, num2, num3, num4, arenaTake.A0L, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, list7, arenaTake.A0f, arenaTake.A0e, i13, i14, arenaTake.A03, arenaTake.A01, j3, z7, z8, arenaTake.A0g, arenaTake.A0j));
                        }
                        csz.A0f(mapA0N);
                        MPJ mpj = new MPJ();
                        mpj.A00 = arenaMarket;
                        mpj.A01 = arrayListA03;
                        mpj.A04 = mapA0N;
                        mpj.A03 = linkedHashMapA0m;
                        mpj.A02 = arrayListA04;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return mpj;
                    }
                    MQ7 mq8 = (MQ7) it2.next();
                    C4411MOm c4411MOm = mq8.A02;
                    String str30 = mq8.A06;
                    String str31 = mq8.A07;
                    int i15 = mq8.A00;
                    MBQ mbq = mq8.A01;
                    boolean zA1T = 001.A1T(mbq);
                    boolean z9 = mq8.A0A;
                    if (c4411MOm != null) {
                        z = true;
                        i4 = c4411MOm.A03;
                        i5 = c4411MOm.A01;
                        i6 = c4411MOm.A00;
                        numValueOf = Integer.valueOf(c4411MOm.A02);
                    } else {
                        z = false;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                    }
                    String str32 = mq8.A03;
                    String str33 = mq8.A05;
                    String str34 = mq8.A04;
                    csz.A0q(str30, 0);
                    csz.A0f(str31);
                    ArenaMarketOutcome arenaMarketOutcome = new ArenaMarketOutcome();
                    arenaMarketOutcome.A0F = str30;
                    arenaMarketOutcome.A0H = str7;
                    arenaMarketOutcome.A0G = str31;
                    arenaMarketOutcome.A00 = i15;
                    arenaMarketOutcome.A04 = 0L;
                    arenaMarketOutcome.A0L = zA1T;
                    arenaMarketOutcome.A0M = z9;
                    arenaMarketOutcome.A07 = null;
                    arenaMarketOutcome.A02 = i4;
                    arenaMarketOutcome.A0K = z;
                    arenaMarketOutcome.A0J = null;
                    arenaMarketOutcome.A03 = i5;
                    arenaMarketOutcome.A01 = i6;
                    arenaMarketOutcome.A08 = numValueOf;
                    arenaMarketOutcome.A0A = null;
                    arenaMarketOutcome.A06 = null;
                    arenaMarketOutcome.A05 = mbq;
                    arenaMarketOutcome.A0B = str32;
                    arenaMarketOutcome.A0E = str33;
                    arenaMarketOutcome.A0D = null;
                    arenaMarketOutcome.A0C = str34;
                    arenaMarketOutcome.A0I = null;
                    arenaMarketOutcome.A09 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA03.add(arenaMarketOutcome);
                }
                break;
            case 114:
                List<ArenaMarketOutcome> list8 = ((MPJ) this.A00).A01;
                LinkedHashMap linkedHashMapA0m2 = Dhg.A0m(Dhq.A0M(list8));
                for (ArenaMarketOutcome arenaMarketOutcome2 : list8) {
                    linkedHashMapA0m2.put(arenaMarketOutcome2.A0F, arenaMarketOutcome2.A0G);
                }
                return linkedHashMapA0m2;
            case 115:
                ((LEJ) this.A00).A00 = null;
                return Unit.INSTANCE;
            case 116:
                20X r23 = 1Rt.A02;
                C6567NMp c6567NMpA08 = C6567NMp.A08(8);
                LEJ lej = (LEJ) this.A00;
                return Fv8.A0X(r23, 8fz.A04, new C5918Mxf(lej), new Object[]{lej}, c6567NMpA08);
            case 117:
                List list9 = (List) this.A00;
                ArrayList arrayListA05 = 39B.A02(list9);
                Iterator it3 = list9.iterator();
                while (it3.hasNext()) {
                    001.A1M(arrayListA05, ((ArenaMarketOutcome) it3.next()).A00);
                }
                if (!arrayListA05.isEmpty()) {
                    arrayListA02 = 39B.A02(arrayListA05);
                    Iterator it4 = arrayListA05.iterator();
                    while (it4.hasNext()) {
                        001.A1M(arrayListA02, 18m.A03(it4) / 100);
                    }
                    int iA0d = 100 - QJb.A0d(arrayListA02);
                    if (iA0d > 0) {
                        HashSet hashSetA1G = QJb.A1G(QJb.A1S(QJb.A1V(3Bc.A0J(arrayListA05), new NCH(arrayListA05, 9)), iA0d));
                        ArrayList arrayListA06 = 39B.A02(arrayListA02);
                        int i16 = 0;
                        for (Object obj6 : arrayListA02) {
                            int i17 = i16 + 1;
                            if (i16 < 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            int iA00 = 001.A00(obj6);
                            if (hashSetA1G.contains(Integer.valueOf(i16))) {
                                iA00++;
                            }
                            001.A1M(arrayListA06, iA00);
                            i16 = i17;
                        }
                        return arrayListA06;
                    }
                    return arrayListA02;
                }
                return QJa.A00;
            case 118:
                List<ArenaMarketOutcome> list10 = ((MPJ) this.A00).A01;
                LinkedHashMap linkedHashMapA0m3 = Dhg.A0m(Dhq.A0M(list10));
                for (ArenaMarketOutcome arenaMarketOutcome3 : list10) {
                    001.A1H(arenaMarketOutcome3.A0F, linkedHashMapA0m3, arenaMarketOutcome3.A00);
                }
                return linkedHashMapA0m3;
            case 119:
                return Collections.singletonList(this.A00);
            case 120:
                ((C2870Lju) this.A00).A00.A0O(0Rv.A01);
                return Unit.INSTANCE;
            case 121:
                ((C2870Lju) this.A00).A00.A0N(MCI.BACK);
                return Unit.INSTANCE;
            case 122:
                return new C5221Mk0((Locale) this.A00);
            case 123:
                C4845Mcc c4845Mcc2 = (C4845Mcc) this.A00;
                if (c4845Mcc2 == null || (list = c4845Mcc2.A0I) == null) {
                    list = QJa.A00;
                }
                arrayListA02 = 39B.A02(list);
                for (MQ7 mq9 : list) {
                    String str35 = mq9.A06;
                    String str36 = mq9.A03;
                    csz.A0n(str35);
                    MKO mko = new MKO();
                    mko.A01 = str35;
                    mko.A00 = str36;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(mko);
                }
                return arrayListA02;
            case 124:
                MAK[] makArrValues = MAK.values();
                int length = makArrValues.length;
                C4288MJl[] c4288MJlArr = new C4288MJl[length];
                for (int i18 = 0; i18 < length; i18++) {
                    int iA07 = 7Br.A07(makArrValues[i18], 0);
                    if (iA07 != 0 && iA07 != 1) {
                        throw 18k.A1A();
                    }
                    ColorData colorDataA0M = 7Br.A0M(-2132746790, 1307832814);
                    C4288MJl c4288MJl = new C4288MJl();
                    c4288MJl.A00 = colorDataA0M;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4288MJlArr[i18] = c4288MJl;
                }
                return c4288MJlArr;
            case 125:
                return C6018MzS.A00(true);
            case 126:
                return C6018MzS.A00(false);
            case 127:
                MGR[] mgrArrValues = MGR.values();
                int length2 = mgrArrValues.length;
                C4663MYl[] c4663MYlArr = new C4663MYl[length2];
                for (int i19 = 0; i19 < length2; i19++) {
                    float f4 = 48.0f;
                    float f5 = 100.0f;
                    float f6 = 16.0f;
                    switch (4HW.A03(mgrArrValues[i19])) {
                        case 0:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(100.0f);
                            f = null;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case TonePalette.NEUTRAL /* 1 */:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(100.0f);
                            f = null;
                            i3 = 400;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(30.0f);
                            f = null;
                            f5 = 24.0f;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 3:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(28.0f);
                            f = null;
                            f5 = 22.0f;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 4:
                            c4663MYl = new C4663MYl(7Br.A0N(24.0f), null, EnumC4246MHv.OPTIMISTIC_AI, 20.0f, 0.0f, 600);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 5:
                            enumC4246MHv2 = EnumC4246MHv.OPTIMISTIC_AI;
                            r9 = 7Br.A0N(24.0f);
                            f2 = null;
                            f4 = 20.0f;
                            i2 = 500;
                            c4663MYl = new C4663MYl(r9, f2, enumC4246MHv2, f4, 0.0f, i2);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 6:
                        case 7:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(22.0f);
                            f = null;
                            f5 = 17.0f;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 8:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(22.0f);
                            f = null;
                            f5 = 17.0f;
                            i3 = 500;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 9:
                        case 28:
                        case 29:
                            enumC4246MHv3 = EnumC4246MHv.OPTIMISTIC_AI;
                            r8 = 7Br.A0N(20.0f);
                            f3 = null;
                            i = 400;
                            c4663MYl = new C4663MYl(r8, f3, enumC4246MHv3, f6, 0.0f, i);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 10:
                            enumC4246MHv3 = EnumC4246MHv.OPTIMISTIC_AI;
                            r8 = 7Br.A0N(20.0f);
                            f3 = null;
                            i = 500;
                            c4663MYl = new C4663MYl(r8, f3, enumC4246MHv3, f6, 0.0f, i);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 11:
                            enumC4246MHv3 = EnumC4246MHv.OPTIMISTIC_AI;
                            r8 = 7Br.A0N(20.0f);
                            f3 = null;
                            i = 600;
                            c4663MYl = new C4663MYl(r8, f3, enumC4246MHv3, f6, 0.0f, i);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 12:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(18.0f);
                            f = null;
                            f5 = 15.0f;
                            i3 = 400;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 13:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(18.0f);
                            f = null;
                            f5 = 15.0f;
                            i3 = 500;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 14:
                        case 31:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(18.0f);
                            f = null;
                            f5 = 15.0f;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 15:
                            enumC4246MHv2 = EnumC4246MHv.OPTIMISTIC_AI;
                            r9 = 7Br.A0N(18.0f);
                            f2 = null;
                            f4 = 15.0f;
                            i2 = 700;
                            c4663MYl = new C4663MYl(r9, f2, enumC4246MHv2, f4, 0.0f, i2);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 16:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(18.0f);
                            f = null;
                            f5 = 14.0f;
                            i3 = 400;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 17:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(18.0f);
                            f = null;
                            f5 = 14.0f;
                            i3 = 500;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 18:
                        case 32:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(18.0f);
                            f = null;
                            f5 = 14.0f;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 19:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(16.0f);
                            f = null;
                            f5 = 13.0f;
                            i3 = 400;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 20:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(16.0f);
                            f = null;
                            f5 = 13.0f;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 21:
                            enumC4246MHv3 = EnumC4246MHv.OPTIMISTIC_AI;
                            r8 = 7Br.A0N(16.0f);
                            f3 = null;
                            f6 = 12.0f;
                            i = 400;
                            c4663MYl = new C4663MYl(r8, f3, enumC4246MHv3, f6, 0.0f, i);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 22:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(16.0f);
                            f = null;
                            f5 = 12.0f;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 23:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(100.0f);
                            f = null;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 24:
                            enumC4246MHv2 = EnumC4246MHv.OPTIMISTIC_AI;
                            r9 = 7Br.A0N(48.0f);
                            f2 = null;
                            i2 = 600;
                            c4663MYl = new C4663MYl(r9, f2, enumC4246MHv2, f4, 0.0f, i2);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 25:
                            enumC4246MHv2 = EnumC4246MHv.OPTIMISTIC_AI;
                            r9 = 7Br.A0N(48.0f);
                            f2 = null;
                            i2 = 800;
                            c4663MYl = new C4663MYl(r9, f2, enumC4246MHv2, f4, 0.0f, i2);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 26:
                            enumC4246MHv2 = EnumC4246MHv.OPTIMISTIC_AI;
                            r9 = 7Br.A0N(48.0f);
                            f2 = null;
                            i2 = 500;
                            c4663MYl = new C4663MYl(r9, f2, enumC4246MHv2, f4, 0.0f, i2);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 27:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(36.0f);
                            f = null;
                            f5 = 34.0f;
                            i3 = 700;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 30:
                            enumC4246MHv3 = EnumC4246MHv.OPTIMISTIC_AI;
                            r8 = 7Br.A0N(24.0f);
                            f3 = null;
                            i = 600;
                            c4663MYl = new C4663MYl(r8, f3, enumC4246MHv3, f6, 0.0f, i);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 33:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(18.0f);
                            f = null;
                            f5 = 13.0f;
                            i3 = 600;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 34:
                            c4663MYl = new C4663MYl(7Br.A0N(32.0f), null, EnumC4246MHv.OPTIMISTIC_AI, 32.0f, 0.0f, 800);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 35:
                            enumC4246MHv2 = EnumC4246MHv.OPTIMISTIC_AI;
                            r9 = 7Br.A0N(32.0f);
                            f2 = null;
                            f4 = 28.0f;
                            i2 = 800;
                            c4663MYl = new C4663MYl(r9, f2, enumC4246MHv2, f4, 0.0f, i2);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        case 36:
                            enumC4246MHv = EnumC4246MHv.OPTIMISTIC_AI;
                            r5 = 7Br.A0N(20.0f);
                            f = null;
                            f5 = 15.0f;
                            i3 = 400;
                            c4663MYl = new C4663MYl(r5, f, enumC4246MHv, f5, 0.0f, i3);
                            c4663MYlArr[i19] = c4663MYl;
                            break;
                        default:
                            throw 18k.A1A();
                    }
                }
                return c4663MYlArr;
            case 129:
                ((C3016LmG) this.A00).A00.A07();
                return Unit.INSTANCE;
            case 130:
                Thread thread = Looper.getMainLooper().getThread();
                Thread threadCurrentThread = Thread.currentThread();
                if (!csz.areEqual(thread, threadCurrentThread)) {
                    throw 18m.A0X("Block must be accessed only on UI thread, but it is running on ", threadCurrentThread.getName());
                }
                return ((Function0) this.A00).invoke();
            case 131:
                return ((MNA) this.A00).A01;
            case 132:
                return ((C4441MPq) this.A00).A01;
            case 133:
                return ((MNB) this.A00).A01;
            case 134:
                return ((C3474Lte) this.A00).A05;
            case 135:
                CharSequence charSequence = ((C3474Lte) this.A00).A06;
                if (charSequence != null) {
                    return Fv7.A0b(1Rt.A02, C1612L7f.A03(charSequence, 55));
                }
                return null;
            case 136:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 137:
            case 146:
                function0 = (Function0) this.A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 138:
                C5283MlA c5283MlA = new C5283MlA();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5283MlA;
            case 139:
                zA1G = 18m.A1G(7Br.A08(this.A00));
                return Boolean.valueOf(zA1G);
            case 140:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 141:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
            case 142:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 143:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
            case 144:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 145:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 147:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
            case 148:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 149:
                19I r24 = UoM.A00;
                return 001.A0M();
            case 150:
                function0 = ((C2873Ljx) this.A00).A02;
                function0.invoke();
                return Unit.INSTANCE;
            case 151:
                function0 = ((C3017LmH) this.A00).A02;
                function0.invoke();
                return Unit.INSTANCE;
            case 152:
                AbstractC1735LCe abstractC1735LCe = (AbstractC1735LCe) this.A00;
                String str37 = abstractC1735LCe.A04;
                return str37 == null ? abstractC1735LCe.requireArguments().getString("screen_id") : str37;
            case 153:
                ((AbstractC1735LCe) this.A00).A03 = 001.A0M();
                return Unit.INSTANCE;
            case 154:
                AbstractC1735LCe abstractC1735LCe2 = (AbstractC1735LCe) this.A00;
                NR7 nr7 = abstractC1735LCe2.A00;
                return nr7 == null ? AbstractC1735LCe.A0B(abstractC1735LCe2.requireArguments()) : nr7;
            case 155:
                AbstractC1735LCe abstractC1735LCe3 = (AbstractC1735LCe) this.A00;
                InterfaceC6707NSb interfaceC6707NSb = abstractC1735LCe3.A02;
                return interfaceC6707NSb != null ? interfaceC6707NSb : T3R.A03(InterfaceC6707NSb.class, Integer.valueOf(abstractC1735LCe3.requireArguments().getInt("session", -1)));
            case 156:
                C4011M8i c4011M8i = (C4011M8i) this.A00;
                return AbstractC4957MeR.A00(c4011M8i, c4011M8i);
            case 157:
                AbstractC1735LCe abstractC1735LCe4 = (AbstractC1735LCe) this.A00;
                return new C5088Mgn(AbstractC1603L6w.A0A(abstractC1735LCe4), abstractC1735LCe4.requireContext(), abstractC1735LCe4.A0F());
            case 158:
                InterfaceC6707NSb interfaceC6707NSbA0F2 = ((AbstractC1735LCe) this.A00).A0F();
                MOK mok = new MOK();
                mok.A01 = interfaceC6707NSbA0F2;
                mok.A00 = QuickPerformanceLoggerProvider.getQPLInstance();
                1KD.A00.A03();
                mok.A02 = 4HW.A1B(false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mok;
            case 162:
                ((AbstractC1735LCe) this.A00).A0D();
                throw 001.A0U("getParams");
            case 163:
                C4012M8j c4012M8j = (C4012M8j) this.A00;
                return AbstractC4957MeR.A00(c4012M8j, c4012M8j);
            case 164:
                AbstractC1735LCe abstractC1735LCe5 = (AbstractC1735LCe) this.A00;
                return new C5088Mgn(AbstractC1603L6w.A0A(abstractC1735LCe5), abstractC1735LCe5.requireContext(), abstractC1735LCe5.A0F());
            case 168:
                AbstractC1735LCe abstractC1735LCe6 = (AbstractC1735LCe) this.A00;
                MQB mqb = abstractC1735LCe6.A0D().A00.A01;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC1735LCe6);
                InterfaceC6707NSb interfaceC6707NSbA0F3 = abstractC1735LCe6.A0F();
                csz.A0n(mqb);
                C5495Mqo c5495Mqo = new C5495Mqo();
                c5495Mqo.A02 = mqb;
                c5495Mqo.A00 = lifecycleScope;
                c5495Mqo.A01 = interfaceC6707NSbA0F3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5495Mqo;
            case 169:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
        }
    }
}
