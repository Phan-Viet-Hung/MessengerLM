package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.InputFilter;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.MaterialYouTheme;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.staggeredgrid.HorizontalStaggeredLayoutManager;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.closefriendsfeed.fragment.CloseFriendsFeedFragmentNavigation;
import com.facebook.messaging.closefriendsfeed.ui.CloseFriendsFeedCloseFriendsInfoBottomSheetFragment;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.gadget.data.model.PetAction;
import com.facebook.messaging.inbox2.activenow.upsell.plugins.inboxtray.impl.ActiveNowUpsellInboxTrayImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.activenowmidcard.component.ActiveNowFooterColorScheme;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L7w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1629L7w extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1629L7w(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public static 2ac A00(Object obj, int i) {
        return new 2ac(new C1629L7w(obj, i));
    }

    public static Object A01(2Gk r1, Object obj, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C1629L7w(obj, i), objArr);
    }

    public static 0V3 A02(Integer num, Object obj, int i) {
        return 0Uz.A00(num, new C1629L7w(obj, i));
    }

    public static C1629L7w A03(Object obj, int i) {
        return new C1629L7w(obj, i);
    }

    public static void A04(2Gk r1, Object obj, Object[] objArr, int i) {
        2Vw.A00(r1, new C1629L7w(obj, i), objArr);
    }

    public static void A05(2lT r4) {
        2lT.A02(r4).A01(r4.A03, r4.A04, "MSGR_MIMICRY");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:121:0x03f8 A[PHI: r3
      0x03f8: PHI (r3v75 android.content.Context) = (r3v73 android.content.Context), (r3v74 android.content.Context), (r3v76 android.content.Context) binds: [B:119:0x03f1, B:114:0x03ce, B:111:0x03bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:213:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:272:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:311:0x08db  */
    /* JADX WARN: Code duplicated, block: B:314:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:374:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:5:0x000b A[PHI: r0
      0x000b: PHI (r0v526 kotlin.jvm.functions.Function0) = 
      (r0v369 kotlin.jvm.functions.Function0)
      (r0v421 kotlin.jvm.functions.Function0)
      (r0v464 kotlin.jvm.functions.Function0)
      (r0v518 kotlin.jvm.functions.Function0)
      (r0v521 kotlin.jvm.functions.Function0)
      (r0v524 kotlin.jvm.functions.Function0)
      (r0v528 kotlin.jvm.functions.Function0)
     binds: [B:132:0x047a, B:90:0x0317, B:98:0x0352, B:10:0x001f, B:9:0x0018, B:8:0x0011, B:4:0x0007] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.LCa, android.view.View] */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4, 0Up {
        Fqo fqoA04;
        7jE r3;
        float fA01;
        boolean zAreAnimatorsEnabled;
        int iIntValue;
        boolean z;
        Object obj;
        C4631MXf c4631MXf;
        Function1 function1;
        Ulg ulg;
        List list;
        Function0 function0;
        Context context;
        String str;
        switch (this.$t) {
            case 0:
                return C5244MkU.A00(((AiBotImmersivePreviewTabViewModel) this.A00).A00);
            case TonePalette.NEUTRAL /* 1 */:
                function0 = ((C3413Lsf) this.A00).A04;
                function0.invoke();
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                function0 = ((C3413Lsf) this.A00).A06;
                function0.invoke();
                return Unit.INSTANCE;
            case 3:
                function0 = ((C3413Lsf) this.A00).A02;
                function0.invoke();
                return Unit.INSTANCE;
            case 4:
                J3m j3m = (J3m) this.A00;
                C5277Ml4 c5277Ml4 = (C5277Ml4) j3m.A08.getValue();
                FbUserSession fbUserSessionA01 = J3m.A01(j3m);
                String str2 = J3m.A02(j3m).A04;
                boolean zA1Q = 18m.A1Q(fbUserSessionA01, str2);
                C5277Ml4.A00(EnumC4244MHt.A0W, fbUserSessionA01, c5277Ml4, str2, null);
                Context context2 = j3m.getContext();
                if (context2 != null) {
                    LinkedHashMap linkedHashMapA13 = 18k.A13();
                    Boolean boolValueOf = Boolean.valueOf(zA1Q);
                    BitSet bitSetA0y = Fv3.A0y(4);
                    linkedHashMapA13.put("render_location", "bk_memu_likeness_settings");
                    bitSetA0y.set(2);
                    linkedHashMapA13.put("auto_save", boolValueOf);
                    bitSetA0y.set(0);
                    18l.A1R("show_as_bottom_sheet", linkedHashMapA13, false);
                    bitSetA0y.set(3);
                    linkedHashMapA13.put("navigation_type", 1L);
                    bitSetA0y.set(zA1Q ? 1 : 0);
                    linkedHashMapA13.put("should_use_on_privacy_update_native_integration", boolValueOf);
                    linkedHashMapA13.put("on_privacy_update_native_integration", new T06(new fRi(C6610NOh.A03(j3m, 152), 5)));
                    if (bitSetA0y.nextClearBit(0) < 4) {
                        throw 4HW.A0h();
                    }
                    LinkedHashMap linkedHashMapA14 = 18k.A13();
                    Iterator itA15 = 001.A15(linkedHashMapA13);
                    while (itA15.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA15);
                        4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, AbstractC5529MrM.A00);
                    }
                    V2k v2k = new V2k(boolValueOf, (Integer) null, "com.bloks.www.fb.genai.memu.likeness.privacy_selector", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, 0L, zA1Q);
                    csz.A0n(context2);
                    SsJ ssJA0c = AbstractC1603L6w.A0c(context2);
                    F3S f3s = new F3S();
                    f3s.A00 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    4HX.A12(context2, v2k, f3s, ssJA0c, zA1Q ? 1 : 0);
                }
                return Unit.INSTANCE;
            case 5:
                return Long.valueOf(((Fragment) this.A00).requireArguments().getLong("activity_id"));
            case 6:
                ((Fragment) this.A00).requireActivity().CSy().A01();
                return Unit.INSTANCE;
            case 7:
                LFJ lfj = (LFJ) this.A00;
                0V3 r1 = lfj.A05;
                5xj r0 = 5Mb.A01(Fv3.A0E(r1));
                if (r0 != null) {
                    FbUserSession fbUserSessionA0E = Fv3.A0E(r1);
                    Context contextRequireContext = lfj.requireContext();
                    csz.A0n(fbUserSessionA0E);
                    if (5xj.A01(r0).A0a(fbUserSessionA0E)) {
                        5xj.A06(contextRequireContext, (7HZ) null, true);
                    }
                }
                return Unit.INSTANCE;
            case 8:
                return 18m.A0E().A0K((Fragment) this.A00);
            case 9:
                return Long.valueOf(((Fragment) this.A00).requireArguments().getLong("thread_id"));
            case 10:
                return MSL.A00((InterfaceC6707NSb) this.A00).BS0();
            case 11:
                1ww r2 = (1ww) this.A00;
                if (r2 == null) {
                    return null;
                }
                r2.Fdh(7);
                return Unit.INSTANCE;
            case 12:
            case 32:
            case 164:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 13:
                return 18m.A0E().A0K((Fragment) this.A00);
            case 14:
                return MSL.A00((InterfaceC6707NSb) ((LFW) this.A00).A09.getValue());
            case 15:
                C5985Mym c5985Mym = (C5985Mym) this.A00;
                int i = C5985Mym.A0l;
                19I.A0F(c5985Mym.A0B);
                z = false;
                if (18k.A1Y(18l.A0N(c5985Mym.A06, 0), 36316856201915715L) || 18k.A1Y(1B2.A06(), 72340701106740051L)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                C5985Mym c5985Mym2 = (C5985Mym) this.A00;
                int i2 = C5985Mym.A0l;
                19I.A0F(c5985Mym2.A0B);
                return 18m.A0O(18k.A0Z(c5985Mym2.A06), 36321808278242630L);
            case 17:
                C5985Mym.A0C((C5985Mym) this.A00);
                return Unit.INSTANCE;
            case 18:
                C5985Mym c5985Mym3 = (C5985Mym) this.A00;
                int i3 = C5985Mym.A0l;
                return MSL.A00(c5985Mym3.A06).BS0();
            case 19:
                C5984Myl c5984Myl = (C5984Myl) this.A00;
                int i4 = C5984Myl.A0a;
                c5984Myl.A0H = 5M9.A05;
                c5984Myl.A0I.AmZ(new AiVoiceSessionStatusUpdateEvent(true, false));
                C5249Mkb.A01(c5984Myl, true);
                VoiceCardFragment voiceCardFragmentA01 = C5984Myl.A01(c5984Myl);
                if (voiceCardFragmentA01 != null) {
                    voiceCardFragmentA01.A0K();
                }
                return Unit.INSTANCE;
            case 20:
                C5984Myl c5984Myl2 = (C5984Myl) this.A00;
                int i5 = C5984Myl.A0a;
                C3895M3l c3895M3lA01 = C5300Mlu.A01(c5984Myl2.A04);
                c3895M3lA01.onStartFlow(null);
                C6610NOh c6610NOhA03 = C6610NOh.A03(c5984Myl2, 169);
                0YG r5 = c5984Myl2.A0K.EHM();
                if (r5 != null) {
                    ((MZ3) 190.A03(99809)).A00(c5984Myl2.A00, r5, C2491Lcz.A00(c5984Myl2.A0E), c5984Myl2.A04, c3895M3lA01, C6610NOh.A03(c6610NOhA03, 167), false);
                }
                return Unit.INSTANCE;
            case 21:
                Mm4 mm4 = (Mm4) this.A00;
                1cg r4 = Mm4.A0P;
                1y8 r6 = HqC.A0P(mm4.A07);
                FbUserSession fbUserSession = mm4.A06;
                ThreadKey threadKey = mm4.A0B;
                18n.A19(fbUserSession, threadKey);
                if (r6.A0s(fbUserSession, threadKey) && 18k.A1Y(1B2.A09(), 36316856186776831L)) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 22:
                1cg r7 = Mm4.A0P;
                return 18m.A0O(1B2.A09(), 36313866884029751L);
            case 23:
                return 18m.A0E().A0K((Fragment) this.A00);
            case 24:
                C3545Luo.A07.remove(((C3545Luo) this.A00).A05);
                return Unit.INSTANCE;
            case 25:
                ekA eka = ((C3394LsM) this.A00).A02.A02;
                if (eka != null) {
                    zAreAnimatorsEnabled = eka.A0F();
                    if (zAreAnimatorsEnabled) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 26:
                8C4 r8 = ((C3394LsM) this.A00).A02;
                ekA ekaA02 = r8.A02();
                int iA04 = ekaA02 != null ? ekaA02.A04() : 1;
                ekA ekaA03 = r8.A02();
                int iA05 = ekaA03 != null ? ekaA03.A05() : 0;
                if (iA04 != 0) {
                    fA01 = iA05 / iA04;
                } else {
                    fA01 = 0.0f;
                }
                return Float.valueOf(fA01);
            case 27:
                return C3394LsM.A03((C3394LsM) this.A00);
            case 28:
                ((LBS) this.A00).A00();
                return Unit.INSTANCE;
            case 29:
                return ((C3685Lx5) this.A00).A04;
            case 30:
                LBU.A00(this.A00);
                return Unit.INSTANCE;
            case 31:
                2np r9 = (2np) this.A00;
                5Jf r10 = (5Jf) Fv3.A0u(r9);
                if (r10 != null) {
                    r10.AUe((CancellationException) null);
                }
                r9.A03((Object) null);
                return Unit.INSTANCE;
            case 33:
                C2479Lcn c2479Lcn = (C2479Lcn) this.A00;
                if (c2479Lcn != null) {
                    MRJ.A00(c2479Lcn, "BAD_SUGGESTION", null);
                }
                return Unit.INSTANCE;
            case 34:
                function0 = ((C3271LqN) this.A00).A00;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 35:
                C2992Lls c2992Lls = (C2992Lls) this.A00;
                TcJ tcJ = c2992Lls.A00;
                if (tcJ instanceof TcJ) {
                    str = tcJ.A00;
                } else {
                    str = "❤";
                    if (!csz.areEqual(tcJ, V9J.A00)) {
                        if (tcJ != null) {
                            throw 18k.A1A();
                        }
                        if (c2992Lls.A05) {
                            str = "👍";
                        }
                    }
                }
                Function1 function2 = c2992Lls.A03;
                if (function2 != null) {
                    function2.invoke(str);
                }
                return Unit.INSTANCE;
            case 36:
                C2428Lbp c2428Lbp = ((C3325LrF) this.A00).A01;
                String str3 = c2428Lbp.A03;
                String str4 = c2428Lbp.A04;
                2Qp r11 = UUF.A00;
                Fqo fqoA03 = null;
                if (str3 == null || QJX.A19(str3)) {
                    fqoA04 = null;
                } else {
                    Uri uriA04 = null;
                    try {
                        uriA04 = 09E.A04(str3);
                        break;
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null) {
                        fqoA04 = 8f3.A03(uriA04, (java.util.Map) null);
                    } else {
                        fqoA04 = null;
                    }
                }
                if (str4 != null && !QJX.A19(str4)) {
                    Uri uriA05 = null;
                    try {
                        uriA05 = 09E.A04(str4);
                        break;
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    if (uriA05 != null) {
                        fqoA03 = 8f3.A03(uriA05, (java.util.Map) null);
                    }
                }
                if (fqoA04 == null) {
                    return fqoA03;
                }
                if (fqoA03 != null && !fqoA04.equals(fqoA03)) {
                    8f4 r12 = 8f3.A04;
                    return new 8sj(new Fqo[]{fqoA04, fqoA03});
                }
                return fqoA04;
            case 37:
                List listA1Q = QJb.A1Q((Iterable) this.A00);
                r3 = Dhg.A0m(Dhq.A0M(listA1Q));
                Iterator it = listA1Q.iterator();
                while (it.hasNext()) {
                    02y r13 = 18k.A1B(it);
                    r3.put(((Ulg) r13.first).A0B(), ((Ulg) r13.second).A0B());
                }
                return r3;
            case 38:
                2np r14 = (2np) this.A00;
                Dhj.A14(r14);
                r14.A00();
                return Unit.INSTANCE;
            case 39:
                return ((C2668Lge) this.A00).A01.A00.getValue();
            case 40:
                Number number = (Number) this.A00;
                if (number != null) {
                    iIntValue = number.intValue();
                } else {
                    iIntValue = 0;
                }
                return Integer.valueOf(iIntValue);
            case 41:
                return ((C3461LtR) this.A00).A02;
            case 42:
            case 68:
                return this.A00;
            case 43:
                int iA06 = Fv7.A04((2Vu) this.A00);
                C4282MJf c4282MJf = new C4282MJf();
                c4282MJf.A00 = Dhg.A11(Integer.valueOf(iA06));
                obj = c4282MJf;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                TjC tjC = (TjC) this.A00;
                function1 = tjC.A06;
                ulg = tjC.A00;
                function1.invoke(ulg);
                return Unit.INSTANCE;
            case 45:
                ((2np) this.A00).A01();
                return Unit.INSTANCE;
            case 46:
                7u1 r15 = ((C2753Li1) this.A00).A01;
                z = false;
                csz.A0q(r15, 0);
                if (!r15.A00() && (r15 == 7u1.A06 || r15 == 7u1.A07)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 47:
                C4681MZi c4681MZi = ((C3556Luz) this.A00).A03;
                if (c4681MZi != null) {
                    return new C5964MyP(c4681MZi);
                }
                return null;
            case 48:
            case 77:
                Dhj.A14((2np) this.A00);
                return Unit.INSTANCE;
            case 49:
                2np r16 = (2np) this.A00;
                VelocityTracker velocityTracker = (VelocityTracker) Fv3.A0u(r16);
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                r16.A00();
                return Unit.INSTANCE;
            case 50:
                0sS.A0E(Nc0.A00(5), "Dropping quicksnap reply: could not resolve recipient thread");
                function1 = (Function1) this.A00;
                ulg = V9A.A00;
                function1.invoke(ulg);
                return Unit.INSTANCE;
            case 51:
                CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation = (CloseFriendsFeedFragmentNavigation) this.A00;
                ((InterfaceC0780KpV) 19I.A0F(closeFriendsFeedFragmentNavigation.A0C)).E8J(closeFriendsFeedFragmentNavigation.A0O, null, 8eU.A09, MsgrNoteEntryPoint.A02, closeFriendsFeedFragmentNavigation.A01, null, L7B.A06(87), L7B.A06(88));
                return Unit.INSTANCE;
            case 52:
                MK5 mk5 = (MK5) Fv4.A0k(this.A00);
                if (mk5.A01) {
                    mk5.A01 = false;
                    18l.A1V(false, mk5.A00);
                }
                return Unit.INSTANCE;
            case 53:
                return A00(this.A00, 52);
            case 54:
                Function1 function3 = (Function1) this.A00;
                csz.A0n(function3);
                MK5 mk6 = new MK5();
                mk6.A00 = function3;
                obj = mk6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 55:
                CloseFriendsFeedCloseFriendsInfoBottomSheetFragment closeFriendsFeedCloseFriendsInfoBottomSheetFragment = (CloseFriendsFeedCloseFriendsInfoBottomSheetFragment) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                closeFriendsFeedCloseFriendsInfoBottomSheetFragment.A00 = 3;
                closeFriendsFeedCloseFriendsInfoBottomSheetFragment.A1O();
                return Unit.INSTANCE;
            case 56:
                ((C5306Mm3) this.A00).A03();
                return Unit.INSTANCE;
            case 57:
                return A00(this.A00, 56);
            case 58:
                C5306Mm3 c5306Mm3 = (C5306Mm3) this.A00;
                if (c5306Mm3 != null) {
                    c5306Mm3.A03();
                }
                return Unit.INSTANCE;
            case 59:
                return A00(this.A00, 58);
            case 60:
                2np r17 = (2np) this.A00;
                for (C5046Mfx c5046Mfx : (Iterable) Fv3.A0u(r17)) {
                    c5046Mfx.A0F = true;
                    ValueAnimator valueAnimator = c5046Mfx.A08;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                ((List) Fv3.A0u(r17)).clear();
                return Unit.INSTANCE;
            case 61:
                return A00(this.A00, 60);
            case 62:
                C2402LbP c2402LbP = ((C3230Lpi) this.A00).A01;
                if (c2402LbP != null) {
                    iIntValue = c2402LbP.A02;
                } else {
                    iIntValue = 0;
                }
                return Integer.valueOf(iIntValue);
            case 63:
                return Boolean.valueOf(7YC.A00(Fv3.A06(this.A00)));
            case 64:
                2np r18 = (2np) this.A00;
                Animator animatorA07 = AbstractC1601L6u.A07(r18);
                if (animatorA07 != null) {
                    animatorA07.removeAllListeners();
                }
                Dhj.A14(r18);
                r18.A00();
                return Unit.INSTANCE;
            case 65:
                MLN mln = (MLN) this.A00;
                if (!mln.A04) {
                    if (mln.A03) {
                        mln.A03 = false;
                        mln.A01.invoke();
                    }
                    mln.A04 = true;
                    function0 = mln.A00;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 66:
                return A00(this.A00, 65);
            case 67:
                ((2np) this.A00).A00();
                return Unit.INSTANCE;
            case 69:
                return Integer.valueOf(((C3191Lp5) this.A00).A03);
            case 70:
                return QJb.A1Z((Iterable) this.A00);
            case 71:
                function0 = (Function0) Fv4.A0k(this.A00);
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 72:
                List list2 = (List) this.A00;
                r3 = 39B.A02(list2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    r3.add(((Lc3) it2.next()).A04);
                }
                return r3;
            case 73:
                List list3 = ((C3191Lp5) this.A00).A0B.A06;
                r3 = 39B.A02(list3);
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    r3.add(((Lc5) it3.next()).A06);
                }
                return r3;
            case 74:
                18l.A1V(false, (Function1) this.A00);
                return Unit.INSTANCE;
            case 75:
                Animator animator = (Animator) Fv4.A0k(this.A00);
                if (animator != null) {
                    animator.removeAllListeners();
                    animator.cancel();
                }
                return Unit.INSTANCE;
            case 76:
                return A00(this.A00, 75);
            case 78:
                function0 = ((C3583LvQ) this.A00).A0J;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 79:
                return UserKey.A01(((C3583LvQ) this.A00).A0C.A02);
            case 80:
                return Fv3.A0t(((C3583LvQ) this.A00).A0c);
            case 81:
                return ((C3583LvQ) this.A00).A0C;
            case 82:
                C6608NOf.A02((2Vu) this.A00, 68);
                return Unit.INSTANCE;
            case 83:
                List list4 = ((C2439Lc0) this.A00).A06;
                r3 = 39B.A02(list4);
                Iterator it4 = list4.iterator();
                while (it4.hasNext()) {
                    r3.add(((Lc5) it4.next()).A06);
                }
                return r3;
            case 84:
                C4664MYm c4664MYm = (C4664MYm) this.A00;
                c4664MYm.A05 = false;
                C4664MYm.A00(c4664MYm);
                return Unit.INSTANCE;
            case 85:
                2np r19 = (2np) this.A00;
                Dhj.A14(r19);
                r19.A00();
                return Unit.INSTANCE;
            case 86:
                2np r20 = (2np) this.A00;
                Animator animatorA08 = AbstractC1601L6u.A07(r20);
                if (animatorA08 != null) {
                    animatorA08.removeAllListeners();
                }
                Dhj.A14(r20);
                r20.A00();
                return Unit.INSTANCE;
            case 87:
                return A00(this.A00, 86);
            case 88:
                return Fv6.A0H(((MLO) this.A00).A00);
            case 89:
                return Fv6.A0H(((MLO) this.A00).A01);
            case 90:
                if (7YC.A00(Fv3.A06(this.A00))) {
                    z = true;
                } else {
                    zAreAnimatorsEnabled = ValueAnimator.areAnimatorsEnabled();
                    if (zAreAnimatorsEnabled) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 91:
                C3538Luh c3538Luh = (C3538Luh) this.A00;
                Fuk fuk = C3538Luh.A07;
                return c3538Luh.A01.A03.invoke();
            case 92:
                C6608NOf.A02((2Vu) this.A00, 69);
                return Unit.INSTANCE;
            case 93:
                List list5 = ((C3074LnC) this.A00).A03;
                r3 = 39B.A02(list5);
                Iterator it5 = list5.iterator();
                while (it5.hasNext()) {
                    r3.add(((Lc3) it5.next()).A04);
                }
                return r3;
            case 94:
                return QJb.A1G((Iterable) this.A00);
            case 95:
                2np r21 = (2np) this.A00;
                Dhh.A1G(Fv3.A0u(r21));
                r21.A00();
                return Unit.INSTANCE;
            case 96:
                return A00(this.A00, 95);
            case 97:
                return new N8T((2Vu) this.A00);
            case 98:
                return ((C4806Mby) ANS.A0j(this.A00)).A00;
            case 99:
                return ((C4806Mby) ANS.A0j(this.A00)).A01;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                return Fv3.A0t(csz.areEqual(Fv3.A0w(this.A00), AvatarAudioMessagePose.A0D));
            case 101:
                return Integer.valueOf(((TgN) this.A00).A00);
            case 102:
            case 116:
                ((Handler) this.A00).removeCallbacksAndMessages(null);
                return Unit.INSTANCE;
            case 103:
                return A00(this.A00, 102);
            case 104:
                2lT r22 = (2lT) this.A00;
                context = r22.A00;
                if (1WZ.A00(context)) {
                    3lM.A00(context, (2lG) null, 8eU.A0G, MsgrNoteEntryPoint.A01);
                } else {
                    C5842MwQ.A00(r22);
                }
                return Unit.INSTANCE;
            case 105:
                2lT r23 = (2lT) this.A00;
                context = r23.A00;
                if (1WZ.A00(context)) {
                    3lM.A00(context, (2lG) null, 8eU.A0G, MsgrNoteEntryPoint.A01);
                } else {
                    C5842MwQ.A00(r23);
                }
                return Unit.INSTANCE;
            case 106:
                A05((2lT) this.A00);
                return Unit.INSTANCE;
            case 107:
                A05((2lT) this.A00);
                return Unit.INSTANCE;
            case 108:
                2lT r24 = (2lT) this.A00;
                context = r24.A00;
                if (1WZ.A00(context)) {
                    3lM.A00(context, (2lG) null, 8eU.A0G, MsgrNoteEntryPoint.A01);
                } else {
                    A05(r24);
                }
                return Unit.INSTANCE;
            case 109:
                A05((2lT) this.A00);
                return Unit.INSTANCE;
            case 110:
                C3272LqO c3272LqO = (C3272LqO) this.A00;
                Function1 function4 = c3272LqO.A02;
                PetAction petAction = c3272LqO.A00.A00;
                csz.A0n(petAction);
                C2536LeK c2536LeK = new C2536LeK();
                c2536LeK.A00 = petAction;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function4.invoke(c2536LeK);
                return Unit.INSTANCE;
            case 111:
                function1 = ((C3272LqO) this.A00).A02;
                ulg = C5763Mv9.A00;
                function1.invoke(ulg);
                return Unit.INSTANCE;
            case 112:
                ((LC0) this.A00).A05.setText((CharSequence) null);
                return Unit.INSTANCE;
            case 113:
                C6608NOf.A02((2Vu) this.A00, 88);
                return Unit.INSTANCE;
            case 114:
                Object obj2 = this.A00;
                Ur5 ur5 = new Ur5();
                ur5.A02(new FfY(obj2, 95), 18k.A1D(DmB.class));
                return ur5.A01();
            case 115:
                Function1 function5 = ((C3439Lt5) this.A00).A07;
                csz.A0n(function5);
                LIA lia = new LIA();
                lia.A00 = function5;
                obj = lia;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 117:
                return A00(this.A00, 116);
            case 118:
                C1788LFf c1788LFf = (C1788LFf) this.A00;
                c1788LFf.A0B = false;
                c1788LFf.A0C = false;
                C1788LFf.A01(c1788LFf);
                return Unit.INSTANCE;
            case 119:
                C3481Ltl c3481Ltl = (C3481Ltl) this.A00;
                List list6 = C3481Ltl.A0H;
                return c3481Ltl.A02;
            case 120:
                C3481Ltl c3481Ltl2 = (C3481Ltl) this.A00;
                List list7 = C3481Ltl.A0H;
                return c3481Ltl2.A06;
            case 121:
                return new LEK(this.A00, 1);
            case 122:
                List list8 = ((OMJ) this.A00).A06;
                r3 = 001.A13();
                Iterator it6 = list8.iterator();
                while (it6.hasNext()) {
                    r3.add(((GCq) it6.next()).A01);
                }
                return r3;
            case 123:
                return 3Bc.A0E(((OMJ) this.A00).A01);
            case 124:
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
                List list9 = ((C3452LtI) this.A00).A02.A02;
                ArrayList arrayListA02 = 39B.A02(list9);
                Iterator it7 = list9.iterator();
                while (it7.hasNext()) {
                    001.A1M(arrayListA02, MaterialYouTheme.parseColor(0SF.A0b("#", 001.A0n(it7))));
                }
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, QJb.A1i(arrayListA02));
                gradientDrawable.setShape(1);
                return gradientDrawable;
            case 125:
                ((2np) this.A00).A02();
                return Unit.INSTANCE;
            case 126:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 127:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
            case 128:
                return 001.A0V();
            case 129:
                Fvb fvb = new Fvb(9O3.A00, 34);
                ActiveNowUpsellInboxTrayImplementation activeNowUpsellInboxTrayImplementation = (ActiveNowUpsellInboxTrayImplementation) this.A00;
                NIY niyA13 = AbstractC1600L6t.A13(19I.A0F(activeNowUpsellInboxTrayImplementation.A05), 4);
                YsZ ysZ = new YsZ(19I.A0F(activeNowUpsellInboxTrayImplementation.A04), 4);
                C4311MKi c4311MKi = new C4311MKi();
                c4311MKi.A01 = fvb;
                c4311MKi.A02 = niyA13;
                c4311MKi.A00 = ysZ;
                obj = c4311MKi;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 130:
                View view = (View) this.A00;
                view.setOnClickListener(null);
                view.setOnKeyListener(null);
                return Unit.INSTANCE;
            case 131:
                function0 = ((M7F) this.A00).A04;
                function0.invoke();
                return Unit.INSTANCE;
            case 132:
            case 133:
                C5328MmY c5328MmY = (C5328MmY) this.A00;
                AoM aoMA0u = AbstractC1601L6u.A0u(c5328MmY.A02);
                aoMA0u.A07("8");
                C5328MmY.A05(c5328MmY, aoMA0u, "deterministic_entrypoint");
                return Unit.INSTANCE;
            case 134:
                r3 = ((C4605MWe) this.A00).A00;
                if (r3 == null) {
                    csz.A0x("markAsPaidAction");
                    throw 0S4.createAndThrow();
                }
                return r3;
            case 135:
            case 136:
                return 001.A0L();
            case 137:
            case 138:
                return null;
            case 139:
                Object obj3 = ((AtomicReference) this.A00).get();
                csz.A0a(obj3);
                return obj3;
            case 140:
                return Boolean.valueOf(((C2927Lkp) this.A00).A03);
            case 141:
                if (((C3357Lrl) this.A00).A02.A01 != aYc.A02) {
                    fA01 = ANR.A01(2QH.A05);
                } else {
                    fA01 = 0.0f;
                }
                return Float.valueOf(fA01);
            case 142:
                return 18l.A0X();
            case 143:
                RecyclerView recyclerViewA00 = ((62i) this.A00).A00();
                if (recyclerViewA00 != null && (list = recyclerViewA00.A0R) != null) {
                    list.clear();
                }
                return Unit.INSTANCE;
            case 144:
                ((2Vu) this.A00).A05(C6608NOf.A01(114));
                return Unit.INSTANCE;
            case 145:
                ((Hnn) this.A00).cancel();
                return Unit.INSTANCE;
            case 146:
                ((Timer) Fv4.A0k(this.A00)).cancel();
                return Unit.INSTANCE;
            case 147:
                MigColorScheme migColorScheme = ((C3152LoS) this.A00).A03;
                csz.A0n(migColorScheme);
                return new ActiveNowFooterColorScheme(migColorScheme);
            case 148:
                return Fv5.A17(((C5083Mgh) this.A00).A05);
            case 149:
                C3178Los c3178Los = (C3178Los) this.A00;
                function1 = c3178Los.A0C;
                ulg = c3178Los.A05;
                function1.invoke(ulg);
                return Unit.INSTANCE;
            case 150:
                LCZ lcz = (LCZ) this.A00;
                float f = NestedScrollView.A0T;
                lcz.A0F = true;
                return Unit.INSTANCE;
            case 151:
                ?? r25 = (C1731LCa) this.A00;
                float f2 = NestedScrollView.A0T;
                Context context3 = r25.getContext();
                int dimensionPixelSize = context3.getResources().getDimensionPixelSize(2132410382);
                int dimensionPixelSize2 = context3.getResources().getDimensionPixelSize(2132410389);
                ArrayList arrayListA0z = 001.A0z();
                1LE r26 = new 1LE(0, 1LD.A00(0, r25.A01, 1), 1);
                while (r26.hasNext()) {
                    int i6 = 0;
                    if (r26.A00() % 2 == 0) {
                        i6 = dimensionPixelSize2;
                    }
                    001.A1M(arrayListA0z, i6);
                }
                HorizontalStaggeredLayoutManager horizontalStaggeredLayoutManager = new HorizontalStaggeredLayoutManager(context3, new C2462LcW(arrayListA0z, dimensionPixelSize, dimensionPixelSize), r25.A01, true, false);
                horizontalStaggeredLayoutManager.A09 = new C4609MWi(r25);
                return horizontalStaggeredLayoutManager;
            case 152:
                LBR lbr = (LBR) this.A00;
                lbr.A01 = 0.0f;
                lbr.A04 = new int[0];
                return Unit.INSTANCE;
            case 153:
                C3153LoT c3153LoT = (C3153LoT) this.A00;
                FbUserSession fbUserSession2 = c3153LoT.A00;
                MigColorScheme migColorScheme2 = c3153LoT.A01;
                csz.A0n(fbUserSession2);
                csz.A0o(migColorScheme2);
                ML8 ml8 = new ML8();
                ml8.A02 = fbUserSession2;
                ml8.A03 = migColorScheme2;
                ml8.A00 = migColorScheme2.FZ9(2QF.A04);
                ml8.A01 = migColorScheme2.FZ9(1gz.A0F);
                obj = ml8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 154:
                String str5 = ((C2852Ljc) this.A00).A03.A0P;
                r3 = null;
                if (str5 != null && !QJX.A19(str5)) {
                    return new PicSquare(new PicSquareUrlWithSize(180, str5), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null);
                }
                return r3;
            case 155:
                AU4 au4 = AU3.A00;
                long j = ((C3274LqQ) this.A00).A00.A00;
                AU3 au3 = AU4.A00;
                return new AU6(j);
            case 156:
                return Collections.singletonList(new InputFilter.LengthFilter(((C3234Lpm) this.A00).A00.A00));
            case 157:
                C2764LiC c2764LiC = (C2764LiC) this.A00;
                FbUserSession fbUserSession3 = c2764LiC.A00;
                MigColorScheme migColorScheme3 = c2764LiC.A02;
                csz.A0n(fbUserSession3);
                csz.A0o(migColorScheme3);
                C6002MzC c6002MzC = new C6002MzC();
                c6002MzC.A00 = fbUserSession3;
                c6002MzC.A01 = migColorScheme3;
                obj = c6002MzC;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 158:
                2Jt.A05((View) ((Reference) this.A00).get(), 500L);
                return Unit.INSTANCE;
            case 159:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle != null) {
                    return 081.A01(bundle, ThreadKey.class, "thread_key");
                }
                return null;
            case 160:
                return Boolean.valueOf(((C3077LnF) this.A00).A01.getCurrentState().isAtLeast(Lifecycle.State.STARTED));
            case 161:
                String str6 = ((C3077LnF) this.A00).A07;
                Uri uri = AbstractC5009MfI.A00;
                if (str6 == null || str6.length() > 4096) {
                    return null;
                }
                fqoA04 = null;
                if (!QJX.A19(str6)) {
                    try {
                        fqoA04 = 09E.A04(str6);
                        break;
                    } catch (SecurityException | UnsupportedOperationException unused3) {
                    }
                }
                if (fqoA04 == null || !"https".equalsIgnoreCase(fqoA04.getScheme())) {
                    return null;
                }
                return fqoA04;
            case 162:
                c4631MXf = ((C2996Llw) this.A00).A01;
                function1 = c4631MXf.A01.A0F;
                ulg = c4631MXf.A00;
                function1.invoke(ulg);
                return Unit.INSTANCE;
            case 163:
                c4631MXf = ((C3078LnG) this.A00).A01;
                function1 = c4631MXf.A01.A0F;
                ulg = c4631MXf.A00;
                function1.invoke(ulg);
                return Unit.INSTANCE;
            case 165:
                Object obj4 = ((1G5) this.A00).element;
                if (obj4 != null) {
                    return Boolean.valueOf(((ViewTreeObserverOnGlobalLayoutListenerC5463MqI) obj4).A02());
                }
                csz.A0x("tracker");
                throw 0S4.createAndThrow();
            case 166:
                C6608NOf.A02((2Vu) this.A00, 117);
                return Unit.INSTANCE;
            case 167:
                C5037Mfo c5037Mfo = (C5037Mfo) this.A00;
                c5037Mfo.A01.removeCallbacks(c5037Mfo.A02);
                return Unit.INSTANCE;
            case 168:
                TextView textView = (TextView) this.A00;
                textView.setBackground(null);
                textView.setTextColor(0);
                textView.setHintTextColor(0);
                textView.setTextSize(1, 14.0f);
                textView.setHint((CharSequence) null);
                textView.setSingleLine(false);
                textView.setImeOptions(0);
                return Unit.INSTANCE;
            case 169:
                ((TextView) this.A00).setOnEditorActionListener(null);
                return Unit.INSTANCE;
        }
    }
}
