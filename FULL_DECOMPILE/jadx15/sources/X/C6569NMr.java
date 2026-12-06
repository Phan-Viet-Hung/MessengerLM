package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Handler;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.LithoView;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import com.facebook.messaging.closefriendsfeed.ui.CloseFriendsFeedCloseFriendsInfoBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.archive.MontageArchiveFragment;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.QuickEventImpl;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6569NMr extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6569NMr(1PX r2, 2np r3, int i) {
        super(0);
        this.$t = i;
        if (145 - i != 0) {
            this.A00 = r3;
            this.A01 = r2;
        } else {
            this.A01 = r3;
            this.A00 = r2;
        }
    }

    public static 2ac A00(Object obj, Object obj2, int i) {
        return new 2ac(new C6569NMr(obj, obj2, i));
    }

    public static 2bA A01(Object obj, Object obj2, int i) {
        return new 2bA(new C6569NMr(obj, obj2, i));
    }

    public static Object A02(2Gk r1, Object obj, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C6569NMr(r1, obj, i), objArr);
    }

    public static C6569NMr A03(Object obj, Object obj2, int i) {
        return new C6569NMr(obj, obj2, i);
    }

    public static void A04(2Gk r1, Object obj, Object obj2, Object[] objArr, int i) {
        2Vw.A00(r1, new C6569NMr(obj, obj2, i), objArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:370:0x0b48  */
    /* JADX WARN: Code duplicated, block: B:417:0x0cb0 A[PHI: r3 r4
      0x0cb0: PHI (r3v49 boolean) = (r3v47 boolean), (r3v47 boolean), (r3v50 boolean) binds: [B:425:0x0cd9, B:422:0x0cd5, B:416:0x0cae] A[DONT_GENERATE, DONT_INLINE]
      0x0cb0: PHI (r4v39 boolean) = (r4v37 boolean), (r4v37 boolean), (r4v36 boolean) binds: [B:425:0x0cd9, B:422:0x0cd5, B:416:0x0cae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:419:0x0cd1 A[PHI: r3
      0x0cd1: PHI (r3v47 boolean) = (r3v46 boolean), (r3v50 boolean), (r3v50 boolean) binds: [B:413:0x0ca9, B:415:0x0cac, B:416:0x0cae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:424:0x0cd8  */
    /* JADX WARN: Code duplicated, block: B:531:0x1039  */
    /* JADX WARN: Code duplicated, block: B:660:0x14c4  */
    /* JADX WARN: Code duplicated, block: B:662:0x14c8  */
    /* JADX WARN: Code duplicated, block: B:703:0x0cb1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v64, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v10, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.CharSequence, java.lang.String] */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4, 0Up {
        String str;
        Integer num;
        2Gk r2;
        int i;
        boolean z;
        int i2;
        Object objA13;
        boolean z2;
        Function0 function0A03;
        C3101Lnd c3101Lnd;
        int iBuO;
        Drawable drawableMutate;
        5yS r3;
        long j;
        Function0 function0;
        Handler handlerA07;
        Runnable runnableC6281N9i;
        EnumC4227MHc enumC4227MHc;
        Integer num2;
        int iIntValue;
        Handler handler;
        Function1 function1;
        Object obj;
        int i3;
        Object obj2;
        Object obj3;
        Object obj4;
        Lifecycle lifecycle;
        Object obj5;
        ThreadKey threadKey;
        switch (this.$t) {
            case 0:
                ((View) this.A01).removeCallbacks((Runnable) this.A00);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                2Gk r6 = (2Gk) this.A00;
                1PS r4 = r6.A0D;
                C3186Lp0 c3186Lp0 = (C3186Lp0) this.A01;
                APp.A0B(r4, c3186Lp0.A09, "");
                handlerA07 = 001.A07();
                runnableC6281N9i = new RunnableC6281N9i(c3186Lp0, r6);
                handlerA07.post(runnableC6281N9i);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2Gk r5 = (2Gk) this.A00;
                String strA0I = 2ZT.A0I(r5, 2132017457);
                int iA00 = C4850Mch.A00(((C3186Lp0) this.A01).A08.A0O, 1js.A1h);
                long jA0b = 2J6.A0b(13.0f);
                1PS r0 = r5.A0D;
                return 8hY.A0F(AbstractC1602L6v.A0N(r0.A0B, 4MF.A01(r0), MEL.HEADLINE4), r5, strA0I, iA00, jA0b);
            case 3:
                2Gk r7 = (2Gk) this.A01;
                1PS r8 = r7.A0D;
                1Pz r1 = (1Pz) this.A00;
                APp.A0B(r8, r1, "");
                handlerA07 = 001.A07();
                runnableC6281N9i = new RunnableC6283N9k(r7, r1);
                handlerA07.post(runnableC6281N9i);
                return Unit.INSTANCE;
            case 4:
                ((Function1) this.A01).invoke((Object) null);
                18l.A1V(true, (Function1) this.A00);
                return Unit.INSTANCE;
            case 5:
                1S9 r25 = Fv5.A0l();
                C3116Lns c3116Lns = (C3116Lns) this.A01;
                2Gk r9 = (2Gk) this.A00;
                20X r10 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                2JR r18 = 2JR.A08;
                2JS r17 = 2JS.A04;
                long jA09 = 2J6.A09();
                1Rt r12 = 2QL.A0Q(2H1.A02(r10), (1S9) null, 7Bs.A0d(), ANR.A0i(), (Float) null);
                1S9 r13 = 1S9.A06(jA09);
                ArrayList arrayListA0z2 = 001.A0z();
                Integer num3 = c3116Lns.A01;
                if (num3 != null) {
                    int iIntValue2 = num3.intValue();
                    List list = c3116Lns.A04;
                    if (iIntValue2 < list.size()) {
                        String strA0N = 002.A0N("selected_entry_", num3);
                        1Jx r11 = (1Jx) c3116Lns.A06.invoke(list.get(iIntValue2));
                        AjZ.A00(r11, strA0N);
                        arrayListA0z2.add(r11);
                    } else {
                        str = c3116Lns.A03;
                        if (str != null) {
                            int iA01 = C4850Mch.A00(c3116Lns.A00.A0O, 1js.A2C);
                            long jA03 = 2J6.A03();
                            1PS r14 = r9.A0D;
                            arrayListA0z2.add(8hY.A07(AbstractC1602L6v.A0M(r14.A0B, 4MF.A01(r14), MEL.BODY4), r9, Fv6.A0N(r10, jA09), str, iA01, jA03));
                        }
                    }
                } else {
                    str = c3116Lns.A03;
                    if (str != null) {
                        int iA02 = C4850Mch.A00(c3116Lns.A00.A0O, 1js.A2C);
                        long jA04 = 2J6.A03();
                        1PS r15 = r9.A0D;
                        arrayListA0z2.add(8hY.A07(AbstractC1602L6v.A0M(r15.A0B, 4MF.A01(r15), MEL.BODY4), r9, Fv6.A0N(r10, jA09), str, iA02, jA04));
                    }
                }
                arrayListA0z2.add(C5329MmZ.A03(c3116Lns.A00, r9.A0D, null, 2J6.A0G(), c3116Lns.A09));
                arrayListA0z.add(new 2JV(r12, r13, (1S9) null, (1S9) null, (2JS) null, r17, r18, (5tT) null, (String) null, arrayListA0z2, false));
                return new 2IP(r10, r25, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 6:
                C3486Ltq c3486Ltq = (C3486Ltq) this.A01;
                if (c3486Ltq.A04 && c3486Ltq.A01.length() == 0) {
                    001.A07().post(new RunnableC6294N9v(c3486Ltq, (2Gk) this.A00));
                }
                return C6566NMo.A00(51);
            case 7:
                2Qr r16 = AbstractC1602L6v.A0T();
                Fv3.A1M(r16, AbstractC1600L6t.A08(((2Gk) this.A01).A0D.A0E, 1, C3597Lve.A09));
                int iA03 = ((WsZ) this.A00).A02();
                r16.A03(iA03);
                r16.A0a = true;
                r16.A01(iA03);
                r16.A0Y = true;
                return Fv3.A0I(r16);
            case 8:
                ((C2740Lho) this.A01).A02.A09.add(new C5538MrV((2Vu) this.A00));
                return null;
            case 9:
                MWF mwf = ((C2746Lhu) this.A01).A02;
                QuickEventImpl quickEventImpl = ((MM6) this.A00).A00;
                csz.A0n(quickEventImpl);
                C5554Mrm c5554Mrm = mwf.A00;
                java.util.Map mapA0H = 4NS.A0H(Integer.valueOf(quickEventImpl.A04), c5554Mrm.A04.A00);
                csz.A0n(mapA0H);
                MZM mzm = new MZM();
                mzm.A00 = mapA0H;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5554Mrm.A00(mzm, c5554Mrm);
                return Unit.INSTANCE;
            case 10:
                ((2Vu) this.A01).A02(this.A00);
                return Unit.INSTANCE;
            case 11:
                return Dhh.A0Y(Fv3.A0w(this.A00), ((C2987Lln) this.A01).A05);
            case 12:
                return Dhh.A0Y(((1G5) this.A00).element, ((C3068Ln6) this.A01).A06);
            case 13:
                ((3ET) ((0V3) this.A00).getValue()).A0C(((C3069Ln7) this.A01).A05);
                return Unit.INSTANCE;
            case 14:
                C4439MPo c4439MPo = (C4439MPo) this.A00;
                AbstractC1833LGz abstractC1833LGz = (AbstractC1833LGz) this.A01;
                return Integer.valueOf(AbstractC1833LGz.A00(abstractC1833LGz.A02, abstractC1833LGz.A05, c4439MPo, abstractC1833LGz.A0B, true));
            case 15:
                C4439MPo c4439MPo2 = (C4439MPo) this.A00;
                AbstractC1833LGz abstractC1833LGz2 = (AbstractC1833LGz) this.A01;
                return Integer.valueOf(AbstractC1833LGz.A00(abstractC1833LGz2.A02, abstractC1833LGz2.A05, c4439MPo2, abstractC1833LGz2.A0B, false));
            case 16:
                2Ib r19 = 2IW.A00(((LH3) this.A01).A02);
                AbstractC1602L6v.A1B((Drawable) this.A00, ImageView.ScaleType.FIT_CENTER, r19, true);
                r19.A0L();
                r19.A1a(2J8.A02, 0.0f);
                return r19;
            case 17:
                AbstractC1830LGw abstractC1830LGw = (AbstractC1830LGw) this.A01;
                return AbstractC1830LGw.A04(abstractC1830LGw.A02, abstractC1830LGw.A03, abstractC1830LGw.A05, (C4439MPo) this.A00, ((LH3) abstractC1830LGw).A02, abstractC1830LGw.A00);
            case 18:
            case 19:
            case 20:
            case 30:
                return null;
            case 21:
                1PS r20 = ((2Gk) this.A01).A0D;
                return new LA8(null, AbstractC1602L6v.A0B(r20, Fv3.A03(((4MF) this.A00).A03(5vf.A0D))), Fv5.A01(1js.A0I, r20));
            case 22:
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.A00;
                if (viewTreeObserver.isAlive()) {
                    ViewTreeObserverOnTouchModeChangeListenerC5464MqJ viewTreeObserverOnTouchModeChangeListenerC5464MqJ = (ViewTreeObserverOnTouchModeChangeListenerC5464MqJ) this.A01;
                    viewTreeObserver.removeOnWindowFocusChangeListener(viewTreeObserverOnTouchModeChangeListenerC5464MqJ);
                    viewTreeObserver.removeOnTouchModeChangeListener(viewTreeObserverOnTouchModeChangeListenerC5464MqJ);
                }
                return Unit.INSTANCE;
            case 23:
                C3342LrW c3342LrW = (C3342LrW) this.A01;
                FbUserSession fbUserSession = c3342LrW.A00;
                if (fbUserSession == null) {
                    return null;
                }
                1PS r21 = ((2Gk) this.A00).A0D;
                double d = r21.A04().getConfiguration().fontScale;
                EnumC4116MCl enumC4116MCl = c3342LrW.A02;
                boolean zA00 = C5051Mg4.A00.A00(r21);
                csz.A0f(enumC4116MCl);
                MY8 my8 = new MY8();
                my8.A01 = fbUserSession;
                my8.A00 = d;
                my8.A02 = enumC4116MCl;
                if (zA00) {
                    0K2 r22 = 1Nf.A00(fbUserSession).A5Z("large_content_viewer_set");
                    if (r22.isSampled()) {
                        MY8.A00(r22, my8);
                    }
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return my8;
            case 24:
                3DF r23 = (3DF) ((1G5) this.A00).element;
                AbstractC1820LGm abstractC1820LGm = (AbstractC1820LGm) this.A01;
                r23.A1m(abstractC1820LGm.A0A);
                r23.A1y(true);
                r23.A1o(abstractC1820LGm.A0D);
                r23.A20(abstractC1820LGm.A0G);
                return r23;
            case 25:
                3DF r24 = (3DF) ((1G5) this.A00).element;
                r24.A1P(ANR.A0T(C6610NOh.A03(this.A01, 110)));
                return r24;
            case 26:
                return 6jp.A04(Fv3.A06(this.A01), ((MM5) this.A00).A00(), MEL.BODY2);
            case 27:
                C1684LAa c1684LAa = (C1684LAa) this.A00;
                c1684LAa.A05.setColor(0);
                c1684LAa.A06.setColor(0);
                c1684LAa.A02 = 0.0f;
                c1684LAa.A00 = 0.0f;
                c1684LAa.A04 = 0;
                c1684LAa.A01 = 0.0f;
                c1684LAa.A03 = 0;
                c1684LAa.setLayoutDirection(0);
                C4352MLz c4352MLz = ((C3667Lwn) this.A01).A08;
                if (c4352MLz != null) {
                    c4352MLz.A01 = null;
                }
                return Unit.INSTANCE;
            case 28:
                EnumC4058MAd enumC4058MAd = ((C3622Lw3) this.A01).A01;
                int iOrdinal = enumC4058MAd.ordinal();
                if (iOrdinal == 0 || iOrdinal == 3 || iOrdinal == 4) {
                    num = 0Rv.A00;
                } else if (iOrdinal == 1) {
                    num = 0Rv.A01;
                } else {
                    if (iOrdinal != 2) {
                        throw 18k.A1A();
                    }
                    num = 0Rv.A0C;
                }
                boolean zA1W = 001.A1W(enumC4058MAd, EnumC4058MAd.ON_MEDIA);
                EnumC4110MCf enumC4110MCf = EnumC4110MCf.A02;
                Integer num4 = 0Rv.A01;
                C1836LHj c1836LHj = (C1836LHj) AbstractC1610L7d.A0D(AbstractC1610L7d.A0D(C1836LHj.A00.A0M(2ZX.A02), null, null, 1S9.A05(-4.0f), null, null), null, null, null, Fv6.A0u(-8), null);
                LHA lha = new LHA("FDSInternalDotBadge");
                lha.A00 = enumC4110MCf;
                lha.A02 = num4;
                lha.A04 = zA1W;
                lha.A03 = num;
                lha.A01 = c1836LHj;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return lha;
            case 29:
                MZ1 mz1 = ((C1826LGs) this.A01).A04;
                4Yc r26 = mz1.A09;
                if (r26 != null) {
                    ((2RU) this.A00).A01.A0Z = r26;
                }
                5dD r27 = mz1.A05;
                if (r27 != null) {
                    ((2RU) this.A00).A01.A0U = r27;
                }
                return Unit.INSTANCE;
            case 31:
                return C1826LGs.A00((MCC) this.A00);
            case 32:
                if (this.A01 != null) {
                    ((View) this.A00).setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                }
                return Unit.INSTANCE;
            case 33:
                if (this.A01 != null) {
                    ((View) this.A00).setForeground(null);
                }
                return Unit.INSTANCE;
            case 34:
                Object obj6 = this.A00;
                return obj6 == null ? 190.A04(((C3822LzK) this.A01).A00, 100295) : obj6;
            case 35:
                C5948My9 c5948My9 = C5948My9.A00;
                1RG r28 = AbstractC1602L6v.A0o((2Ks) this.A00, new 1Rc(1SN.A00, C5860Mwj.A00, (Function1) null, 3, false), C6610NOh.A03(this.A01, 136));
                20X r29 = 1Rt.A02;
                long jA05 = Fv6.A03();
                return AbstractC1600L6t.A0Q(Fv6.A0c(r29, 1S9.A06(jA05), jA05), c5948My9, r28);
            case 36:
                C3649LwV c3649LwV = (C3649LwV) this.A01;
                int i4 = c3649LwV.A00;
                C5935Mxw c5935Mxw = new C5935Mxw();
                c5935Mxw.A00 = i4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                1RG r30 = AbstractC1602L6v.A0o((2Ks) this.A00, new 1Rc(1SN.A00, C5862Mwl.A00, (Function1) null, 3, false), C6610NOh.A03(c3649LwV, 137));
                20X r31 = 1Rt.A02;
                long jA0W = 2J6.A0W();
                return AbstractC1600L6t.A0Q(Fv6.A0c(r31, 1S9.A06(jA0W), jA0W), c5935Mxw, r30);
            case 37:
                C5949MyA c5949MyA = C5949MyA.A00;
                1RG r32 = AbstractC1602L6v.A0o((2Ks) this.A00, new 1Rc(1SN.A00, C5863Mwm.A00, (Function1) null, 3, false), C6610NOh.A03(this.A01, 138));
                20X r33 = 1Rt.A02;
                long jA06 = Fv6.A03();
                return AbstractC1600L6t.A0Q(Fv6.A0c(r33, 1S9.A06(jA06), jA06), c5949MyA, r32);
            case 38:
                C3142LoI c3142LoI = (C3142LoI) this.A01;
                if (c3142LoI.A05 != null) {
                    2Vu r34 = (2Vu) this.A00;
                    C6608NOf.A02(r34, 33);
                    1G9.A07(new Dhs(r34, (5Bx) null, 20), c3142LoI.A0A);
                }
                return C6566NMo.A00(110);
            case 39:
                2Vu r35 = (2Vu) this.A01;
                if (4HX.A1X(r35)) {
                    LithoScrollView lithoScrollView = ((XLx) this.A00).A01;
                    if (lithoScrollView != null) {
                        lithoScrollView.A0N(130);
                    }
                    C6608NOf.A02(r35, 34);
                }
                return C6566NMo.A00(111);
            case 40:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                2Gk r36 = (2Gk) this.A00;
                C3150LoQ c3150LoQ = (C3150LoQ) this.A01;
                float[] fArr = new float[8];
                int i5 = 0;
                do {
                    fArr[i5] = Fv3.A00(r36, 2J6.A0E());
                    i5++;
                } while (i5 < 8);
                gradientDrawableA09.setCornerRadii(fArr);
                gradientDrawableA09.setColor(ColorStateList.valueOf(5W3.A01(c3150LoQ.A03).FZA(0Rv.A0j)));
                return gradientDrawableA09;
            case 41:
                C3099Lnb c3099Lnb = (C3099Lnb) this.A01;
                String str2 = c3099Lnb.A04;
                int length = str2.length();
                boolean z3 = c3099Lnb.A08;
                if (length == 0) {
                    if (z3) {
                        r2 = (2Gk) this.A00;
                        i = 2132039909;
                    } else {
                        if (!c3099Lnb.A07) {
                            if (c3099Lnb.A06) {
                                return c3099Lnb.A05;
                            }
                            return null;
                        }
                        r2 = (2Gk) this.A00;
                        i = 2132039911;
                    }
                } else if (z3) {
                    r2 = (2Gk) this.A00;
                    i = 2132039910;
                } else {
                    boolean z4 = c3099Lnb.A07;
                    r2 = (2Gk) this.A00;
                    i = 2132039892;
                    if (z4) {
                        i = 2132039912;
                    }
                }
                return 2ZT.A0J(r2, str2, i);
            case 42:
                Fragment fragment = (Fragment) this.A01;
                NIB.A03(this.A00, fragment, LifecycleOwnerKt.getLifecycleScope(fragment), 20);
                return Unit.INSTANCE;
            case 43:
                1PS r37 = ((2Gk) this.A00).A0D;
                float fA0B = AbstractC1602L6v.A0B(r37, 2J6.A0d(100));
                float[] fArr2 = new float[8];
                int i6 = 0;
                do {
                    fArr2[i6] = fA0B;
                    i6++;
                } while (i6 < 8);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr2, null, null));
                shapeDrawable.getPaint().setColor(Fv5.A01(1js.A2N, r37));
                return shapeDrawable;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                C5985Mym c5985Mym = (C5985Mym) this.A01;
                int i7 = C5985Mym.A0l;
                if (((1PK) 19I.A0F(c5985Mym.A0C)).A0K() && 18l.A0F((LifecycleOwner) this.A00).isAtLeast(Lifecycle.State.STARTED)) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 45:
                C5985Mym c5985Mym2 = (C5985Mym) this.A01;
                Object obj7 = this.A00;
                int i8 = C5985Mym.A0l;
                C3895M3l c3895M3lA01 = C5300Mlu.A01(c5985Mym2.A06);
                c3895M3lA01.onStartFlow(null);
                C6616NOn c6616NOnA02 = C6616NOn.A02(obj7, c5985Mym2, 37);
                0YG r38 = c5985Mym2.A0R.EHM();
                if (r38 != null) {
                    ((MZ3) 190.A03(99809)).A00(c5985Mym2.A00, r38, C2491Lcz.A00(c5985Mym2.A0J), c5985Mym2.A06, c3895M3lA01, C6610NOh.A03(c6616NOnA02, 163), false);
                }
                return Unit.INSTANCE;
            case 46:
                1G9.A07(NIB.A02(this.A01, null, 33), LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.A00));
                return Unit.INSTANCE;
            case 47:
                MMS mms = (MMS) 19I.A0F(((C5989Myq) this.A00).A04);
                MYS mys = (MYS) this.A01;
                C2553Lec c2553Lec = mys.A00;
                MsgrArenaLoggingContext msgrArenaLoggingContext = new MsgrArenaLoggingContext(null, c2553Lec != null ? c2553Lec.A01 : null);
                MHW mhw = MHW.MSGR_THREAD;
                EnumC4239MHo enumC4239MHo = EnumC4239MHo.IMPRESSION;
                if (c2553Lec == null || (num2 = c2553Lec.A00) == null || (iIntValue = num2.intValue()) == -1) {
                    enumC4227MHc = null;
                } else if (iIntValue == 0) {
                    enumC4227MHc = EnumC4227MHc.OPEN;
                } else if (iIntValue == 1) {
                    enumC4227MHc = EnumC4227MHc.CLOSED;
                } else {
                    if (iIntValue != 2) {
                        throw 18k.A1A();
                    }
                    enumC4227MHc = EnumC4227MHc.RESOLVED;
                }
                mms.A00(null, null, enumC4239MHo, enumC4227MHc, mhw, null, msgrArenaLoggingContext, null, null, null, null, null, mys.A02);
                return Unit.INSTANCE;
            case 48:
                handler = ((C3394LsM) this.A01).A00;
                obj4 = this.A00;
                handler.removeCallbacks((Runnable) obj4);
                return Unit.INSTANCE;
            case 49:
                C3394LsM c3394LsM = (C3394LsM) this.A01;
                Handler handler2 = c3394LsM.A00;
                Runnable runnable = (Runnable) this.A00;
                handler2.post(runnable);
                return A00(runnable, c3394LsM, 48);
            case 50:
                ((2np) this.A00).A03(((C3685Lx5) this.A01).A04);
                return null;
            case 51:
            case 52:
            case 93:
            case 94:
            case 106:
            case 125:
            default:
                handler = (Handler) this.A00;
                obj4 = this.A01;
                handler.removeCallbacks((Runnable) obj4);
                return Unit.INSTANCE;
            case 53:
                ((2np) this.A00).A03(((C3461LtR) this.A01).A02);
                return null;
            case 54:
                ((2np) this.A00).A00();
                2np r39 = (2np) this.A01;
                AbstractC1600L6t.A1T(r39, AbstractC1602L6v.A0C(r39) + 1);
                return Unit.INSTANCE;
            case 55:
                return ((java.util.Map) ((C4680MZh) this.A01).A01.getValue()).get(this.A00);
            case 56:
                function1 = (Function1) this.A00;
                obj = ((TjC) this.A01).A00;
                function1.invoke(obj);
                return Unit.INSTANCE;
            case 57:
                2np r40 = (2np) this.A01;
                if (Fv7.A1a(r40)) {
                    r40.A02();
                    C6608NOf.A02((2Vu) this.A00, 59);
                }
                return C1629L7w.A00(r40, 45);
            case 58:
                ((7tg) this.A00).A0A((9Sz) this.A01);
                return Unit.INSTANCE;
            case 59:
                M2O m2o = new M2O(this.A01, 0);
                7tg r41 = (7tg) this.A00;
                r41.FRq(m2o);
                return A00(r41, m2o, 58);
            case 60:
                ((C2753Li1) this.A01).A02.A0A((9Sz) this.A00);
                return Unit.INSTANCE;
            case 61:
                M2O m2o2 = new M2O(this.A00, 1);
                C2753Li1 c2753Li1 = (C2753Li1) this.A01;
                c2753Li1.A02.FRq(m2o2);
                return A00(m2o2, c2753Li1, 60);
            case 62:
                Dhj.A14((2np) this.A01);
                Dhj.A14((2np) this.A00);
                return Unit.INSTANCE;
            case 63:
                C3414Lsg c3414Lsg = (C3414Lsg) this.A01;
                if (!c3414Lsg.A03) {
                    return null;
                }
                FbUserSession fbUserSession2 = c3414Lsg.A00;
                Context contextA06 = Fv3.A06(this.A00);
                AQE aqe = c3414Lsg.A01;
                18m.A1A(fbUserSession2, contextA06, aqe);
                API apiCVT = new 5HE(fbUserSession2).CVT(contextA06, aqe);
                if (apiCVT == null || apiCVT.A00 == null) {
                    return null;
                }
                return apiCVT;
            case 64:
                if (((C3072LnA) this.A01).A07) {
                    return null;
                }
                MK5 mk5 = (MK5) Fv4.A0k(this.A00);
                if (!mk5.A01) {
                    return null;
                }
                mk5.A01 = false;
                18l.A1V(false, mk5.A00);
                return null;
            case 65:
                C3072LnA c3072LnA = (C3072LnA) this.A01;
                Object objA0I = c3072LnA.A02;
                List list2 = c3072LnA.A03;
                int iFZ9 = c3072LnA.A01.FZ9(2QF.A0C);
                Function1 function2 = (Function1) this.A00;
                if (c3072LnA.A06 == null) {
                    function2 = null;
                }
                if (!list2.isEmpty() && function2 != null) {
                    objA0I = AbstractC1600L6t.A0I(objA0I);
                    int i9 = 0;
                    for (C2401LbO c2401LbO : NCK.A00(list2, 3)) {
                        int i10 = c2401LbO.A01;
                        if (i10 >= i9 && i10 < objA0I.length() && (i2 = c2401LbO.A00) > 0 && i2 <= objA0I.length() - i10) {
                            i9 = i10 + i2;
                            objA0I.setSpan(new M2Z(c2401LbO, objA0I.subSequence(i10, i9).toString(), function2, iFZ9), i10, i9, 33);
                        }
                    }
                }
                return objA0I;
            case 66:
                ((2np) this.A01).A00();
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 67:
                2np r42 = (2np) this.A00;
                if (Fv3.A0u(r42) == this.A01) {
                    r42.A00();
                }
                return Unit.INSTANCE;
            case 68:
                1cg r43 = 3oJ.A00;
                C3621Lw2 c3621Lw2 = (C3621Lw2) this.A01;
                C4921Mdq c4921Mdq = C3621Lw2.A0q;
                MigColorScheme migColorScheme = c3621Lw2.A05;
                csz.A0n(migColorScheme);
                return 2QY.A04(0AL.A00(Fv3.A06(this.A00), 18.0f), migColorScheme.FZ9(001.A1V(migColorScheme.FZH(3oJ.A00)) ? 1gz.A06 : 1gz.A0I));
            case 69:
                CloseFriendsFeedCloseFriendsInfoBottomSheetFragment closeFriendsFeedCloseFriendsInfoBottomSheetFragment = (CloseFriendsFeedCloseFriendsInfoBottomSheetFragment) this.A01;
                Object obj8 = this.A00;
                if (obj8 instanceof M1K) {
                    i3 = 1;
                } else if (obj8 instanceof M1L) {
                    i3 = 2;
                } else {
                    if (!(obj8 instanceof M1J)) {
                        throw 18k.A1A();
                    }
                    i3 = 3;
                }
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                closeFriendsFeedCloseFriendsInfoBottomSheetFragment.A00 = i3;
                closeFriendsFeedCloseFriendsInfoBottomSheetFragment.A1O();
                return Unit.INSTANCE;
            case 70:
                Context contextA07 = Fv3.A06(this.A00);
                return contextA07.getResources().getDrawable(Xfy.A02(((C3231Lpj) this.A01).A00), contextA07.getTheme());
            case 71:
                ((2np) this.A01).A03(this.A00);
                return null;
            case 72:
                MLN mln = (MLN) this.A00;
                boolean z5 = ((C3191Lp5) this.A01).A0M;
                if (mln.A04 || z5 == mln.A03) {
                    return null;
                }
                mln.A03 = z5;
                function0 = z5 ? mln.A02 : mln.A01;
                function0.invoke();
                return null;
            case 73:
                2np r44 = (2np) this.A00;
                r44.A03(this.A01);
                return C1629L7w.A00(r44, 67);
            case 74:
                List list3 = (List) this.A01;
                Iterable iterable = (Iterable) Fv3.A0w(this.A00);
                csz.A0n(list3);
                csz.A0o(iterable);
                ML6 ml6 = new ML6();
                ml6.A01 = list3;
                ml6.A03 = QJb.A1Y(QJb.A1I(iterable, QJb.A1Z(list3)));
                ml6.A02 = 4HW.A18();
                Iterator it = list3.iterator();
                int size = 0;
                while (it.hasNext()) {
                    if (!ml6.A03.contains(it.next())) {
                        if (size == -1) {
                            size = ml6.A01.size();
                        }
                        ml6.A00 = size;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return ml6;
                    }
                    size++;
                }
                size = ml6.A01.size();
                ml6.A00 = size;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ml6;
            case 75:
                C5306Mm3 c5306Mm3 = (C5306Mm3) Fv4.A0k(this.A00);
                if (c5306Mm3 != null) {
                    c5306Mm3.A03();
                }
                Iterator it2 = ((C4612MWl) this.A01).A00.iterator();
                while (it2.hasNext()) {
                    ((SdB) it2.next()).onPause();
                }
                return Unit.INSTANCE;
            case 76:
                C4612MWl c4612MWl = (C4612MWl) this.A01;
                SUn sUn = new SUn(c4612MWl, 8);
                C6569NMr c6569NMr = new C6569NMr((2np) this.A00, c4612MWl, 75);
                NIU niuA14 = AbstractC1600L6t.A14(c4612MWl, 21);
                MLN mln2 = new MLN();
                mln2.A02 = sUn;
                mln2.A01 = c6569NMr;
                mln2.A00 = niuA14;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mln2;
            case 77:
                4HW.A1R(this.A00);
                obj2 = this.A01;
                18l.A1V(false, (Function1) obj2);
                return Unit.INSTANCE;
            case 78:
                List<Lc5> list4 = ((C3583LvQ) this.A01).A0C.A06;
                LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(list4));
                for (Lc5 lc5 : list4) {
                    linkedHashMapA0m.put(lc5.A06, lc5.A00);
                }
                C2439Lc0 c2439Lc0 = (C2439Lc0) this.A00;
                List<Lc5> list5 = c2439Lc0.A06;
                ArrayList arrayListA02 = 39B.A02(list5);
                for (Lc5 lc6 : list5) {
                    aca acaVar = (aca) linkedHashMapA0m.get(lc6.A06);
                    if (acaVar == null) {
                        acaVar = lc6.A00;
                    }
                    String str3 = lc6.A06;
                    String str4 = lc6.A05;
                    String str5 = lc6.A07;
                    Long l = lc6.A04;
                    Integer num5 = lc6.A03;
                    Integer num6 = lc6.A01;
                    String str6 = lc6.A09;
                    String str7 = lc6.A08;
                    Integer num7 = lc6.A02;
                    18n.A1B(str3, str4, str5, acaVar);
                    Lc5 lc7 = new Lc5();
                    lc7.A06 = str3;
                    lc7.A05 = str4;
                    lc7.A07 = str5;
                    lc7.A00 = acaVar;
                    lc7.A04 = l;
                    lc7.A03 = num5;
                    lc7.A01 = num6;
                    lc7.A09 = str6;
                    lc7.A08 = str7;
                    lc7.A02 = num7;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(lc7);
                }
                String str8 = c2439Lc0.A02;
                String str9 = c2439Lc0.A03;
                String str10 = c2439Lc0.A04;
                Long l2 = c2439Lc0.A01;
                boolean z6 = c2439Lc0.A07;
                int i11 = c2439Lc0.A00;
                String str11 = c2439Lc0.A05;
                csz.A0n(str8);
                csz.A0o(str9);
                C2439Lc0 c2439Lc1 = new C2439Lc0();
                c2439Lc1.A02 = str8;
                c2439Lc1.A03 = str9;
                c2439Lc1.A04 = str10;
                c2439Lc1.A01 = l2;
                c2439Lc1.A06 = arrayListA02;
                c2439Lc1.A07 = z6;
                c2439Lc1.A00 = i11;
                c2439Lc1.A05 = str11;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2439Lc1;
            case 79:
                Function0 function3 = ((C3583LvQ) this.A01).A0J;
                if (function3 != null) {
                    function3.invoke();
                }
                Function1 function4 = (Function1) this.A00;
                Unit unit = Unit.INSTANCE;
                function4.invoke(unit);
                return unit;
            case 80:
                C3538Luh c3538Luh = (C3538Luh) this.A01;
                Fuk fuk = C3538Luh.A07;
                if (!c3538Luh.A01.A07) {
                    C4664MYm c4664MYm = (C4664MYm) this.A00;
                    if (!c4664MYm.A04) {
                        c4664MYm.A04 = true;
                        Runnable runnable2 = c4664MYm.A01;
                        if (runnable2 != null) {
                            c4664MYm.A00.removeCallbacks(runnable2);
                        }
                        c4664MYm.A01 = null;
                        c3538Luh.A01.A01.invoke();
                    }
                }
                return Unit.INSTANCE;
            case 81:
                return Fv6.A0H(AbstractC1602L6v.A03((2Gk) this.A01, ((MLO) this.A00).A03));
            case 82:
                return Fv6.A0H(AbstractC1602L6v.A03((2Gk) this.A01, ((MLO) this.A00).A04));
            case 83:
                C3538Luh c3538Luh2 = (C3538Luh) this.A01;
                Fuk fuk2 = C3538Luh.A07;
                Fuk fuk3 = c3538Luh2.A01.A05;
                if (fuk3 == null || 18n.A1X(fuk3)) {
                    obj3 = this.A00;
                    4HW.A1R(obj3);
                }
                return Unit.INSTANCE;
            case 84:
                2Gk r45 = (2Gk) this.A00;
                C3538Luh c3538Luh3 = (C3538Luh) this.A01;
                Fuk fuk4 = C3538Luh.A07;
                return Integer.valueOf(Fv5.A02(r45, c3538Luh3.A00));
            case 85:
                java.util.Map map = (java.util.Map) Fv3.A0w(this.A00);
                AbstractCollection abstractCollection = (AbstractCollection) this.A01;
                objA13 = 18k.A13();
                Iterator itA17 = 001.A17(map);
                while (itA17.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA17);
                    if (abstractCollection.contains(entryA1A.getKey())) {
                        002.A0j((AbstractMap) objA13, entryA1A);
                    }
                }
                return objA13;
            case 86:
                List list6 = (List) this.A01;
                java.util.Map map2 = (java.util.Map) this.A00;
                boolean zA1S = 18m.A1S(list6, map2);
                HashSet hashSetA1G = QJb.A1G(list6);
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                Iterator itA18 = 001.A17(map2);
                while (itA18.hasNext()) {
                    java.util.Map.Entry entryA1A2 = 001.A1A(itA18);
                    if (hashSetA1G.contains(entryA1A2.getKey())) {
                        002.A0j(linkedHashMapA13, entryA1A2);
                    }
                }
                Set setKeySet = linkedHashMapA13.keySet();
                HashMap map3 = new HashMap(list6.size());
                int i12 = 0;
                for (Object obj9 : list6) {
                    if (!setKeySet.contains(obj9)) {
                        001.A1H(obj9, map3, i12);
                        i12++;
                    }
                }
                boolean zIsEmpty = setKeySet.isEmpty();
                ArrayList arrayListA03 = 39B.A02(list6);
                for (Object obj10 : list6) {
                    boolean zContains = setKeySet.contains(obj10);
                    int iA04 = zContains ? -1 : 4HW.A04((Number) map3.get(obj10), -1);
                    boolean z7 = true;
                    boolean z8 = true;
                    if (iA04 != 0) {
                        z8 = false;
                        if (iA04 != zA1S || zIsEmpty) {
                            z7 = false;
                            if (iA04 >= 0 || iA04 >= 3) {
                                z2 = false;
                                if (zContains) {
                                    z2 = true;
                                }
                            } else {
                                z2 = true;
                            }
                        } else {
                            z2 = true;
                        }
                    } else {
                        z7 = false;
                        if (iA04 >= 0) {
                            z2 = false;
                            if (zContains) {
                                z2 = true;
                            }
                        } else {
                            z2 = false;
                            if (zContains) {
                                z2 = true;
                            }
                        }
                    }
                    int iA05 = 4HW.A04((Number) linkedHashMapA13.get(obj10), iA04);
                    MLP mlp = new MLP();
                    mlp.A02 = z8;
                    mlp.A04 = z7;
                    mlp.A01 = zContains;
                    mlp.A03 = z2;
                    mlp.A00 = iA05;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA03.add(mlp);
                }
                return arrayListA03;
            case 87:
                ((C3661Lwh) this.A01).A05.A01 = null;
                LAZ laz = (LAZ) this.A00;
                laz.A01 = 0.0f;
                laz.A03.setStrokeWidth(0.0f);
                laz.A04.setStrokeWidth(0.0f);
                laz.A02 = null;
                laz.A00 = 0.0f;
                return Unit.INSTANCE;
            case 88:
                return Integer.valueOf(Fv5.A02((2Gk) this.A00, ((C2845LjV) this.A01).A00));
            case 89:
                4HW.A1R(this.A00);
                obj3 = this.A01;
                4HW.A1R(obj3);
                return Unit.INSTANCE;
            case 90:
                1xf r46 = (1xf) this.A01;
                if (!r46.element) {
                    r46.element = true;
                    obj2 = this.A00;
                    18l.A1V(false, (Function1) obj2);
                }
                return Unit.INSTANCE;
            case 91:
            case 103:
            case 163:
                handler = (Handler) this.A01;
                obj4 = this.A00;
                handler.removeCallbacks((Runnable) obj4);
                return Unit.INSTANCE;
            case 92:
                ValueAnimator valueAnimator = (ValueAnimator) this.A00;
                valueAnimator.removeAllListeners();
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.cancel();
                ((2np) this.A01).A00();
                return Unit.INSTANCE;
            case 95:
                C4806Mby c4806Mby = (C4806Mby) ANS.A0j(this.A00);
                Object obj11 = this.A01;
                csz.A0n(obj11);
                c4806Mby.A05.remove(obj11);
                return Unit.INSTANCE;
            case 96:
                ((Handler) this.A00).removeCallbacks((VW2) this.A01);
                return Unit.INSTANCE;
            case 97:
                TgN tgN = (TgN) this.A01;
                if (tgN.A00 <= 0) {
                    function0A03 = L75.A04(23);
                } else {
                    Handler handlerA08 = 001.A07();
                    VW2 vw2 = new VW2(handlerA08, (2Vu) this.A00, tgN, (AaG) 195.A02(65942), HqB.A01(tgN.A00));
                    handlerA08.postDelayed(vw2, 250L);
                    function0A03 = A03(handlerA08, vw2, 96);
                }
                return Fv3.A0K(function0A03);
            case 98:
                function1 = ((C3372Ls0) this.A01).A00;
                obj = ((C2452LcJ) this.A00).A01;
                function1.invoke(obj);
                return Unit.INSTANCE;
            case 99:
                lifecycle = ((ThE) this.A01).A02;
                obj5 = this.A00;
                lifecycle.removeObserver((LifecycleObserver) obj5);
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                C5487Mqg c5487Mqg = new C5487Mqg(this.A00, 1);
                ThE thE = (ThE) this.A01;
                thE.A02.addObserver(c5487Mqg);
                return A00(c5487Mqg, thE, 99);
            case 101:
            case 130:
                lifecycle = (Lifecycle) this.A00;
                obj5 = this.A01;
                lifecycle.removeObserver((LifecycleObserver) obj5);
                return Unit.INSTANCE;
            case 102:
                Lifecycle lifecycle2 = (Lifecycle) this.A01;
                if (lifecycle2 == null) {
                    return null;
                }
                C5487Mqg c5487Mqg2 = new C5487Mqg(this.A00, 2);
                lifecycle2.addObserver(c5487Mqg2);
                return A00(lifecycle2, c5487Mqg2, 101);
            case 104:
                OMt oMt = (OMt) this.A01;
                long j2 = OMt.A0C;
                oMt.A01.removeObserver((Observer) this.A00);
                return Unit.INSTANCE;
            case 105:
                C5489Mqi c5489Mqi = new C5489Mqi(this.A00, 1);
                OMt oMt2 = (OMt) this.A01;
                long j3 = OMt.A0C;
                oMt2.A01.observeForever(c5489Mqi);
                return A00(c5489Mqi, oMt2, 104);
            case 107:
                C3481Ltl c3481Ltl = (C3481Ltl) this.A01;
                List list7 = C3481Ltl.A0H;
                return 2QY.A04(Fv3.A00((2Gk) this.A00, 2J6.A0M()), c3481Ltl.A03.ChO());
            case 108:
                C5773MvJ c5773MvJ = ((C2925Lkn) this.A01).A01;
                Object obj12 = this.A00;
                csz.A0n(obj12);
                c5773MvJ.A03.remove(obj12);
                return Unit.INSTANCE;
            case 109:
                return A00(this.A00, this.A01, 108);
            case 110:
                2np r47 = (2np) this.A00;
                5Jf r48 = (5Jf) Fv3.A0u(r47);
                if (r48 != null) {
                    r48.AUe((CancellationException) null);
                }
                r47.A03((Object) null);
                2np r49 = (2np) this.A01;
                AbstractC1603L6w.A1L(r49);
                r49.A03((Object) null);
                return Unit.INSTANCE;
            case 111:
                ((2np) this.A00).A00();
                Function0 function5 = ((C3162Loc) this.A01).A09;
                if (function5 != null) {
                    function5.invoke();
                }
                return Unit.INSTANCE;
            case 112:
                int iA06 = Fv7.A04((2Vu) this.A00);
                if (iA06 >= 0) {
                    function1 = ((C2673Lgj) this.A01).A01;
                    obj = ((C4632MXg) MV4.A00.get(iA06)).A01;
                    function1.invoke(obj);
                }
                return Unit.INSTANCE;
            case 113:
                3EZ r50 = (3EZ) this.A00;
                if (r50 == null) {
                    return null;
                }
                P3X p3x = ((C2849LjZ) this.A01).A02;
                3EZ cachedNullableTree = r50.getCachedNullableTree(-374028873, 37K.class, 721913897);
                37K r51 = cachedNullableTree != null ? (37K) cachedNullableTree.getCachedNullableTree(-1114704486, 37K.class, 1543748046) : null;
                MontageArchiveFragment montageArchiveFragment = p3x.A01;
                montageArchiveFragment.A04 = r51;
                if (r51 != null && !((RrW) r51.getCachedPaginableTreeList("archived_montage_messages_pagination", 37K.class, 1213604567)).list.isEmpty()) {
                    MontageArchiveFragment.A03(montageArchiveFragment);
                    return null;
                }
                1PS r52 = montageArchiveFragment.A05;
                if (r52 == null) {
                    csz.A0x("componentContext");
                    throw 0S4.createAndThrow();
                }
                FbUserSession fbUserSession3 = p3x.A00;
                String str12 = null;
                if (montageArchiveFragment.isAdded()) {
                    int i13 = 2132019080;
                    Context context = montageArchiveFragment.getContext();
                    if (context != null) {
                        Resources resourcesA04 = r52.A04();
                        0ry r53 = montageArchiveFragment.A02;
                        r53.getClass();
                        String strA0o = HqD.A0o(resourcesA04, 3GX.A00(context, r53, montageArchiveFragment.A0E), 2132019078);
                        String string = resourcesA04.getString(2132030353);
                        if (montageArchiveFragment.A0A) {
                            i13 = 2132019081;
                            strA0o = 18l.A0i(7Bs.A0A(montageArchiveFragment), 2132019079);
                        } else {
                            str12 = string;
                        }
                        int iA09 = montageArchiveFragment.A0A ? ((1zy) 19I.A0F(montageArchiveFragment.A0F)).A09(fbUserSession3, 1i4.A4O, 1zw.A07) : 2132477602;
                        MigColorScheme migColorScheme2 = montageArchiveFragment.A09;
                        migColorScheme2.getClass();
                        String strA04 = 8sO.A04(r52, i13);
                        Drawable drawableA03 = 8sO.A03(r52, 2132542466);
                        boolean z9 = montageArchiveFragment.A0A;
                        C4607MWg c4607MWg = new C4607MWg(montageArchiveFragment);
                        ViewOnClickListenerC5443Mpy viewOnClickListenerC5443Mpy = new ViewOnClickListenerC5443Mpy(montageArchiveFragment, 12);
                        c3101Lnd = new C3101Lnd();
                        c3101Lnd.A04 = migColorScheme2;
                        c3101Lnd.A07 = strA04;
                        c3101Lnd.A01 = drawableA03;
                        c3101Lnd.A03 = c4607MWg;
                        c3101Lnd.A02 = viewOnClickListenerC5443Mpy;
                        c3101Lnd.A06 = strA0o;
                        c3101Lnd.A05 = str12;
                        c3101Lnd.A08 = z9;
                        c3101Lnd.A00 = iA09;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c3101Lnd = null;
                    }
                } else {
                    c3101Lnd = null;
                }
                LithoView lithoView = montageArchiveFragment.A06;
                if (lithoView == null) {
                    Fv3.A18();
                    throw 0S4.createAndThrow();
                }
                lithoView.A12(new 2IP(1Rt.A02, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, ANS.A0v(c3101Lnd), false));
                return null;
            case 114:
                return new LE7(Fv4.A06(this.A00).getDimension(2132410376));
            case 115:
                return RpZ.A03((2Gk) this.A00, ((Qq6) this.A01).A02);
            case 116:
                return Integer.valueOf(Fv4.A06(this.A00).getDimensionPixelSize(2132410438) + (((C3357Lrl) this.A01).A02.A01 == aYc.A02 ? 2QH.A05.A00() : 0));
            case 117:
                return new 8w1(Fv4.A06(this.A00).getDimension(2132410395), ((C3357Lrl) this.A01).A03.B7c());
            case 118:
                return Boolean.valueOf(((C3599Lvg) this.A01).A02.F8X((7Gy) this.A00));
            case 119:
                return Boolean.valueOf(245.A00(((C3599Lvg) this.A01).A00));
            case 120:
                C3599Lvg c3599Lvg = (C3599Lvg) this.A01;
                return 2Q3.A02((Context) this.A00, c3599Lvg.A00, c3599Lvg.A09);
            case 121:
                7HR r54 = 1Y8.A0A("IMPLEMENTATION");
                GPV gpv = (GPV) this.A01;
                2Gk r55 = (2Gk) this.A00;
                try {
                    iBuO = r54.A01.BuO(gpv.A03.A01);
                    break;
                } catch (IllegalArgumentException unused) {
                    iBuO = r54.A01.BuO(7HS.A1H);
                }
                return r55.A0D.A0B.getDrawable(iBuO);
            case 122:
                return Integer.valueOf(C5176MiH.A01.A00(((C3178Los) this.A01).A03, MCR.RingRegular));
            case 123:
                C2372Lav c2372Lav = (C2372Lav) this.A00;
                if (c2372Lav != null && (threadKey = c2372Lav.A00) != null) {
                    LCZ lcz = (LCZ) this.A01;
                    float f = NestedScrollView.A0T;
                    NSH nsh = lcz.A07;
                    if (nsh != null) {
                        AiBotThreadNullStateCreator aiBotThreadNullStateCreator = ((C5774MvK) nsh).A00;
                        FbUserSession fbUserSessionA00 = AiBotThreadNullStateCreator.A00(aiBotThreadNullStateCreator);
                        if (1y8.A0F(fbUserSessionA00)) {
                            ((K4w) 18k.A0n(aiBotThreadNullStateCreator.A0D)).A04(((5ly) 18k.A0n(aiBotThreadNullStateCreator.A07)).A00, fbUserSessionA00, (Long) null, 18m.A0j(aiBotThreadNullStateCreator.A0L), ((5ly) 18k.A0n(aiBotThreadNullStateCreator.A07)).A04.toString(), ((5ly) 18k.A0n(aiBotThreadNullStateCreator.A07)).A01.toString(), 0SF.A0b("custom_keep_chatting_", 18m.A0j(threadKey)), "keep_chatting");
                        }
                    }
                }
                return Unit.INSTANCE;
            case 124:
                2Gk r56 = (2Gk) this.A00;
                C2763LiB c2763LiB = (C2763LiB) this.A01;
                Drawable drawableA0C = AbstractC1601L6u.A0C(r56, c2763LiB.A01);
                drawableA0C.setTint(c2763LiB.A00);
                return drawableA0C;
            case 126:
                2Vu r57 = (2Vu) this.A00;
                if (Fv7.A1b(r57)) {
                    return ((C3562Lv5) this.A01).A03;
                }
                String strA10 = Fv8.A10(r57);
                Locale locale = Locale.ROOT;
                String lowerCase = strA10.toLowerCase(locale);
                List list8 = ((C3562Lv5) this.A01).A03;
                objA13 = 001.A0z();
                for (Object obj13 : list8) {
                    if (QJX.A1F(((Qku) obj13).A05.toLowerCase(locale), lowerCase)) {
                        objA13.add(obj13);
                    }
                }
                return objA13;
            case 127:
                VlK vlK = ((InterfaceC6656NQb) this.A00).A0C;
                if (vlK == null) {
                    csz.A0x("dataHandler");
                    throw 0S4.createAndThrow();
                }
                vlK.EA8(((LFL) this.A01).A00);
                return Unit.INSTANCE;
            case 128:
                lifecycle = ((ThH) this.A01).A02;
                obj5 = this.A00;
                lifecycle.removeObserver((LifecycleObserver) obj5);
                return Unit.INSTANCE;
            case 129:
                C5487Mqg c5487Mqg3 = new C5487Mqg(this.A00, 3);
                ThH thH = (ThH) this.A01;
                thH.A02.addObserver(c5487Mqg3);
                return A00(c5487Mqg3, thH, 128);
            case 131:
                Lifecycle lifecycle3 = (Lifecycle) this.A01;
                if (lifecycle3 == null) {
                    return null;
                }
                C5487Mqg c5487Mqg4 = new C5487Mqg(this.A00, 4);
                lifecycle3.addObserver(c5487Mqg4);
                return A00(lifecycle3, c5487Mqg4, 130);
            case 132:
                ViewTreeObserverOnGlobalLayoutListenerC5463MqI viewTreeObserverOnGlobalLayoutListenerC5463MqI = (ViewTreeObserverOnGlobalLayoutListenerC5463MqI) this.A01;
                View view = viewTreeObserverOnGlobalLayoutListenerC5463MqI.A02;
                view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC5463MqI);
                view.removeOnLayoutChangeListener(viewTreeObserverOnGlobalLayoutListenerC5463MqI);
                ViewTreeObserverOnGlobalLayoutListenerC5463MqI.A00(viewTreeObserverOnGlobalLayoutListenerC5463MqI);
                obj2 = this.A00;
                18l.A1V(false, (Function1) obj2);
                return Unit.INSTANCE;
            case 133:
            case 140:
                function1 = (Function1) this.A00;
                obj = this.A01;
                function1.invoke(obj);
                return Unit.INSTANCE;
            case 134:
                Object obj14 = ((1G5) this.A01).element;
                if (obj14 == null) {
                    csz.A0x("tracker");
                    throw 0S4.createAndThrow();
                }
                ViewTreeObserverOnGlobalLayoutListenerC5463MqI viewTreeObserverOnGlobalLayoutListenerC5463MqI2 = (ViewTreeObserverOnGlobalLayoutListenerC5463MqI) obj14;
                View view2 = viewTreeObserverOnGlobalLayoutListenerC5463MqI2.A02;
                view2.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC5463MqI2);
                view2.removeOnLayoutChangeListener(viewTreeObserverOnGlobalLayoutListenerC5463MqI2);
                ViewTreeObserverOnGlobalLayoutListenerC5463MqI.A00(viewTreeObserverOnGlobalLayoutListenerC5463MqI2);
                ViewOnAttachStateChangeListenerC5485Mqe viewOnAttachStateChangeListenerC5485Mqe = (ViewOnAttachStateChangeListenerC5485Mqe) this.A00;
                viewOnAttachStateChangeListenerC5485Mqe.A03.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5485Mqe);
                Lifecycle lifecycle4 = viewOnAttachStateChangeListenerC5485Mqe.A00;
                if (lifecycle4 != null) {
                    lifecycle4.removeObserver(viewOnAttachStateChangeListenerC5485Mqe);
                }
                viewOnAttachStateChangeListenerC5485Mqe.A00 = null;
                viewOnAttachStateChangeListenerC5485Mqe.A01 = false;
                C4669MYr c4669MYr = viewOnAttachStateChangeListenerC5485Mqe.A06;
                c4669MYr.A05.remove(viewOnAttachStateChangeListenerC5485Mqe);
                if (c4669MYr.A03 == null) {
                    C4669MYr.A00(c4669MYr);
                }
                return Unit.INSTANCE;
            case 135:
                ((TextView) this.A00).removeTextChangedListener((TextWatcher) this.A01);
                return Unit.INSTANCE;
            case 136:
                View view3 = (View) this.A00;
                if (view3.getOnFocusChangeListener() == this.A01) {
                    view3.setOnFocusChangeListener(null);
                }
                return Unit.INSTANCE;
            case 137:
                Number number = (Number) this.A00;
                if (number != null) {
                    MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = (MessageRepliesBottomSheetFragment) this.A01;
                    if (MessageRepliesBottomSheetFragment.A0G(messageRepliesBottomSheetFragment, number.longValue(), true)) {
                        MessageRepliesBottomSheetFragment.A09(messageRepliesBottomSheetFragment);
                    }
                }
                return Unit.INSTANCE;
            case 138:
                String str13 = ((C3177Lor) this.A01).A03;
                if (str13 == null) {
                    return null;
                }
                ((62i) this.A00).A06(str13, 0);
                return null;
            case 139:
                if (AbstractC1602L6v.A1Z(this.A00)) {
                    return null;
                }
                QqK qqK = (QqK) this.A01;
                qqK.A09.A09(qqK.A00);
                return null;
            case 141:
                hVi hvi = ((C3615Lvw) this.A01).A02;
                if (hvi != null) {
                    return hvi;
                }
                RectF rectF = hVi.A1B;
                Resources resourcesA08 = Fv7.A08((2Gk) this.A00);
                return new hVi(resourcesA08, 0Rv.A01, 0Rv.A00, (int) (resourcesA08.getConfiguration().screenHeightDp * resourcesA08.getDisplayMetrics().density), resourcesA08.getDisplayMetrics().widthPixels, true, false, false, false, false, false, true, false, false, false, false);
            case 142:
                MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = (MsgrQuicksnapArchiveReaction) this.A00;
                boolean z10 = ((C3615Lvw) this.A01).A0A;
                csz.A0n(msgrQuicksnapArchiveReaction);
                if (z10) {
                    return QJb.A1S(msgrQuicksnapArchiveReaction.A03, 3);
                }
                String strA00 = msgrQuicksnapArchiveReaction.A00();
                return strA00.length() == 0 ? QJa.A00 : Collections.singletonList(strA00);
            case 143:
                List listA11 = 7Bs.A11(((MsgrQuicksnapArchiveReaction) this.A01).A01, QJb.A14(" ", "", "", (Iterable) this.A00));
                ArrayList arrayListA0z3 = 001.A0z();
                for (Object obj15 : listA11) {
                    String str14 = (String) obj15;
                    if (str14 != null && !QJX.A19(str14)) {
                        arrayListA0z3.add(obj15);
                    }
                }
                return QJb.A14(" ", "", "", arrayListA0z3);
            case 144:
                return Integer.valueOf(Fv5.A02((2Gk) this.A00, ((C3479Ltj) this.A01).A00));
            case 145:
                Dhj.A14((2np) this.A01);
                Fv4.A1G((1PX) this.A00, 0.0f);
                return Unit.INSTANCE;
            case 146:
                return 18m.A0O(18l.A0M(((Qqj) this.A01).A01), 72341439839347352L);
            case 147:
                return 0Uz.A01(A03(this.A00, this.A01, 146));
            case 148:
                Bitmap bitmap = (Bitmap) this.A00;
                if (bitmap == null) {
                    return null;
                }
                LAN lan = new LAN((Resources) this.A01, bitmap);
                lan.A06 = true;
                lan.A05 = true;
                lan.A00 = Math.min(lan.A01, lan.A02) / 2;
                lan.A0A.setShader(lan.A08);
                lan.invalidateSelf();
                return lan;
            case 149:
                handlerA07 = 001.A07();
                runnableC6281N9i = new NAQ((2np) this.A00, (2Vu) this.A01);
                handlerA07.post(runnableC6281N9i);
                return Unit.INSTANCE;
            case 150:
                5Jf r58 = (5Jf) this.A00;
                r58.AUe((CancellationException) null);
                2np r59 = (2np) this.A01;
                if (Fv3.A0u(r59) == r58) {
                    r59.A03((Object) null);
                }
                return Unit.INSTANCE;
            case 151:
                AbstractC1602L6v.A1K((1PX) this.A01, this.A00);
                return Unit.INSTANCE;
            case 152:
                C5715MuN c5715MuN = (C5715MuN) this.A00;
                if (c5715MuN == null) {
                    return null;
                }
                1PX r60 = (1PX) this.A01;
                c5715MuN.FF7(r60);
                csz.A0n(c5715MuN);
                r60.A01.add(c5715MuN);
                return Fv3.A0K(new C6569NMr(r60, c5715MuN, 151));
            case 153:
                return ((1zx) ANS.A0j(this.A00)).A0C(1i4.A3n, C3616Lvx.A0I, ((C3616Lvx) this.A01).A00);
            case 154:
                return ((1zx) ANS.A0j(this.A00)).A0C(1i4.A4h, C3616Lvx.A0I, ((C3616Lvx) this.A01).A00);
            case 155:
                C3616Lvx c3616Lvx = (C3616Lvx) this.A01;
                if (c3616Lvx.A0C == null) {
                    return null;
                }
                Context contextA08 = Fv3.A06(this.A00);
                int i14 = c3616Lvx.A00;
                csz.A0n(contextA08);
                Drawable drawable = contextA08.getDrawable(2132607365);
                if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                    return null;
                }
                AbstractC1602L6v.A1A(drawableMutate, i14);
                return drawableMutate;
            case 156:
                List list9 = ((C3574LvH) this.A01).A08;
                19I r61 = (19I) this.A00;
                ArrayList arrayListA0z4 = 001.A0z();
                Iterator it3 = list9.iterator();
                while (it3.hasNext()) {
                    String strA0n = 001.A0n(it3);
                    Drawable drawableBaN = ((4O7) 19I.A0F(r61)).BaN(strA0n, B69.A00);
                    if (drawableBaN != null) {
                        18l.A1P(strA0n, drawableBaN, arrayListA0z4);
                    }
                }
                return arrayListA0z4;
            case 157:
                AbstractC1602L6v.A1K((1PX) this.A00, this.A01);
                return Unit.INSTANCE;
            case 158:
                hVi hvi2 = ((C3627Lw9) this.A01).A03;
                if (!hvi2.A0o) {
                    return null;
                }
                C4314MKl c4314MKl = (C4314MKl) this.A00;
                ShapeDrawable shapeDrawableA04 = 2QY.A04(hvi2.A0V, c4314MKl.A01);
                shapeDrawableA04.setAlpha(c4314MKl.A00);
                return shapeDrawableA04;
            case 159:
                hVi hvi3 = ((C3627Lw9) this.A01).A03;
                if (!hvi3.A0n) {
                    return null;
                }
                float layoutDirection = (1 - (18l.A09(Fv3.A06(this.A00)).getLayoutDirection() * 2)) * ((hvi3.A0P + AbstractC1600L6t.A01(hvi3.A0X)) - hvi3.A0Q);
                C5711MuJ c5711MuJ = new C5711MuJ();
                int iA07 = 20T.A01(Math.abs(layoutDirection)) + 1;
                Float[] fArr3 = new Float[iA07];
                for (int i15 = 0; i15 < iA07; i15++) {
                    fArr3[i15] = AbstractC1600L6t.A0t(i15, Math.signum(layoutDirection));
                }
                c5711MuJ.A03 = fArr3;
                c5711MuJ.A02 = new 1PX(fArr3[0]);
                Float[] fArr4 = new Float[iA07];
                for (int i16 = 0; i16 < iA07; i16++) {
                    Float[] fArr5 = c5711MuJ.A03;
                    fArr4[i16] = Float.valueOf(fArr5[i16].floatValue() - 18k.A02(18r.A05(fArr5)));
                }
                c5711MuJ.A04 = fArr4;
                c5711MuJ.A01 = new 1PX(18r.A05(fArr4));
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5711MuJ;
            case 160:
                AbstractC1602L6v.A1K((1PX) this.A00, this.A01);
                return Unit.INSTANCE;
            case 161:
                2np r62 = (2np) this.A00;
                1PX r63 = (1PX) this.A01;
                Dhj.A14(r62);
                r62.A00();
                Fv4.A1G(r63, 0.0f);
                return Unit.INSTANCE;
            case 162:
                return Fv3.A0K(new C6569NMr((1PX) this.A01, (2np) this.A00, 161));
            case 164:
                if (!AbstractC1602L6v.A1Z(this.A00)) {
                    return null;
                }
                C3438Lt4 c3438Lt4 = (C3438Lt4) this.A01;
                5jK r64 = C3438Lt4.A0C;
                function0 = c3438Lt4.A07;
                function0.invoke();
                return null;
            case 165:
                C3565Lv8 c3565Lv8 = (C3565Lv8) this.A01;
                hVi hvi4 = c3565Lv8.A02;
                if (hvi4 == null || !hvi4.A0v) {
                    return null;
                }
                return C3565Lv8.A03((2Gk) this.A00, c3565Lv8);
            case 166:
                if (Fv7.A1a((2np) this.A00)) {
                    C6608NOf.A02((2Vu) this.A01, 152);
                }
                return Unit.INSTANCE;
            case 167:
                1qo r65 = (1qo) this.A00;
                FbUserSession fbUserSession4 = ((C3541Luk) this.A01).A00;
                z = false;
                csz.A0q(fbUserSession4, 0);
                if (1qo.A0N(fbUserSession4, r65)) {
                    r3 = 1B2.A06();
                    j = 72341439861498627L;
                    if (18k.A1Y(r3, j)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 168:
                1qo r66 = (1qo) this.A00;
                FbUserSession fbUserSession5 = ((C3541Luk) this.A01).A00;
                z = false;
                csz.A0q(fbUserSession5, 0);
                if (1qo.A0N(fbUserSession5, r66)) {
                    r3 = 1B2.A06();
                    j = 72341439861564164L;
                    if (18k.A1Y(r3, j)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 169:
                return new 5HE(((C3541Luk) this.A01).A00).CVT(Fv3.A06(this.A00), AQE.A03);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6569NMr(1PX r2, C5715MuN c5715MuN, int i) {
        super(0);
        this.$t = i;
        if (151 - i != 0) {
            this.A00 = c5715MuN;
            this.A01 = r2;
        } else {
            this.A01 = r2;
            this.A00 = c5715MuN;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6569NMr(2np r2, 2Vu r3, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 57:
            case 66:
                this.A01 = r2;
                this.A00 = r3;
                break;
            default:
                this.A00 = r2;
                this.A01 = r3;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6569NMr(2np r2, 2np r3, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 54:
            case 110:
                this.A00 = r2;
                this.A01 = r3;
                break;
            default:
                this.A01 = r2;
                this.A00 = r3;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6569NMr(Object obj, Object obj2, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6569NMr(2np r2, C4612MWl c4612MWl, int i) {
        super(0);
        this.$t = i;
        if (75 - i != 0) {
            this.A01 = c4612MWl;
            this.A00 = r2;
        } else {
            this.A00 = r2;
            this.A01 = c4612MWl;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6569NMr(Handler handler, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 51:
            case 52:
            case 93:
            case 94:
            case 106:
            case 125:
                this.A00 = handler;
                this.A01 = runnable;
                break;
            default:
                this.A01 = handler;
                this.A00 = runnable;
                break;
        }
    }
}
