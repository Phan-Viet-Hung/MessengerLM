package X;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerNotableEventsProvider;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6563NMl extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6563NMl(int i) {
        super(0);
        this.$t = i;
        this.A00 = null;
    }

    public static Object A00(2Gk r1, Object obj, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C6563NMl(obj, i), objArr);
    }

    public static 0V3 A01(Integer num, Object obj, int i) {
        return 0Uz.A00(num, new C6563NMl(obj, i));
    }

    public static 0V3 A02(Object obj, int i) {
        return MU0.A00(new C6563NMl(obj, i));
    }

    public static C6563NMl A03(Object obj, int i) {
        return new C6563NMl(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00ab  */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        FragmentActivity fragmentActivity;
        Dialog dialogA1B;
        ViewGroup viewGroup;
        View viewA01;
        Window window;
        Function0 function0;
        LDQ ldqA0Q;
        C4015M8m c4015M8m;
        DeterministicThreadAIViewModel deterministicThreadAIViewModelA0t;
        C4015M8m c4015M8m2;
        C5341Mml c5341MmlA03;
        Object obj;
        M8T m8t;
        LDH ldh;
        Window window2;
        View decorView;
        0OP r0;
        Object objInvoke;
        boolean z;
        boolean z2;
        switch (this.$t) {
            case 0:
                C5239MkK c5239MkK = InterfaceC6747NTq.A00;
                C3965M6j c3965M6j = (C3965M6j) this.A00;
                return c5239MkK.A02(c3965M6j.requireContext(), AbstractC1600L6t.A0L(c3965M6j), AbstractC1601L6u.A0n(c3965M6j), ((ImagineVideoParams) c3965M6j.A02.getValue()).A02.name(), C6558NMg.A02(c3965M6j, 169), null, LifecycleOwnerKt.getLifecycleScope(c3965M6j), false);
            case TonePalette.NEUTRAL /* 1 */:
                2Gk r2 = (2Gk) this.A00;
                return Integer.valueOf(AbstractC1603L6w.A04(r2) - Fv4.A01(r2, 62));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2Gk r1 = (2Gk) this.A00;
                csz.A0n(r1);
                Object objA0L = r1.A0D.A0L(7HR.class);
                if (objA0L != null) {
                    return Integer.valueOf(((7HR) objA0L).A01.CoP());
                }
                throw 001.A0P();
            case 3:
                return Long.valueOf(18n.A05(((C2889LkD) this.A00).A01));
            case 4:
                return AbstractC1602L6v.A0w((2Gk) this.A00, 2J6.A0H());
            case 5:
                return new PorterDuffColorFilter(AbstractC5346Mmq.A05((2Gk) this.A00, MGY.A3i), PorterDuff.Mode.DST_ATOP);
            case 6:
                return Integer.valueOf(Fv5.A0A(((2Gk) this.A00).A0D).widthPixels);
            case 7:
                return new C5740Mum((2Vu) this.A00);
            case 8:
            case 23:
                ((L9P) this.A00).A06();
                return Unit.INSTANCE;
            case 9:
                return Fv3.A0K(A03(this.A00, 8));
            case 10:
                M6w m6w = (M6w) this.A00;
                ((ImagineVideoViewModel) m6w).A03 = 1G9.A04(1GE.A00, new NHr(m6w.A00, m6w, null, 1), ViewModelKt.getViewModelScope(m6w));
                return Unit.INSTANCE;
            case 11:
                ImagineVideoViewModel.A0A((ImagineVideoViewModel) this.A00);
                return Unit.INSTANCE;
            case 12:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A00;
                Application application = imagineVideoViewModel.A0B;
                5zU viewModelScope = ViewModelKt.getViewModelScope(imagineVideoViewModel);
                long jA0A = 18m.A0A(imagineVideoViewModel.A0J);
                LCn lCn = new LCn(application);
                lCn.A06 = viewModelScope;
                lCn.A03 = jA0A;
                int iA00 = (int) AbstractC1602L6v.A00(jA0A);
                huj hujVar = huj.A01;
                C4810Mc2 c4810Mc2 = new C4810Mc2();
                c4810Mc2.A01 = 0.0f;
                c4810Mc2.A00 = 0.0f;
                c4810Mc2.A04 = hujVar;
                c4810Mc2.A02 = iA00;
                c4810Mc2.A03 = 0L;
                c4810Mc2.A05 = false;
                3Bf r3 = Dhh.A0y(c4810Mc2);
                lCn.A09 = r3;
                lCn.A0A = Dhg.A10((5Jf) null, r3);
                1tR r4 = 1wP.A00(1);
                lCn.A08 = r4;
                1wa.A03(viewModelScope, AbstractC1601L6u.A0g(new NHU(lCn, null), 9IY.A01(r4, 100L)));
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return lCn;
            case 13:
                ((AbstractC1735LCe) this.A00).A0D();
                throw 001.A0U("getParams");
            case 14:
            case 17:
            case 40:
            case 56:
            case 61:
            case 73:
            case 81:
            case 87:
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                return this.A00;
            case 15:
            case 18:
            case 41:
            case 57:
            case 62:
            case 74:
            case 82:
            case 88:
            case 101:
                return ((Function0) this.A00).invoke();
            case 16:
            case 19:
            case 42:
            case 58:
            case 63:
            case 75:
            case 83:
            case 89:
            case 102:
            default:
                return Fv8.A0C(this.A00);
            case 20:
                AbstractC1735LCe abstractC1735LCe = (AbstractC1735LCe) this.A00;
                ContextualTaskParams contextualTaskParams = abstractC1735LCe.A0D().A00.A01;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC1735LCe);
                Context contextA08 = Dhg.A08(abstractC1735LCe.requireContext());
                InterfaceC6707NSb interfaceC6707NSb = abstractC1735LCe.A0D().A00.A00;
                csz.A0n(contextualTaskParams);
                csz.A0g(interfaceC6707NSb);
                C5504Mqx c5504Mqx = new C5504Mqx();
                c5504Mqx.A03 = contextualTaskParams;
                c5504Mqx.A01 = lifecycleScope;
                c5504Mqx.A00 = contextA08;
                c5504Mqx.A02 = interfaceC6707NSb;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5504Mqx;
            case 21:
                AbstractC4010M8h abstractC4010M8h = (AbstractC4010M8h) this.A00;
                return AbstractC4957MeR.A00(abstractC4010M8h, abstractC4010M8h);
            case 22:
                AbstractC1735LCe abstractC1735LCe2 = (AbstractC1735LCe) this.A00;
                return new C5088Mgn(AbstractC1603L6w.A0A(abstractC1735LCe2), abstractC1735LCe2.requireContext(), abstractC1735LCe2.A0F());
            case 24:
                C2969LlV c2969LlV = (C2969LlV) this.A00;
                if (c2969LlV.A04 == null) {
                    return null;
                }
                c2969LlV.A02.invoke();
                return null;
            case 25:
            case 67:
                return L9P.A01(this.A00);
            case 26:
                return AbstractC5346Mmq.A0D((2Gk) this.A00, 7HS.A1h, MGY.A2n);
            case 27:
                FragmentActivity fragmentActivity2 = (Activity) this.A00;
                if (!(fragmentActivity2 instanceof FragmentActivity) || (fragmentActivity = fragmentActivity2) == null) {
                    return null;
                }
                C3916M4g c3916M4g = C3916M4g.A00;
                for (09m r5 : new SRY(HqC.A1B(fragmentActivity.DCY()))) {
                    if (r5 instanceof 09m) {
                        09m r6 = r5;
                        if (r6.isVisible() && (dialogA1B = r6.A1B()) != null && dialogA1B.isShowing()) {
                            Dialog dialogA1B2 = r6.A1B();
                            View decorView2 = null;
                            if (dialogA1B2 != null && (window = dialogA1B2.getWindow()) != null) {
                                decorView2 = window.getDecorView();
                            }
                            if ((decorView2 instanceof ViewGroup) && (viewGroup = (ViewGroup) decorView2) != null && (viewA01 = C3916M4g.A01(viewGroup)) != null) {
                                return viewA01;
                            }
                        }
                    }
                }
                ViewGroup viewGroup2 = (ViewGroup) HqA.A04(fragmentActivity);
                csz.A0p(viewGroup2);
                return C3916M4g.A01(viewGroup2);
            case 28:
                Activity activity = (Activity) this.A00;
                if (activity != null) {
                    return C3916M4g.A00(activity, 2131430542);
                }
                return null;
            case 29:
                function0 = ((M97) AbstractC1600L6t.A0d(((AbstractC1734LCd) this.A00).A02.getValue())).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 30:
                Fragment fragment = ((Fragment) this.A00).mParentFragment;
                csz.A0t(fragment, "null cannot be cast to non-null type com.meta.metaai.p13ntransparency.core.impl.fragment.PersonalizationTransparencyFragment");
                ldqA0Q = ((C4013M8k) fragment).A0Q();
                ldqA0Q.A04();
                return Unit.INSTANCE;
            case 31:
                return new C4667MYp(null, C3991M7o.A00, new MetaAILoggingParams(EnumC4229MHe.MISC, null, null, 18l.A0f(), null, null, null, null, null, null, null, null, null, null), null, 0Rv.A0j, "", ((M97) AbstractC1600L6t.A0d(this.A00)).A02, null);
            case 32:
                AbstractC1735LCe abstractC1735LCe3 = (AbstractC1735LCe) this.A00;
                return new C5088Mgn(AbstractC1602L6v.A0K(abstractC1735LCe3), abstractC1735LCe3.requireContext(), ((M97) abstractC1735LCe3.A0D()).A00);
            case 33:
                return new C5341Mml(null, null, null, null, MEJ.Default, null, null, M9I.A00, null, MGY.A2d, null, MGV.A0E, ((Fragment) this.A00).requireContext().getString(2132029687), null, null, QJa.A00, null, null, null, 2J6.A06(), false, false, false, true, true, false, false, false, true, false);
            case 34:
                C4013M8k c4013M8k = (C4013M8k) this.A00;
                FeedbackFragmentArgs feedbackFragmentArgs = new FeedbackFragmentArgs(((M97) c4013M8k.A0D()).A00, null, 0Rv.A00, 2132034510, new N6Z().BjV());
                c4013M8k.A0N(C5341Mml.A00(null, null, c4013M8k.A0K(), null, c4013M8k.A0Q().A03(), null, null, null, null, null, null, null, 1073733631, 0L, false, false, false, false, false, false, false));
                NR8 nr8A0E = c4013M8k.A0E();
                if (nr8A0E != null) {
                    AbstractC5296Mlq.A01(AbstractC1735LCe.A0A(feedbackFragmentArgs, nr8A0E, ((M97) c4013M8k.A0D()).A00), c4013M8k);
                }
                return Unit.INSTANCE;
            case 35:
                C4013M8k c4013M8k2 = (C4013M8k) this.A00;
                AbstractC5296Mlq.A03(c4013M8k2, C3902M3s.class);
                c4013M8k2.A0N(AbstractC1600L6t.A0p(c4013M8k2.A04));
                return Unit.INSTANCE;
            case 36:
            case 53:
                obj = this.A00;
                ((AbstractC3907M3x) obj).A0P(null);
                return Unit.INSTANCE;
            case 37:
                2Gk r7 = (2Gk) this.A00;
                return AbstractC1600L6t.A11(2ZT.A0I(r7, 2132034509), 2ZT.A0I(r7, 2132034511));
            case 38:
                C3260LqC c3260LqC = (C3260LqC) this.A00;
                long j = C3260LqC.A02;
                return C5110MhA.A00(0SF.A0b("personalization_transparency_signal_", c3260LqC.A00.A01));
            case 39:
                C5328MmY c5328MmY = ((DeterministicThreadAIAskMetaAiViewModel) M8Y.A01((Fragment) this.A00).A00.getValue()).A03;
                AoM aoMA05 = AoL.A05(c5328MmY.A01, true);
                aoMA05.A07("104");
                C5328MmY.A05(c5328MmY, aoMA05, "prompt_sheet");
                return Unit.INSTANCE;
            case 43:
                AbstractC1735LCe abstractC1735LCe4 = (AbstractC1735LCe) this.A00;
                Context contextA09 = Dhg.A08(abstractC1735LCe4.requireContext());
                InterfaceC6707NSb interfaceC6707NSbA0F = abstractC1735LCe4.A0F();
                M9D m9d = ((N0I) abstractC1735LCe4.A0D()).A00;
                csz.A0f(m9d);
                C5497Mqq c5497Mqq = new C5497Mqq();
                c5497Mqq.A00 = contextA09;
                c5497Mqq.A01 = interfaceC6707NSbA0F;
                c5497Mqq.A02 = m9d;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5497Mqq;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                Fragment fragment2 = ((Fragment) this.A00).mParentFragment;
                if ((fragment2 instanceof C4015M8m) && (c4015M8m = (C4015M8m) fragment2) != null && (deterministicThreadAIViewModelA0t = AbstractC1601L6u.A0t(c4015M8m)) != null) {
                    C5328MmY c5328MmY2 = deterministicThreadAIViewModelA0t.A03;
                    C5328MmY.A05(c5328MmY2, C5328MmY.A00(c5328MmY2), "bottom_sheet_opened");
                }
                return Unit.INSTANCE;
            case 45:
                AbstractC1735LCe abstractC1735LCe5 = (AbstractC1735LCe) this.A00;
                return new C5088Mgn(AbstractC1602L6v.A0K(abstractC1735LCe5), abstractC1735LCe5.requireContext(), AbstractC6053N0b.A00(abstractC1735LCe5));
            case 46:
                C4015M8m c4015M8m3 = (C4015M8m) this.A00;
                C5328MmY c5328MmY3 = AbstractC1601L6u.A0t(c4015M8m3).A03;
                C5328MmY.A05(c5328MmY3, C5328MmY.A01(c5328MmY3), "dep_nav_sidechat_icon");
                C4015M8m.A05(c4015M8m3, null, false);
                return Unit.INSTANCE;
            case 47:
                C4015M8m c4015M8m4 = (C4015M8m) this.A00;
                C5328MmY c5328MmY4 = AbstractC1601L6u.A0t(c4015M8m4).A03;
                C5328MmY.A05(c5328MmY4, C5328MmY.A01(c5328MmY4), "sidechat_nav_dep_grid_icon");
                C4015M8m.A04(c4015M8m4);
                return Unit.INSTANCE;
            case 48:
                C4015M8m c4015M8m5 = (C4015M8m) this.A00;
                LDQ ldq = c4015M8m5.A01;
                if (ldq == null) {
                    csz.A0x("feedbackViewModel");
                    throw 0S4.createAndThrow();
                }
                0V3 r8 = c4015M8m5.A05;
                String str = DeterministicThreadAIViewModel.A01(r8).A02;
                if (str == null) {
                    str = "";
                }
                String str2 = DeterministicThreadAIViewModel.A01(r8).A01;
                LDQ.A01(ldq, str2 != null ? str2 : "", str, null);
                return Unit.INSTANCE;
            case 49:
                ldqA0Q = ((C4015M8m) this.A00).A01;
                if (ldqA0Q == null) {
                    csz.A0x("feedbackViewModel");
                    throw 0S4.createAndThrow();
                }
                ldqA0Q.A04();
                return Unit.INSTANCE;
            case 50:
                C4015M8m c4015M8m6 = (C4015M8m) this.A00;
                C5279Ml6.A02(AbstractC1601L6u.A0t(c4015M8m6).A04, (short) 2);
                c4015M8m6.A0O(null);
                return Unit.INSTANCE;
            case 51:
                c4015M8m2 = (C4015M8m) this.A00;
                InterfaceC6707NSb interfaceC6707NSbA00 = AbstractC6053N0b.A00(c4015M8m2);
                Integer num = 0Rv.A00;
                LDQ ldq2 = c4015M8m2.A01;
                if (ldq2 == null) {
                    csz.A0x("feedbackViewModel");
                    throw 0S4.createAndThrow();
                }
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = ((C4761MbD) ldq2.A07.getValue()).A00;
                new N6W();
                FeedbackFragmentArgs feedbackFragmentArgs2 = new FeedbackFragmentArgs(interfaceC6707NSbA00, feedbackSuggestionPreviewState, num, null, AbstractC1605L6y.A06());
                NR8 nr8A0E2 = c4015M8m2.A0E();
                if (nr8A0E2 != null) {
                    AbstractC5296Mlq.A01(AbstractC1735LCe.A0A(feedbackFragmentArgs2, nr8A0E2, AbstractC6053N0b.A00(c4015M8m2)), c4015M8m2);
                }
                LDQ ldq3 = c4015M8m2.A01;
                if (ldq3 == null) {
                    csz.A0x("feedbackViewModel");
                    throw 0S4.createAndThrow();
                }
                c5341MmlA03 = ldq3.A03();
                c4015M8m2.A0N(c5341MmlA03);
                return Unit.INSTANCE;
            case 52:
                c4015M8m2 = (C4015M8m) this.A00;
                AbstractC5296Mlq.A03(c4015M8m2, C3902M3s.class);
                c5341MmlA03 = c4015M8m2.A0Q();
                c4015M8m2.A0N(c5341MmlA03);
                return Unit.INSTANCE;
            case 54:
                C4015M8m c4015M8m7 = (C4015M8m) this.A00;
                0V3 r9 = c4015M8m7.A05;
                String str3 = DeterministicThreadAIViewModel.A01(r9).A02;
                String str4 = DeterministicThreadAIViewModel.A01(r9).A01;
                if (str3 != null && str4 != null) {
                    LDQ ldq4 = c4015M8m7.A01;
                    if (ldq4 == null) {
                        csz.A0x("feedbackViewModel");
                        throw 0S4.createAndThrow();
                    }
                    LDQ.A01(ldq4, str4, str3, null);
                }
                return Unit.INSTANCE;
            case 55:
                ldqA0Q = ((C4015M8m) this.A00).A01;
                if (ldqA0Q == null) {
                    csz.A0x("feedbackViewModel");
                    throw 0S4.createAndThrow();
                }
                ldqA0Q.A04();
                return Unit.INSTANCE;
            case 59:
                C4015M8m c4015M8m8 = (C4015M8m) this.A00;
                c4015M8m8.A02 = true;
                Context contextA010 = Dhg.A08(c4015M8m8.requireContext());
                InterfaceC6707NSb interfaceC6707NSbA01 = AbstractC6053N0b.A00(c4015M8m8);
                M9B m9b = ((N0N) c4015M8m8.A0D()).A00;
                csz.A0q(interfaceC6707NSbA01, 1);
                csz.A0f(m9b);
                C5498Mqr c5498Mqr = new C5498Mqr();
                c5498Mqr.A00 = contextA010;
                c5498Mqr.A01 = interfaceC6707NSbA01;
                c5498Mqr.A02 = m9b;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5498Mqr;
            case 60:
                Fragment fragment3 = (Fragment) this.A00;
                csz.A0n(fragment3);
                Fragment fragment4 = fragment3.mParentFragment;
                if (!(fragment4 instanceof M8T) || (m8t = (M8T) fragment4) == null) {
                    throw 001.A0Q("Parent fragment must be ThreadPromptSheetFragment");
                }
                m8t.A00.getValue();
                throw 001.A0U("retryFetchPrompts");
            case 64:
                AbstractC1735LCe abstractC1735LCe6 = (AbstractC1735LCe) this.A00;
                Fv3.A1D(abstractC1735LCe6.requireContext());
                abstractC1735LCe6.A0D();
                abstractC1735LCe6.A0D();
                csz.A0x("promptSheetLogger");
                throw 0S4.createAndThrow();
            case 65:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                2Gk r10 = (2Gk) this.A00;
                gradientDrawableA09.setShape(0);
                AbstractC5346Mmq.A0O(gradientDrawableA09, r10, MGY.A3N);
                Fv4.A0w(gradientDrawableA09, r10, AbstractC4598MVx.A00);
                return gradientDrawableA09;
            case 66:
                DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = ((C2808Liu) this.A00).A00;
                if (!deterministicThreadAIAskMetaAiViewModel.A0A) {
                    C5278Ml5 c5278Ml5 = deterministicThreadAIAskMetaAiViewModel.A02;
                    C5278Ml5.A00(c5278Ml5, "last_token_rendered");
                    C5278Ml5.A02(c5278Ml5, (short) 2);
                    deterministicThreadAIAskMetaAiViewModel.A0A = true;
                }
                return Unit.INSTANCE;
            case 68:
                C3523LuS c3523LuS = (C3523LuS) this.A00;
                long j2 = C3523LuS.A05;
                DeterministicThreadAIViewModel deterministicThreadAIViewModel = c3523LuS.A01;
                if (!deterministicThreadAIViewModel.A0N) {
                    C5279Ml6.A00(deterministicThreadAIViewModel.A04, "suggested_actions_rendered");
                    deterministicThreadAIViewModel.A0N = true;
                }
                return Unit.INSTANCE;
            case 69:
                return A03(this.A00, 68);
            case 70:
                C3523LuS c3523LuS2 = (C3523LuS) this.A00;
                long j3 = C3523LuS.A05;
                DeterministicThreadAIViewModel deterministicThreadAIViewModel2 = c3523LuS2.A01;
                if (!deterministicThreadAIViewModel2.A0P) {
                    C5279Ml6.A00(deterministicThreadAIViewModel2.A04, "suggested_prompts_rendered");
                    deterministicThreadAIViewModel2.A0P = true;
                }
                return Unit.INSTANCE;
            case 71:
                return A03(this.A00, 70);
            case 72:
                DeterministicThreadAIViewModel deterministicThreadAIViewModel3 = ((C2970LlW) this.A00).A00;
                NIF.A07(deterministicThreadAIViewModel3, ViewModelKt.getViewModelScope(deterministicThreadAIViewModel3), 45);
                return Unit.INSTANCE;
            case 76:
                AbstractC1735LCe abstractC1735LCe7 = (AbstractC1735LCe) this.A00;
                boolean z3 = ((N0J) abstractC1735LCe7.A0D()).A00.A04;
                MetaAIPsiQueryModel metaAIPsiQueryModel = ((N0J) abstractC1735LCe7.A0D()).A00.A02;
                boolean z4 = ((N0J) abstractC1735LCe7.A0D()).A00.A05;
                C5499Mqs c5499Mqs = new C5499Mqs();
                c5499Mqs.A01 = z3;
                c5499Mqs.A00 = metaAIPsiQueryModel;
                c5499Mqs.A02 = z4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5499Mqs;
            case 77:
                ldh = ((C2892LkG) this.A00).A01;
                LDH.A00(M7L.A00, ldh);
                return Unit.INSTANCE;
            case 78:
                ldh = ((C2641LgD) this.A00).A00;
                LDH.A00(M7L.A00, ldh);
                return Unit.INSTANCE;
            case 79:
            case 80:
                M40.A01((M40) this.A00).A00(null);
                return Unit.INSTANCE;
            case 84:
                AbstractC1735LCe abstractC1735LCe8 = (AbstractC1735LCe) this.A00;
                N0Q n0q = (N0Q) abstractC1735LCe8.A0D();
                InterfaceC6707NSb interfaceC6707NSb2 = n0q.A01;
                C4755Mb7 c4755Mb7 = new C4755Mb7(n0q.A05, false);
                LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(abstractC1735LCe8);
                MessengerScheduleMessageSender messengerScheduleMessageSender = n0q.A00;
                csz.A0q(interfaceC6707NSb2, 0);
                csz.A0g(messengerScheduleMessageSender);
                C5513Mr6 c5513Mr6 = new C5513Mr6();
                c5513Mr6.A04 = interfaceC6707NSb2;
                c5513Mr6.A05 = c4755Mb7;
                c5513Mr6.A00 = lifecycleScope2;
                c5513Mr6.A03 = messengerScheduleMessageSender;
                c5513Mr6.A02 = null;
                c5513Mr6.A01 = null;
                c5513Mr6.A08 = false;
                c5513Mr6.A07 = false;
                c5513Mr6.A06 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5513Mr6;
            case 85:
                C5305Mm2 c5305Mm2 = N0W.A00((AbstractC1735LCe) this.A00).A04;
                QuickPerformanceLogger quickPerformanceLoggerAsU = 7sI.A00.AsU();
                Integer num2 = c5305Mm2.A04;
                String strA00 = num2 != null ? AbstractC4525MTc.A00(num2) : "unknown";
                String str5 = c5305Mm2.A08;
                String str6 = c5305Mm2.A07;
                csz.A0g(str6);
                C4358MMi c4358MMi = new C4358MMi();
                c4358MMi.A01 = quickPerformanceLoggerAsU;
                c4358MMi.A02 = strA00;
                c4358MMi.A04 = str5;
                c4358MMi.A03 = str6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4358MMi;
            case 86:
                ((M45) this.A00).A01 = null;
                return Unit.INSTANCE;
            case 90:
                M45 m45 = (M45) this.A00;
                M9H m9hA00 = N0W.A00(m45);
                InterfaceC6707NSb interfaceC6707NSb3 = m9hA00.A03;
                C4755Mb7 c4755Mb8 = m9hA00.A05;
                LifecycleCoroutineScope lifecycleScope3 = LifecycleOwnerKt.getLifecycleScope(m45);
                MessengerScheduleMessageSender messengerScheduleMessageSender2 = m9hA00.A02;
                MessengerNotableEventsProvider messengerNotableEventsProvider = ((N0W) m45.A0D()).A01;
                C4634MXi c4634MXi = ((N0W) m45.A0D()).A00;
                boolean z5 = ((N0W) m45.A0D()).A06;
                boolean z6 = ((N0W) m45.A0D()).A05;
                C4358MMi c4358MMi2 = (C4358MMi) m45.A02.getValue();
                C5513Mr6 c5513Mr7 = new C5513Mr6();
                c5513Mr7.A04 = interfaceC6707NSb3;
                c5513Mr7.A05 = c4755Mb8;
                c5513Mr7.A00 = lifecycleScope3;
                c5513Mr7.A03 = messengerScheduleMessageSender2;
                c5513Mr7.A02 = messengerNotableEventsProvider;
                c5513Mr7.A01 = c4634MXi;
                c5513Mr7.A08 = z5;
                c5513Mr7.A07 = z6;
                c5513Mr7.A06 = c4358MMi2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5513Mr7;
            case 91:
                C3025LmP c3025LmP = (C3025LmP) this.A00;
                C4431MPg c4431MPg = c3025LmP.A02;
                if (c4431MPg == null) {
                    return null;
                }
                c3025LmP.A01.A07(c4431MPg);
                return null;
            case 92:
            case 97:
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(((C5331Mmb) this.A00).A08);
                return calendar;
            case 93:
                2Gk r11 = (2Gk) this.A00;
                int iA06 = AbstractC5346Mmq.A06(r11, MGY.A2P, null);
                int iA07 = AbstractC5346Mmq.A06(r11, MGY.A1t, null);
                GradientDrawable gradientDrawableA010 = Fv7.A09();
                Fv4.A0w(gradientDrawableA010, r11, C3369Lrx.A07);
                gradientDrawableA010.setStroke(r11.Fzs(C3369Lrx.A05), iA06);
                gradientDrawableA010.setColor(iA07);
                return gradientDrawableA010;
            case 94:
                float[] fArr = new float[8];
                int i = 0;
                do {
                    fArr[i] = Fv3.A00((2Gk) this.A00, C3369Lrx.A07);
                    i++;
                } while (i < 8);
                return fArr;
            case 95:
                return L9P.A02((L9P) this.A00);
            case 96:
                C2893LkH c2893LkH = (C2893LkH) this.A00;
                C5305Mm2 c5305Mm3 = c2893LkH.A00;
                if (c5305Mm3 != null) {
                    c5305Mm3.A03("suggestion_schedule_button", 4NS.A0N());
                }
                ScheduleMessageViewModel scheduleMessageViewModel = c2893LkH.A02;
                C6607NOe c6607NOeA02 = C6607NOe.A02(27);
                C6564NMm c6564NMmA05 = C6564NMm.A05(97);
                C5331Mmb c5331Mmb = (C5331Mmb) scheduleMessageViewModel.A08.getValue();
                if (c5331Mmb.A0E) {
                    scheduleMessageViewModel.A09(c6607NOeA02, c6564NMmA05);
                } else {
                    Yoq yoq = scheduleMessageViewModel.A07;
                    String str7 = c5331Mmb.A06;
                    csz.A0n(str7);
                    C6166N4u c6166N4u = new C6166N4u();
                    c6166N4u.A00 = str7;
                    AbstractC1602L6v.A1P(yoq, c6166N4u);
                }
                return Unit.INSTANCE;
            case 98:
                return Dhh.A0z(((C5331Mmb) this.A00).A0E);
            case 99:
                C5165Mi4 c5165Mi4 = (C5165Mi4) this.A00;
                if (c5165Mi4 != null) {
                    return AbstractC4529MTg.A00(c5165Mi4);
                }
                return null;
            case 103:
                M8I m8i = (M8I) this.A00;
                m8i.A01 = true;
                M99 m99 = ((N0K) M8I.A02(m8i).A00.getValue()).A00;
                InterfaceC6707NSb interfaceC6707NSbA0F2 = M8I.A02(m8i).A0F();
                MetaAILoggingParams metaAILoggingParams = m99.A03;
                EnumC4132MDb enumC4132MDb = m99.A04;
                String str8 = m99.A05;
                7Bs.A17(1, metaAILoggingParams, enumC4132MDb, str8);
                C5505Mqy c5505Mqy = new C5505Mqy();
                c5505Mqy.A00 = interfaceC6707NSbA0F2;
                c5505Mqy.A01 = metaAILoggingParams;
                c5505Mqy.A02 = enumC4132MDb;
                c5505Mqy.A03 = str8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5505Mqy;
            case 104:
                return AbstractC1600L6t.A0d(this.A00);
            case 105:
                LDE lde = ((C3505Lu9) this.A00).A02;
                C5029Mfg c5029Mfg = lde.A00;
                N50.A01(C5029Mfg.A00(c5029Mfg), C5029Mfg.A01(c5029Mfg), (N50) c5029Mfg.A00, "meta_ai_nux_action", null, null, 4NS.A0N());
                M7N m7n = M7N.A00;
                Yoq yoq2 = lde.A02;
                boolean z7 = ((C4757Mb9) yoq2.getValue()).A01;
                C4757Mb9 c4757Mb9 = new C4757Mb9();
                c4757Mb9.A00 = m7n;
                c4757Mb9.A01 = z7;
                AbstractC1602L6v.A1Q(yoq2, null, c4757Mb9);
                return Unit.INSTANCE;
            case 106:
                LDE lde2 = ((C3505Lu9) this.A00).A02;
                C5029Mfg c5029Mfg2 = lde2.A00;
                N50.A01(C5029Mfg.A00(c5029Mfg2), C5029Mfg.A01(c5029Mfg2), (N50) c5029Mfg2.A00, "meta_ai_nux_not_now_clicked", null, null, 4NS.A0N());
                M7P m7p = M7P.A00;
                Yoq yoq3 = lde2.A02;
                boolean z8 = ((C4757Mb9) yoq3.getValue()).A01;
                C4757Mb9 c4757Mb10 = new C4757Mb9();
                c4757Mb10.A00 = m7p;
                c4757Mb10.A01 = z8;
                AbstractC1602L6v.A1Q(yoq3, null, c4757Mb10);
                return Unit.INSTANCE;
            case 107:
                Activity activityA00 = 1QE.A00(Fv3.A06(this.A00));
                if (activityA00 == null || (window2 = activityA00.getWindow()) == null || (decorView = window2.getDecorView()) == null || (r0 = 0OO.A00(decorView)) == null) {
                    return 24;
                }
                return Integer.valueOf(AbstractC1602L6v.A0A(r0));
            case 108:
                return Boolean.valueOf(((C4757Mb9) ((C3505Lu9) this.A00).A02.A03.getValue()).A01);
            case 109:
                return ((C3505Lu9) this.A00).A02.A01.A00;
            case 110:
                Yoq yoq4 = ((LDE) this.A00).A02;
                MJ8 mj8 = ((C4757Mb9) yoq4.getValue()).A00;
                C4757Mb9 c4757Mb11 = new C4757Mb9();
                c4757Mb11.A00 = mj8;
                c4757Mb11.A01 = true;
                AbstractC1602L6v.A1P(yoq4, c4757Mb11);
                return Unit.INSTANCE;
            case 111:
                Sl6 sl6 = new Sl6(this.A00, 99);
                MEJ mej = MEJ.Default;
                C4747Maz c4747Maz = new C4747Maz();
                c4747Maz.A00 = mej;
                c4747Maz.A01 = sl6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4747Maz;
            case 112:
                fum fumVar = MJV.A01;
                if (fumVar != null) {
                    fumVar.invoke(MAU.CHAT, this.A00);
                }
                return Unit.INSTANCE;
            case 113:
                ((InterfaceC7006Nbb) this.A00).EUJ();
                return Unit.INSTANCE;
            case 114:
                obj = (InterfaceC7006Nbb) this.A00;
                ((AbstractC3907M3x) obj).A0P(null);
                return Unit.INSTANCE;
            case 115:
                InterfaceC7006Nbb interfaceC7006Nbb = (InterfaceC7006Nbb) this.A00;
                interfaceC7006Nbb.ETz();
                LDQ.A01(interfaceC7006Nbb.Bjn(), interfaceC7006Nbb.CHb(), interfaceC7006Nbb.CHc(), null);
                return Unit.INSTANCE;
            case 116:
                InterfaceC7006Nbb interfaceC7006Nbb2 = (InterfaceC7006Nbb) this.A00;
                interfaceC7006Nbb2.ETw();
                ldqA0Q = interfaceC7006Nbb2.Bjn();
                ldqA0Q.A04();
                return Unit.INSTANCE;
            case 117:
                C4024M8v c4024M8v = (C4024M8v) this.A00;
                LDQ ldq5 = c4024M8v.A04;
                if (ldq5 != null) {
                    return Boolean.valueOf(ldq5.A08(c4024M8v.A0I().A02()));
                }
                AbstractC1600L6t.A1B();
                throw 0S4.createAndThrow();
            case 118:
                ((C4024M8v) this.A00).A00.A02("https://www.facebook.com/privacy/genai");
                return Unit.INSTANCE;
            case 119:
                C4024M8v c4024M8v2 = (C4024M8v) this.A00;
                LDQ ldq6 = c4024M8v2.A04;
                if (ldq6 == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                C4667MYp c4667MYp = c4024M8v2.A02;
                ldq6.A07(c4667MYp.A05, c4667MYp.A06);
                return Unit.INSTANCE;
            case 120:
                C4024M8v c4024M8v3 = (C4024M8v) this.A00;
                MmD.A0A(null, c4024M8v3, c4024M8v3.A0R(), "WriteWithAIBadReasonBottomSheet", C6612NOj.A03(c4024M8v3, 85));
                C4024M8v.A00(c4024M8v3);
                return Unit.INSTANCE;
            case 121:
                ((MmD) this.A00).A0L();
                return Unit.INSTANCE;
            case 122:
                C4024M8v c4024M8v4 = (C4024M8v) this.A00;
                c4024M8v4.A0O(null);
                C4024M8v.A00(c4024M8v4);
                return Unit.INSTANCE;
            case 123:
                C2719LhT c2719LhT = (C2719LhT) this.A00;
                20X r12 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                Function0 function1 = c2719LhT.A01;
                if (function1 != null && (objInvoke = function1.invoke()) != null) {
                    arrayListA0z.add(objInvoke);
                }
                Object objInvoke2 = c2719LhT.A00.invoke();
                if (objInvoke2 != null) {
                    arrayListA0z.add(objInvoke2);
                }
                return Fv7.A0d(r12, arrayListA0z);
            case 124:
                return ((AbstractC1735LCe) ((AbstractC1734LCd) this.A00).A02.getValue()).A0E();
            case 125:
                return ((AbstractC3907M3x) ((AbstractC1734LCd) this.A00).A02.getValue()).A0K();
            case 126:
                return AbstractC1600L6t.A0p(((AbstractC3907M3x) ((AbstractC1734LCd) this.A00).A02.getValue()).A02);
            case 127:
                Fragment fragment5 = ((Fragment) this.A00).mParentFragment;
                if (!(fragment5 instanceof AbstractC3907M3x) || fragment5 == null) {
                    throw 001.A0Q("Parent fragment must be MetaAiBaseLauncherFragment");
                }
                return fragment5;
            case 128:
                return ((AbstractC1734LCd) this.A00).A08();
            case 129:
                Object value = ((AbstractC1735LCe) ((AbstractC1734LCd) this.A00).A02.getValue()).A09.getValue();
                if (value != null) {
                    return value;
                }
                throw 001.A0Q("Session can't be null");
            case 130:
                return 3Bd.A00(AbstractC1600L6t.A0p(((AbstractC3907M3x) this.A00).A02));
            case 131:
                function0 = (Function0) this.A00;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 132:
                AbstractC3907M3x abstractC3907M3x = (AbstractC3907M3x) this.A00;
                String string = abstractC3907M3x.requireContext().getString(2132029526);
                QJa qJa = QJa.A00;
                MEJ mejA0K = abstractC3907M3x.A0K();
                boolean z9 = ((abstractC3907M3x instanceof M8P) || (abstractC3907M3x instanceof M8W) || (abstractC3907M3x instanceof M8S)) ? false : true;
                MGY mgy = null;
                if (abstractC3907M3x.getContext() != null && AbstractC1600L6t.A0r().Aqe(MGU.A05)) {
                    mgy = MGY.A0F;
                }
                1Rt r13 = null;
                return new C5341Mml(r13, mejA0K, mgy, r13, string, r13, qJa, 1073600382, z9);
            case 133:
                AbstractC3907M3x abstractC3907M3x2 = (AbstractC3907M3x) this.A00;
                Fuk fuk = (Fuk) abstractC3907M3x2.A01.getValue();
                C6207N6l c6207N6l = new C6207N6l(abstractC3907M3x2);
                csz.A0n(fuk);
                C2721LhV c2721LhV = new C2721LhV();
                c2721LhV.A01 = fuk;
                c2721LhV.A00 = c6207N6l;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2721LhV;
            case 134:
                Thread thread = Looper.getMainLooper().getThread();
                Thread threadCurrentThread = Thread.currentThread();
                if (!csz.areEqual(thread, threadCurrentThread)) {
                    throw 18m.A0X("Block must be accessed only on UI thread, but it is running on ", threadCurrentThread.getName());
                }
                return ((Function0) this.A00).invoke();
            case 135:
                ((5CQ) this.A00).cancel();
                return Unit.INSTANCE;
            case 136:
                MmD mmD = (MmD) this.A00;
                Context context = mmD.A00;
                InterfaceC6707NSb interfaceC6707NSb4 = mmD.A01;
                Yoq yoq5 = mmD.A02;
                NIY niyA13 = AbstractC1600L6t.A13(mmD, 104);
                NIU niuA14 = AbstractC1600L6t.A14(mmD, 131);
                NIY niyA14 = AbstractC1600L6t.A13(mmD, 105);
                NIU niuA15 = AbstractC1600L6t.A14(mmD, 132);
                C4718MaV c4718MaV = new C4718MaV();
                c4718MaV.A00 = context;
                c4718MaV.A02 = interfaceC6707NSb4;
                c4718MaV.A09 = yoq5;
                c4718MaV.A07 = niyA13;
                c4718MaV.A05 = niuA14;
                c4718MaV.A08 = niyA14;
                c4718MaV.A06 = niuA15;
                c4718MaV.A01 = new 20d(C6564NMm.A05(106));
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4718MaV;
            case 137:
                return ((MmD) this.A00).A0I().A01().getViewModelStore();
            case 138:
                return Fv3.A08(AbstractC5346Mmq.A05((2Gk) this.A00, MGY.A2u));
            case 139:
                ((C3572LvF) this.A00).A0B.invoke((Object) null);
                return Unit.INSTANCE;
            case 140:
                return Float.valueOf(Fv3.A00((2Gk) this.A00, 2J6.A0Z()));
            case 141:
                return Float.valueOf(AbstractC1601L6u.A04((2Gk) this.A00, 26.0f));
            case 142:
                C2813Liz c2813Liz = (C2813Liz) this.A00;
                Fuk fuk2 = c2813Liz.A02;
                Function1 function2 = c2813Liz.A01;
                C6209N6n c6209N6n = c2813Liz.A00;
                18m.A1A(fuk2, function2, c6209N6n);
                C2812Liy c2812Liy = new C2812Liy();
                c2812Liy.A02 = fuk2;
                c2812Liy.A01 = function2;
                c2812Liy.A00 = c6209N6n;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2812Liy;
            case 143:
                C6209N6n c6209N6n2 = (C6209N6n) this.A00;
                if (!c6209N6n2.A03.isEmpty()) {
                    String str9 = ((MOX) c6209N6n2.A03.A0T()).A01;
                    if (str9 != null) {
                        c6209N6n2.A03(new C6553NMb(c6209N6n2, str9));
                    } else {
                        C6209N6n.A00(c6209N6n2);
                        c6209N6n2.A00.AXj(null);
                        c6209N6n2.A03.clear();
                    }
                }
                return Unit.INSTANCE;
            case 144:
                C6209N6n c6209N6n3 = (C6209N6n) this.A00;
                C6209N6n.A00(c6209N6n3);
                c6209N6n3.A00.AXj(null);
                c6209N6n3.A03.clear();
                return Unit.INSTANCE;
            case 145:
                ShapeDrawable shapeDrawableA0O = AbstractC1602L6v.A0O();
                shapeDrawableA0O.getPaint().setColor(AbstractC5346Mmq.A05((2Gk) this.A00, MGY.A2A));
                return shapeDrawableA0O;
            case 146:
                ShapeDrawable shapeDrawableA0O2 = AbstractC1602L6v.A0O();
                shapeDrawableA0O2.getPaint().setColor(AbstractC5346Mmq.A05((2Gk) this.A00, MGY.A2u));
                return shapeDrawableA0O2;
            case 147:
                return C5110MhA.A00(0SF.A0V("meta_ai_suggestion_response_", ((C3140LoG) this.A00).A00));
            case 148:
            case 151:
                ((View) this.A00).setKeepScreenOn(false);
                return Unit.INSTANCE;
            case 149:
                return new M4U(Fv3.A06(this.A00));
            case 150:
                dsy dsyVar = (dsy) this.A00;
                dsyVar.A0B = true;
                dsyVar.A0K();
                return Unit.INSTANCE;
            case 152:
                C3554Lux c3554Lux = (C3554Lux) this.A00;
                Set set = C3554Lux.A09;
                List listA14 = QJX.A14(QJb.A15("", "", "", c3554Lux.A00.A02, C6607NOe.A02(33)), new char[]{'\n'}, 0);
                ArrayList arrayListA0T = Dhq.A0T(listA14);
                Iterator it = listA14.iterator();
                while (it.hasNext()) {
                    String strA0n = 001.A0n(it);
                    csz.A0q(strA0n, 0);
                    1L5 r14 = new 1L5(0, strA0n.length() - 1);
                    boolean z10 = false;
                    if (!(r14 instanceof Collection) || !18k.A1X(r14)) {
                        Iterator it2 = r14.iterator();
                        while (it2.hasNext()) {
                            if (C3554Lux.A09.contains(Byte.valueOf(Character.getDirectionality(strA0n.codePointAt(18k.A06(it2)))))) {
                                z10 = true;
                            }
                            break;
                        }
                    }
                    arrayListA0T.add(Boolean.valueOf(z10));
                }
                return arrayListA0T;
            case 153:
                function0 = (Function0) this.A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 154:
                C3608Lvp c3608Lvp = (C3608Lvp) this.A00;
                long j4 = C3608Lvp.A05;
                InterfaceC6686NRg interfaceC6686NRg = c3608Lvp.A02.A02;
                z = false;
                if (!(interfaceC6686NRg instanceof N5J)) {
                    if (interfaceC6686NRg instanceof N5I) {
                        z2 = ((N5I) interfaceC6686NRg).A00;
                    }
                    return Boolean.valueOf(z);
                }
                z2 = ((N5J) interfaceC6686NRg).A00;
                if (z2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 155:
                function0 = ((C2973LlZ) this.A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 156:
                return 3Bc.A0E(((C3509LuD) this.A00).A01.A00);
            case 157:
            case 158:
            case 159:
                return Unit.INSTANCE;
            case 160:
                ((fum) this.A00).invoke(-100, (Object) null);
                return Unit.INSTANCE;
            case 161:
                Dhh.A1E(this.A00);
                return Unit.INSTANCE;
            case 162:
                return Fv3.A0w(this.A00);
            case 163:
                return Float.valueOf(18m.A00((Context) this.A00));
            case 164:
                String strA01 = C5152Mhr.A00(((C3513LuI) this.A00).A02.A06);
                if (strA01 == null) {
                    strA01 = "";
                }
                return 09E.A04(strA01);
            case 165:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 166:
                EnumC4083MBd enumC4083MBd = ((C3555Luy) this.A00).A02.A00;
                if (enumC4083MBd != null) {
                    z = false;
                    if (enumC4083MBd == EnumC4083MBd.FETCHING) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 167:
                Fv3.A1X(this.A00);
                return Unit.INSTANCE;
            case 168:
            case 169:
                1Pm.A00();
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6563NMl(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }
}
