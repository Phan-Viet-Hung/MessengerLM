package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Myl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5984Myl implements 5mW, 4G4 {
    public static final int A0a = View.generateViewId();
    public Context A00;
    public ViewGroup A01;
    public LinearLayout A02;
    public Fragment A03;
    public FbUserSession A04;
    public 38y A05;
    public 391 A06;
    public 19I A07;
    public 19I A08;
    public 19I A09;
    public 19I A0A;
    public 19I A0B;
    public 19I A0C;
    public 19I A0D;
    public C2491Lcz A0E;
    public ThreadKey A0F;
    public InterfaceC6742NTk A0G;
    public 5M9 A0H;
    public Hnd A0I;
    public MailboxThreadSourceKey A0J;
    public 5Os A0K;
    public M37 A0L;
    public 0V3 A0M;
    public 0V3 A0N;
    public 0V3 A0O;
    public Function0 A0P;
    public 5Jf A0Q;
    public 5Jf A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public ViewGroup A0V;
    public FrameLayout A0W;
    public FrameLayout A0X;
    public LithoView A0Y;
    public Integer A0Z;

    public static final 1wE A00(C5984Myl c5984Myl) {
        return (1wE) 19I.A0F(c5984Myl.A0D);
    }

    public static final VoiceCardFragment A01(C5984Myl c5984Myl) {
        Fragment fragment = c5984Myl.A03;
        if (fragment instanceof VoiceCardFragment) {
            return (VoiceCardFragment) fragment;
        }
        return null;
    }

    private final void A02() {
        VoiceCardFragment voiceCardFragment;
        VoiceCardFragment voiceCardFragmentA01 = A01(this);
        if (voiceCardFragmentA01 != null) {
            VoiceCardFragment.A02(voiceCardFragmentA01).A0B(6VF.A03);
        }
        this.A0H = 5M9.A03;
        this.A0I.AmZ(new AiVoiceSessionStatusUpdateEvent(false, false));
        C5249Mkb.A01(this, false);
        A00(this).A04(true);
        Fragment fragment = this.A03;
        if (!(fragment instanceof VoiceCardFragment) || (voiceCardFragment = (VoiceCardFragment) fragment) == null) {
            return;
        }
        voiceCardFragment.A0J();
    }

    public static final void A03(C5984Myl c5984Myl) {
        Fuk fuk;
        C5338Mmi c5338Mmi;
        AbstractC4520MSx abstractC4520MSx;
        5M9 r0;
        5M9 r1 = c5984Myl.A0H;
        if (r1 == 5M9.A02) {
            r0 = 5M9.A04;
        } else {
            if (r1 != 5M9.A03) {
                if (r1 == 5M9.A04 || r1 == 5M9.A05) {
                    19I.A0H(c5984Myl.A09);
                    if (1x5.A02(c5984Myl.A04)) {
                        VoiceCardFragment voiceCardFragmentA01 = A01(c5984Myl);
                        if (voiceCardFragmentA01 == null || (fuk = VoiceCardFragment.A02(voiceCardFragmentA01).A0e) == null || (c5338Mmi = (C5338Mmi) fuk.getValue()) == null || (abstractC4520MSx = c5338Mmi.A08) == null || AbstractC4947MeH.A01(abstractC4520MSx)) {
                            return;
                        }
                        Fragment fragment = c5984Myl.A03;
                        csz.A0t(fragment, "null cannot be cast to non-null type com.meta.metaai.voicecard.core.intf.VoiceCardContent");
                        ((VoiceCardFragment) fragment).A0L(false);
                        return;
                    }
                }
                0sS.A0E("BizAiAgentThreadViewManager", 002.A0N("AiVoiceComposerEntry button shown in wrong threadViewState: ", r1));
                return;
            }
            r0 = 5M9.A05;
        }
        c5984Myl.Fyu(r0);
    }

    public static final void A04(C5984Myl c5984Myl) {
        5zE r2 = (5zE) 19I.A0F(c5984Myl.A07);
        FbUserSession fbUserSession = c5984Myl.A04;
        ThreadKey threadKey = c5984Myl.A0F;
        C2491Lcz c2491Lcz = c5984Myl.A0E;
        r2.A0W(C2491Lcz.A00(c2491Lcz), fbUserSession, threadKey, (String) null, c2491Lcz.A08, !c2491Lcz.A0B ? 1 : 0, AbstractC1604L6x.A1Z(c5984Myl.A00));
    }

    public static final void A05(C5984Myl c5984Myl) {
        LinearLayout linearLayout = c5984Myl.A02;
        if (linearLayout != null) {
            linearLayout.post(new N8G(c5984Myl));
        }
        5M9 r4 = 5M9.A04;
        A06(c5984Myl, r4);
        c5984Myl.A0I.AmZ(new AiVoiceSessionStatusUpdateEvent(true, false));
        Fragment fragment = c5984Myl.A03;
        AbstractC1603L6w.A0v(fragment instanceof VoiceCardFragment ? 1 : 0, fragment);
        c5984Myl.A0H = r4;
        AbstractC1602L6v.A1H(c5984Myl.A08);
        A04(c5984Myl);
    }

    public static final void A06(C5984Myl c5984Myl, 5M9 r6) {
        LinearLayout linearLayout = c5984Myl.A02;
        if (linearLayout != null) {
            linearLayout.removeView(c5984Myl.A01);
            linearLayout.removeView(c5984Myl.A0V);
            linearLayout.removeView(c5984Myl.A0W);
            int iOrdinal = r6.ordinal();
            if (iOrdinal == 1 || iOrdinal == 0) {
                ViewGroup viewGroup = c5984Myl.A01;
                if (viewGroup != null) {
                    linearLayout.addView(viewGroup, 0);
                }
                LithoView lithoView = c5984Myl.A0Y;
                if (lithoView == null || linearLayout.indexOfChild(lithoView) != -1) {
                    return;
                }
                linearLayout.addView(lithoView);
                return;
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                ViewGroup viewGroup2 = c5984Myl.A0V;
                if (viewGroup2 != null) {
                    linearLayout.addView(viewGroup2, 0);
                }
                FrameLayout frameLayout = c5984Myl.A0W;
                if (frameLayout != null) {
                    linearLayout.addView(frameLayout, 1);
                }
                AbstractC1604L6x.A0q(c5984Myl.A0Y, linearLayout);
                c5984Myl.A0P.invoke();
                return;
            }
            ViewGroup viewGroup3 = c5984Myl.A01;
            if (viewGroup3 != null) {
                linearLayout.addView(viewGroup3, 0);
            }
            19I.A0H(c5984Myl.A09);
            boolean zA02 = 1x5.A02(c5984Myl.A04);
            LithoView lithoView2 = c5984Myl.A0Y;
            if (!zA02) {
                linearLayout.removeView(lithoView2);
            } else {
                AbstractC1604L6x.A0q(lithoView2, linearLayout);
                c5984Myl.A0I.AmZ(ClearMessageReplySummaryEvent.A03);
            }
        }
    }

    public static final void A07(C5984Myl c5984Myl, boolean z) {
        LinearLayout linearLayout;
        VoiceCardFragment voiceCardFragment;
        5M9 r4 = 5M9.A02;
        c5984Myl.A0H = r4;
        c5984Myl.A0I.AmZ(new AiVoiceSessionStatusUpdateEvent(false, false));
        ((C5249Mkb) c5984Myl.A0M.getValue()).A08(false);
        InterfaceC6742NTk interfaceC6742NTk = c5984Myl.A0G;
        if (interfaceC6742NTk != null) {
            interfaceC6742NTk.Ao5();
        }
        A06(c5984Myl, r4);
        A00(c5984Myl).A04(true);
        Fragment fragment = c5984Myl.A03;
        if ((fragment instanceof VoiceCardFragment) && (voiceCardFragment = (VoiceCardFragment) fragment) != null) {
            voiceCardFragment.A0J();
        }
        A00(c5984Myl).A05(false);
        Fragment fragment2 = c5984Myl.A03;
        if (fragment2 != null) {
            08j r0 = HqC.A0E(c5984Myl.A05);
            r0.A0K(fragment2);
            r0.A09();
        }
        c5984Myl.A03 = null;
        if (z && (linearLayout = c5984Myl.A02) != null) {
            linearLayout.post(new N8H(c5984Myl));
        }
        if (!c5984Myl.A0E.A0B || interfaceC6742NTk == null) {
            return;
        }
        interfaceC6742NTk.Fkg(1.0f);
    }

    public void AAJ(5M9 r3) {
        LinearLayout linearLayout;
        if (r3.A02()) {
            A06(this, r3);
            if (r3 == 5M9.A04 || (linearLayout = this.A02) == null) {
                return;
            }
            linearLayout.post(new N8H(this));
        }
    }

    public void Aei(5M9 r13, float f) {
        1s7 viewLifecycleOwner;
        InterfaceC6742NTk interfaceC6742NTk;
        1oH r0;
        boolean zA02 = r13.A02();
        if (zA02) {
            ((C5249Mkb) this.A0M.getValue()).A01 = ((5BD) 1DJ.A06(this.A04, 98581)).A00(this.A0F).A01;
            C5249Mkb.A01(this, zA02);
            this.A0H = r13;
            1oH r1 = this.A05;
            if (!(r1 instanceof 1oH) || (r0 = r1) == null || (viewLifecycleOwner = r0.visibilityLifecycle) == null) {
                viewLifecycleOwner = r1.getViewLifecycleOwner();
            }
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner);
            NIB nib = new NIB(viewLifecycleOwner, this, (5Bx) null, 30);
            1Eu r4 = 1Eu.A00;
            this.A0R = 1G9.A04(r4, nib, lifecycleScope);
            this.A0Q = 1G9.A04(r4, new NIB(viewLifecycleOwner, this, (5Bx) null, 32), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
            if (this.A0E.A0B && r13 == 5M9.A04 && (interfaceC6742NTk = this.A0G) != null) {
                interfaceC6742NTk.Fkg(0.03f);
                interfaceC6742NTk.A7Q(this.A0L);
                interfaceC6742NTk.FeI(C6610NOh.A03(this, 168));
            }
            FrameLayout frameLayout = new FrameLayout(this.A00);
            frameLayout.setId(A0a);
            AbstractC1601L6u.A1J(frameLayout, -1, 0);
            this.A01 = frameLayout;
            this.A0Z = Integer.valueOf(f == 100.0f ? 3 : 4);
            frameLayout.setKeepScreenOn(true);
            FrameLayout frameLayout2 = this.A0X;
            if (frameLayout2 != null) {
                MK4 mk4 = new MK4();
                mk4.A00 = frameLayout2;
                mk4.A01 = new L8A(mk4, 3);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                38y r7 = this.A05;
                MailboxThreadSourceKey mailboxThreadSourceKey = this.A0J;
                MetaAiRepository metaAiRepository = (MetaAiRepository) 19I.A0F(this.A0B);
                18m.A1A(r7, mailboxThreadSourceKey, metaAiRepository);
                1G9.A07(new NI8((View) null, (Fragment) r7, mk4, metaAiRepository, mailboxThreadSourceKey, (5Bx) null), LifecycleOwnerKt.getLifecycleScope(r7));
            }
        }
    }

    public void Ah1() {
        ViewGroup viewGroup = this.A01;
        if (viewGroup != null) {
            viewGroup.setKeepScreenOn(false);
        }
        this.A0X = null;
        this.A02 = null;
        this.A0V = null;
        this.A0Y = null;
        this.A0W = null;
        this.A03 = null;
        this.A01 = null;
        InterfaceC6742NTk interfaceC6742NTk = this.A0G;
        if (interfaceC6742NTk != null) {
            interfaceC6742NTk.FUQ(this.A0L);
        }
        C5249Mkb.A01(this, false);
        19I.A0H(this.A09);
        if ((!1x5.A03(this.A04)) || this.A0E.A0B) {
            this.A0H = 5M9.A02;
        }
        5Jf r0 = this.A0R;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0R = null;
        5Jf r1 = this.A0Q;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        this.A0Q = null;
    }

    public void An2(String str, String str2) {
        37n r3 = 4IE.A00();
        if (r3 != null) {
            if (A00(this).A0D()) {
                AbstractC5182MiR.A00(this.A00, C6569NMr.A03(this.A05.getViewLifecycleOwner(), this, 46));
                return;
            } else if (!A00(this).A0C()) {
                AbstractC5182MiR.A01(this.A00, C6571NMt.A02(r3, this.A05.getViewLifecycleOwner(), this, 24));
                return;
            }
        }
        A03(this);
    }

    public 5M9 DHW() {
        return this.A0H;
    }

    public boolean E7c() {
        Integer num = this.A0Z;
        return num != null && num.intValue() == 4;
    }

    public void EOc() {
        5zE r3 = (5zE) 19I.A0F(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        C2491Lcz c2491Lcz = this.A0E;
        7HZ r4 = C2491Lcz.A00(c2491Lcz);
        int i = !c2491Lcz.A0B ? 1 : 0;
        boolean z = this.A0S;
        String str = c2491Lcz.A08;
        37n r0 = 4IE.A00();
        String str2 = r0 != null ? r0.A03 : null;
        csz.A0n(fbUserSession);
        r3.A0Z(r4, fbUserSession, threadKey, z ? "unmute_output_icon" : "mute_output_icon", str, str2, i);
        VoiceCardFragment voiceCardFragmentA01 = A01(this);
        if (voiceCardFragmentA01 != null) {
            LDY.A08(VoiceCardFragment.A02(voiceCardFragmentA01), this.A0S);
        }
        this.A0O.getValue();
        ViewGroup viewGroup = this.A01;
        if (viewGroup != null) {
            viewGroup.performHapticFeedback(1);
        }
    }

    public void Epm() {
        int i = this.A0H.A02() ? 36 : 24;
        5zE r1 = (5zE) 19I.A0F(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        C2491Lcz c2491Lcz = this.A0E;
        7HZ r2 = C2491Lcz.A00(c2491Lcz);
        String str = c2491Lcz.A08;
        37n r0 = 4IE.A00();
        r1.A0X(r2, fbUserSession, threadKey, str, r0 != null ? r0.A03 : null, i, AbstractC1604L6x.A1Z(this.A00), false);
    }

    public void Epn() {
        int i = this.A0H.A02() ? 36 : 24;
        5zE r1 = (5zE) 19I.A0F(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        C2491Lcz c2491Lcz = this.A0E;
        7HZ r2 = C2491Lcz.A00(c2491Lcz);
        String str = c2491Lcz.A08;
        37n r0 = 4IE.A00();
        r1.A0X(r2, fbUserSession, threadKey, str, r0 != null ? r0.A03 : null, i, AbstractC1604L6x.A1Z(this.A00), true);
    }

    public void Eps(boolean z) {
        VoiceCardFragment voiceCardFragmentA01 = A01(this);
        if (voiceCardFragmentA01 != null) {
            VoiceCardFragment.A02(voiceCardFragmentA01).A0D(!z);
        }
        this.A0O.getValue();
        ViewGroup viewGroup = this.A01;
        if (viewGroup != null) {
            viewGroup.performHapticFeedback(1);
        }
    }

    public void FBR() {
        ((5ly) 19I.A0F(this.A08)).A03();
        5M9 r2 = this.A0H;
        if (r2.A02()) {
            VoiceCardFragment voiceCardFragmentA01 = A01(this);
            19I.A0H(this.A09);
            boolean zA0N = !1x5.A03(this.A04);
            if (voiceCardFragmentA01 != null) {
                zA0N = voiceCardFragmentA01.A0N(zA0N);
            }
            if (r2 == 5M9.A04 && zA0N) {
                A07(this, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    public void FBX() {
        boolean zA0F;
        boolean z;
        boolean z2;
        5M9 r4 = this.A0H;
        if (r4.A02()) {
            boolean zA0K = ((1PK) 19I.A0F(this.A0A)).A0K();
            if (zA0K) {
                19I.A0H(this.A09);
                zA0F = !1x5.A03(this.A04);
            } else {
                zA0F = A00(this).A0F(false);
            }
            VoiceCardFragment voiceCardFragmentA01 = A01(this);
            if (voiceCardFragmentA01 != null && voiceCardFragmentA01.A0M(zA0F)) {
                z = true;
                z2 = true;
                if (!zA0K) {
                }
                this.A0T = z2;
                if (z) {
                    A00(this).A04(true);
                    if (r4 == 5M9.A05) {
                        A02();
                    }
                }
                A00(this).A05(false);
            }
            z = false;
            z2 = false;
            this.A0T = z2;
            if (z) {
                A00(this).A04(true);
                if (r4 == 5M9.A05) {
                    A02();
                }
            }
            A00(this).A05(false);
        }
    }

    public void FC6() {
        VoiceCardFragment voiceCardFragmentA01 = A01(this);
        if (voiceCardFragmentA01 != null && voiceCardFragmentA01.A04 && this.A0T) {
            voiceCardFragmentA01.A0L(true);
            if (this.A0H == 5M9.A03) {
                this.A0H = 5M9.A05;
                this.A0I.AmZ(new AiVoiceSessionStatusUpdateEvent(true, false));
                C5249Mkb.A01(this, true);
                VoiceCardFragment voiceCardFragmentA02 = A01(this);
                if (voiceCardFragmentA02 != null) {
                    voiceCardFragmentA02.A0K();
                }
            }
        }
        if (this.A0H.A02()) {
            A00(this).A05(true);
        } else if (this.A0E.A0F && A00(this).A0B()) {
            Fyu(5M9.A04);
        }
        if (A00(this).A0B()) {
            C2491Lcz c2491Lcz = this.A0E;
            7HF r1 = c2491Lcz.A00;
            if ((r1 == 7HF.A1V || r1 == 7HF.A1I) && ((1PK) 19I.A0F(this.A0A)).A0K()) {
                5zE r3 = (5zE) 19I.A0F(this.A07);
                FbUserSession fbUserSession = this.A04;
                ThreadKey threadKey = this.A0F;
                7HZ r4 = 6jj.A00(r1);
                String str = c2491Lcz.A08;
                37n r0 = 4IE.A00();
                r3.A0c(r4, fbUserSession, threadKey, str, r0 != null ? r0.A03 : null, AbstractC1604L6x.A1Z(this.A00));
            }
        }
    }

    public void Fdf(String str) {
    }

    public void FqB(ViewGroup viewGroup, FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout, LithoView lithoView) {
        this.A0X = frameLayout;
        this.A0V = viewGroup;
        this.A0Y = lithoView;
        this.A0W = frameLayout2;
        this.A02 = linearLayout;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb  */
    public void FuG(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        Fragment fragment = this.A03;
        if (fragment == null || !fragment.isAdded()) {
            ViewGroup viewGroup = this.A01;
            if (!(viewGroup instanceof FrameLayout) || viewGroup == null) {
                return;
            }
            if (fragment == null) {
                if (z) {
                    z2 = this.A0E.A01.A02();
                }
                AbstractC1602L6v.A1H(this.A08);
                A00(this).A04(false);
                C2491Lcz c2491Lcz = this.A0E;
                String strA03 = c2491Lcz.A09;
                String strA04 = strA03;
                if (strA03 == null) {
                    7HF r0 = c2491Lcz.A00;
                    strA04 = null;
                    if (r0 != null) {
                        strA04 = 6jj.A03(r0);
                        csz.A0n(strA04);
                        if (!strA04.startsWith("meta_ai_")) {
                            strA04 = 0SF.A0b("meta_ai_", strA04);
                        }
                    }
                }
                7HF r11 = c2491Lcz.A00;
                if (strA03 == null) {
                    strA03 = r11 == null ? null : 6jj.A03(r11);
                }
                FbUserSession fbUserSession = this.A04;
                long j = this.A0F.A02;
                if (strA04 == null) {
                    strA04 = "";
                }
                String strA00 = c2491Lcz.A08;
                if (strA00 == null) {
                    strA00 = 5ly.A00(19I.A0F(this.A08));
                }
                H7c h7c = (H7c) this.A0N.getValue();
                3Bf r22 = h7c != null ? h7c.A00 : Dhg.A11(ANR.A0i());
                if (c2491Lcz.A0B) {
                    z3 = c2491Lcz.A0A ? false : true;
                }
                M9I m9i = M9I.A00;
                MGY mgy = MGY.A1b;
                MPF mpf = new MPF();
                mpf.A03 = z3;
                mpf.A00 = m9i;
                mpf.A01 = mgy;
                mpf.A02 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                6VF r20 = this.A0H.A00();
                19I.A0H(this.A09);
                if (!18k.A1Y(18k.A0Z(fbUserSession), 36321808278177093L)) {
                    19I.A0H(this.A09);
                    z4 = 1x5.A03(fbUserSession);
                }
                19I.A0H(this.A09);
                boolean z5 = 18k.A1Y(1B2.A09(), 36318707312179017L) || 18k.A1Y(1B2.A06(), 72340701102676790L);
                boolean zA1Y = 18k.A1Y(19I.A09(this.A09), 72341169253785697L);
                String str = c2491Lcz.A05;
                boolean zA1Y2 = 18k.A1Y(19I.A09(this.A09), 72340701104184130L);
                7HZ r16 = 6jj.A00(r11);
                String str2 = c2491Lcz.A03;
                String str3 = c2491Lcz.A04;
                Boolean boolValueOf = Boolean.valueOf(z2);
                String strA0f = 18l.A0f();
                String strA0f2 = 18l.A0f();
                String strA0f3 = 18l.A0f();
                MQI mqi = new MQI();
                mqi.A00 = j;
                mqi.A0G = null;
                mqi.A0E = strA04;
                mqi.A0H = strA00;
                mqi.A0D = strA0f;
                mqi.A0A = strA0f2;
                mqi.A07 = strA0f3;
                mqi.A03 = mpf;
                mqi.A0K = r22;
                mqi.A02 = r20;
                mqi.A0L = true;
                mqi.A0F = strA03;
                mqi.A0P = z4;
                mqi.A0N = z5;
                mqi.A0O = zA1Y;
                mqi.A0B = str;
                mqi.A0M = true;
                mqi.A0Q = zA1Y2;
                mqi.A01 = r16;
                mqi.A06 = str2;
                mqi.A04 = boolValueOf;
                mqi.A0C = str3;
                mqi.A0S = false;
                mqi.A08 = null;
                mqi.A09 = null;
                mqi.A05 = null;
                mqi.A0I = null;
                mqi.A0J = null;
                mqi.A0R = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                N0X n0x = new N0X();
                n0x.A00 = fbUserSession;
                n0x.A01 = mqi;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                VoiceCardFragment voiceCardFragmentA00 = MUX.A00(this.A00, n0x, C6610NOh.A03(this, 166));
                this.A03 = voiceCardFragmentA00;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(voiceCardFragmentA00);
                L8I l8iA0R = L8I.A0R(this, null, 29);
                1Eu r2 = 1Eu.A00;
                1G9.A06(r2, l8iA0R, lifecycleScope);
                Fragment fragment2 = this.A03;
                if (fragment2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                L8I.A0S(this, r2, LifecycleOwnerKt.getLifecycleScope(fragment2), 31);
                Fragment fragment3 = this.A03;
                if (fragment3 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                L8I.A0S(this, r2, LifecycleOwnerKt.getLifecycleScope(fragment3), 33);
            } else {
                ((VoiceCardFragment) fragment).A0L(false);
            }
            08j r3 = HqC.A0E(this.A05);
            int i = A0a;
            Fragment fragment4 = this.A03;
            if (fragment4 == null) {
                throw 001.A0P();
            }
            r3.A0O(fragment4, i);
            r3.A09();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    public void Fyu(5M9 r6) {
        5M9 r1;
        int i;
        C1629L7w c1629L7wA03;
        FbUserSession fbUserSession;
        EnumC4093MBn enumC4093MBnA00;
        5M9 r3;
        Fragment fragment;
        Fragment fragment2;
        VoiceCardFragment voiceCardFragment;
        5M9 r2 = this.A0H;
        5M9 r4 = 5M9.A05;
        if (r2 != r4) {
            if (r2 != 5M9.A03) {
                r1 = 5M9.A04;
                if (r2 == r1 || r6 != 5M9.A02) {
                    if (r2 == 5M9.A02 || r6 != r1) {
                        0sS.A0E("BizAiAgentThreadViewManager", 002.A0J(r6, " to: ", 001.A0t(r2, "Invalid state transition from: ")));
                        return;
                    }
                    i = 20;
                }
            } else {
                r3 = 5M9.A02;
                if (r6 == r3) {
                    fragment = this.A03;
                    if ((fragment instanceof VoiceCardFragment) && (voiceCardFragment = (VoiceCardFragment) fragment) != null) {
                        VoiceCardFragment.A02(voiceCardFragment).A0B(6VF.A02);
                    }
                    this.A0H = r3;
                    A06(this, r3);
                    fragment2 = this.A03;
                    if (fragment2 != null) {
                        08j r0 = HqC.A0E(this.A05);
                        r0.A0K(fragment2);
                        r0.A09();
                    }
                    this.A03 = null;
                    return;
                }
                if (r6 == r4) {
                    r1 = 5M9.A04;
                    if (r2 == r1) {
                    }
                    if (r2 == 5M9.A02) {
                    }
                    0sS.A0E("BizAiAgentThreadViewManager", 002.A0J(r6, " to: ", 001.A0t(r2, "Invalid state transition from: ")));
                    return;
                }
                i = 19;
            }
            c1629L7wA03 = C1629L7w.A03(this, i);
            fbUserSession = this.A04;
            enumC4093MBnA00 = ((L87) 1DJ.A06(fbUserSession, 131408)).A00();
            if (enumC4093MBnA00 == EnumC4093MBn.NONE) {
                c1629L7wA03.invoke();
                return;
            } else {
                ((C5225Mk4) 19I.A0F(this.A0C)).A01(this.A00, fbUserSession, enumC4093MBnA00, c1629L7wA03);
                return;
            }
        }
        if (r6 == 5M9.A03) {
            A02();
            return;
        }
        if (r6 == 5M9.A04) {
            A05(this);
            return;
        }
        if (r6 != 5M9.A02) {
            if (r2 != 5M9.A03) {
                r1 = 5M9.A04;
                if (r2 == r1) {
                }
                if (r2 == 5M9.A02) {
                }
                0sS.A0E("BizAiAgentThreadViewManager", 002.A0J(r6, " to: ", 001.A0t(r2, "Invalid state transition from: ")));
                return;
            }
            r3 = 5M9.A02;
            if (r6 == r3) {
                fragment = this.A03;
                if (fragment instanceof VoiceCardFragment) {
                    VoiceCardFragment.A02(voiceCardFragment).A0B(6VF.A02);
                }
                this.A0H = r3;
                A06(this, r3);
                fragment2 = this.A03;
                if (fragment2 != null) {
                    08j r5 = HqC.A0E(this.A05);
                    r5.A0K(fragment2);
                    r5.A09();
                }
                this.A03 = null;
                return;
            }
            if (r6 == r4) {
                r1 = 5M9.A04;
                if (r2 == r1) {
                }
                if (r2 == 5M9.A02) {
                }
                0sS.A0E("BizAiAgentThreadViewManager", 002.A0J(r6, " to: ", 001.A0t(r2, "Invalid state transition from: ")));
                return;
            }
            i = 19;
            c1629L7wA03 = C1629L7w.A03(this, i);
            fbUserSession = this.A04;
            enumC4093MBnA00 = ((L87) 1DJ.A06(fbUserSession, 131408)).A00();
            if (enumC4093MBnA00 == EnumC4093MBn.NONE) {
                c1629L7wA03.invoke();
                return;
            } else {
                ((C5225Mk4) 19I.A0F(this.A0C)).A01(this.A00, fbUserSession, enumC4093MBnA00, c1629L7wA03);
                return;
            }
        }
        A07(this, false);
    }

    public boolean Fyw() {
        return this.A0U;
    }
}
