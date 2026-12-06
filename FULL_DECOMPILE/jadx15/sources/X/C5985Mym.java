package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5985Mym implements 5mW, 4G4 {
    public static final int A0l = View.generateViewId();
    public Context A00;
    public ViewGroup A01;
    public ViewGroup A02;
    public FrameLayout A03;
    public LinearLayout A04;
    public Fragment A05;
    public FbUserSession A06;
    public 38y A07;
    public 391 A08;
    public 19I A09;
    public 19I A0A;
    public 19I A0B;
    public 19I A0C;
    public 19I A0D;
    public 19I A0E;
    public 19I A0F;
    public 19I A0G;
    public 19I A0H;
    public C4332MLd A0I;
    public C2491Lcz A0J;
    public Mm4 A0K;
    public ThreadKey A0L;
    public InterfaceC6742NTk A0M;
    public 5M9 A0N;
    public Hnd A0O;
    public 78K A0P;
    public MailboxThreadSourceKey A0Q;
    public 5Os A0R;
    public M37 A0S;
    public 0V3 A0T;
    public 0V3 A0U;
    public 0V3 A0V;
    public 0V3 A0W;
    public 0V3 A0X;
    public Function0 A0Y;
    public CoroutineExceptionHandler A0Z;
    public 5Jf A0a;
    public 5Jf A0b;
    public 5Jf A0c;
    public 5Jf A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public FrameLayout A0h;
    public LithoView A0i;
    public Integer A0j;
    public boolean A0k;

    private final LifecycleOwner A00() {
        1oH r0;
        1s7 r1;
        1oH r2 = this.A07;
        return (!(r2 instanceof 1oH) || (r0 = r2) == null || (r1 = r0.visibilityLifecycle) == null) ? r2.getViewLifecycleOwner() : r1;
    }

    public static final C5249Mkb A01(C5985Mym c5985Mym) {
        return (C5249Mkb) c5985Mym.A0T.getValue();
    }

    public static final VoiceCardFragment A02(C5985Mym c5985Mym) {
        Fragment fragment = c5985Mym.A05;
        if (fragment instanceof VoiceCardFragment) {
            return (VoiceCardFragment) fragment;
        }
        return null;
    }

    private final void A03() {
        5Jf r0 = this.A0b;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0b = null;
        Mm4 mm4 = this.A0K;
        if (mm4 != null) {
            5Jf r1 = mm4.A0J;
            if (r1 != null) {
                r1.AUe((CancellationException) null);
            }
            mm4.A0J = null;
        }
        Fragment fragment = this.A05;
        if (fragment != null) {
            08j r2 = HqC.A0E(this.A07);
            r2.A0K(fragment);
            r2.A09();
        }
        this.A05 = null;
        ML4 ml4 = (ML4) 19I.A0F(this.A0D);
        02y r3 = ml4.A03;
        if (r3 != null) {
            long jA04 = 001.A04(r3.second);
            ThreadKey threadKeyA0F = ThreadKey.A0F(jA04);
            ((4vz) 19I.A0F(ml4.A02)).A00(threadKeyA0F, (7HF) null);
            MailboxFeature mailboxFeature = (MailboxFeature) 19I.A0F(ml4.A01);
            long jA13 = threadKeyA0F.A13();
            5He r4 = mailboxFeature.mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(r4);
            18m.A15(mailboxFutureImpl, r4, new HLo(3, jA13, jA04, mailboxFeature, mailboxFutureImpl), false);
            mailboxFutureImpl.A9g(C5801Mvl.A00);
        }
        ml4.A03 = null;
    }

    private final void A04() {
        VoiceCardFragment voiceCardFragment;
        VoiceCardFragment voiceCardFragmentA02 = A02(this);
        if (voiceCardFragmentA02 != null) {
            VoiceCardFragment.A02(voiceCardFragmentA02).A0B(6VF.A03);
        }
        this.A0N = 5M9.A03;
        this.A0O.AmZ(new AiVoiceSessionStatusUpdateEvent(false, false));
        A01(this).A08(false);
        A01(this).A0A(true);
        ((1wE) 19I.A0F(this.A0H)).A05(false);
        ((1wE) 19I.A0F(this.A0H)).A04(true);
        Fragment fragment = this.A05;
        if (!(fragment instanceof VoiceCardFragment) || (voiceCardFragment = (VoiceCardFragment) fragment) == null) {
            return;
        }
        voiceCardFragment.A0J();
    }

    public static final void A05(C2370Lat c2370Lat, C5985Mym c5985Mym) {
        Fuk fuk;
        C5338Mmi c5338Mmi;
        AbstractC4520MSx abstractC4520MSx;
        5M9 r0;
        if (!((1wE) 19I.A0F(c5985Mym.A0H)).A07()) {
            ((H86) c5985Mym.A0X.getValue()).A03.Fpa(QJa.A00);
        }
        5M9 r1 = c5985Mym.A0N;
        if (r1 == 5M9.A02) {
            r0 = 5M9.A04;
        } else {
            if (r1 != 5M9.A03) {
                if (r1 == 5M9.A04 || r1 == 5M9.A05) {
                    19I.A0F(c5985Mym.A0B);
                    if (1x5.A02(c5985Mym.A06)) {
                        VoiceCardFragment voiceCardFragmentA02 = A02(c5985Mym);
                        if (voiceCardFragmentA02 == null || (fuk = VoiceCardFragment.A02(voiceCardFragmentA02).A0e) == null || (c5338Mmi = (C5338Mmi) fuk.getValue()) == null || (abstractC4520MSx = c5338Mmi.A08) == null || AbstractC4947MeH.A01(abstractC4520MSx)) {
                            return;
                        }
                        Fragment fragment = c5985Mym.A05;
                        csz.A0t(fragment, "null cannot be cast to non-null type com.meta.metaai.voicecard.core.intf.VoiceCardContent");
                        ((VoiceCardFragment) fragment).A0L(false);
                        return;
                    }
                }
                0sS.A0E("AiBotThreadViewManagerV2", 002.A0N("AiVoiceComposerEntry button shown in wrong threadViewState: ", r1));
                return;
            }
            r0 = 5M9.A05;
        }
        A06(c2370Lat, c5985Mym, r0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    /* JADX WARN: Code duplicated, block: B:16:0x001e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    public static final void A06(C2370Lat c2370Lat, C5985Mym c5985Mym, 5M9 r6) {
        5M9 r1;
        Function0 function0A03;
        Function0 function0;
        EnumC4093MBn enumC4093MBnA00;
        5M9 r3;
        Fragment fragment;
        VoiceCardFragment voiceCardFragment;
        5M9 r2 = c5985Mym.A0N;
        5M9 r4 = 5M9.A05;
        if (r2 != r4) {
            if (r2 != 5M9.A03) {
                r1 = 5M9.A04;
                if (r2 == r1 || r6 != 5M9.A02) {
                    if (r2 == 5M9.A02 || r6 != r1) {
                        if (r2 != r6) {
                            0sS.A0E("AiBotThreadViewManagerV2", 002.A0J(r6, " to: ", 001.A0t(r2, "Invalid state transition from: ")));
                            return;
                        }
                        return;
                    }
                    function0A03 = C6569NMr.A03(c2370Lat, c5985Mym, 45);
                }
            } else {
                r3 = 5M9.A02;
                if (r6 == r3) {
                    fragment = c5985Mym.A05;
                    if ((fragment instanceof VoiceCardFragment) && (voiceCardFragment = (VoiceCardFragment) fragment) != null) {
                        VoiceCardFragment.A02(voiceCardFragment).A0B(6VF.A02);
                    }
                    c5985Mym.A0N = r3;
                    A01(c5985Mym).A0A(false);
                    A01(c5985Mym).A09(false);
                    A0E(c5985Mym, r3);
                    c5985Mym.A03();
                    return;
                }
                if (r6 == r4) {
                    r1 = 5M9.A04;
                    if (r2 == r1) {
                    }
                    if (r2 == 5M9.A02) {
                    }
                    if (r2 != r6) {
                        0sS.A0E("AiBotThreadViewManagerV2", 002.A0J(r6, " to: ", 001.A0t(r2, "Invalid state transition from: ")));
                        return;
                    }
                    return;
                }
                function0A03 = C1629L7w.A03(c5985Mym, 17);
            }
            function0 = function0A03;
            enumC4093MBnA00 = ((L87) 19I.A0F(c5985Mym.A0F)).A00();
            if (enumC4093MBnA00 == EnumC4093MBn.NONE) {
                function0.invoke();
                return;
            } else {
                ((C5225Mk4) 19I.A0F(c5985Mym.A0G)).A01(c5985Mym.A00, c5985Mym.A06, enumC4093MBnA00, function0);
                return;
            }
        }
        if (r6 == 5M9.A03) {
            c5985Mym.A04();
            return;
        }
        if (r6 == 5M9.A04) {
            A0D(c5985Mym);
            return;
        }
        if (r6 != 5M9.A02) {
            if (r2 != 5M9.A03) {
                r1 = 5M9.A04;
                if (r2 == r1) {
                }
                if (r2 == 5M9.A02) {
                }
                if (r2 != r6) {
                    0sS.A0E("AiBotThreadViewManagerV2", 002.A0J(r6, " to: ", 001.A0t(r2, "Invalid state transition from: ")));
                    return;
                }
                return;
            }
            r3 = 5M9.A02;
            if (r6 == r3) {
                fragment = c5985Mym.A05;
                if (fragment instanceof VoiceCardFragment) {
                    VoiceCardFragment.A02(voiceCardFragment).A0B(6VF.A02);
                }
                c5985Mym.A0N = r3;
                A01(c5985Mym).A0A(false);
                A01(c5985Mym).A09(false);
                A0E(c5985Mym, r3);
                c5985Mym.A03();
                return;
            }
            if (r6 == r4) {
                r1 = 5M9.A04;
                if (r2 == r1) {
                }
                if (r2 == 5M9.A02) {
                }
                if (r2 != r6) {
                    0sS.A0E("AiBotThreadViewManagerV2", 002.A0J(r6, " to: ", 001.A0t(r2, "Invalid state transition from: ")));
                    return;
                }
                return;
            }
            function0A03 = C1629L7w.A03(c5985Mym, 17);
            function0 = function0A03;
            enumC4093MBnA00 = ((L87) 19I.A0F(c5985Mym.A0F)).A00();
            if (enumC4093MBnA00 == EnumC4093MBn.NONE) {
                function0.invoke();
                return;
            } else {
                ((C5225Mk4) 19I.A0F(c5985Mym.A0G)).A01(c5985Mym.A00, c5985Mym.A06, enumC4093MBnA00, function0);
                return;
            }
        }
        A0F(c5985Mym, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:54:0x0174  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x023d  */
    public static final void A07(C2370Lat c2370Lat, C5985Mym c5985Mym, boolean z) {
        boolean z2;
        Fuk fuk;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        String str2;
        Fragment fragment = c5985Mym.A05;
        if (fragment == null || !fragment.isAdded()) {
            ViewGroup viewGroup = c5985Mym.A02;
            if (!(viewGroup instanceof FrameLayout) || viewGroup == null) {
                return;
            }
            if (!((1wE) 19I.A0F(c5985Mym.A0H)).A07()) {
                ((H86) c5985Mym.A0X.getValue()).A03.Fpa(QJa.A00);
            }
            Fragment fragment2 = c5985Mym.A05;
            if (fragment2 == null) {
                C2491Lcz c2491Lcz = c5985Mym.A0J;
                7HF r1 = c2491Lcz.A00;
                if (z && (r1 == 7HF.A1G || r1 == 7HF.A1F)) {
                    z2 = ((1wE) 19I.A0F(c5985Mym.A0H)).A07();
                }
                5M9 r0 = c2491Lcz.A01;
                boolean z6 = true;
                csz.A0q(r0, 1);
                if (!z || (!r0.A02() && !z2)) {
                    z6 = false;
                }
                if (c5985Mym.A05 != null) {
                    0sS.A0E("AiBotThreadViewManagerV2", "Voice fragment already exists");
                } else {
                    5Jf r2 = c5985Mym.A0a;
                    if (r2 != null) {
                        r2.AUe((CancellationException) null);
                    }
                    c5985Mym.A0a = null;
                    5Jf r3 = c5985Mym.A0b;
                    if (r3 != null) {
                        r3.AUe((CancellationException) null);
                    }
                    c5985Mym.A0b = null;
                    c5985Mym.A0I = null;
                    AbstractC1602L6v.A1H(c5985Mym.A0A);
                    ((1wE) 19I.A0F(c5985Mym.A0H)).A04(false);
                    if (((1x5) 19I.A0F(c5985Mym.A0B)).A05(c5985Mym.A06)) {
                        Mm4 mm4 = c5985Mym.A0K;
                        if (mm4 == null) {
                            Context context = c5985Mym.A00;
                            FbUserSession fbUserSession = c5985Mym.A06;
                            MailboxThreadSourceKey mailboxThreadSourceKey = c5985Mym.A0Q;
                            C2491Lcz c2491Lcz2 = c5985Mym.A0J;
                            ThreadThemeInfo threadThemeInfo = c2491Lcz2.A02;
                            boolean z7 = c2491Lcz2.A0C;
                            boolean z8 = c2491Lcz2.A0G;
                            CoroutineExceptionHandler coroutineExceptionHandler = c5985Mym.A0Z;
                            1cg r4 = Mm4.A0P;
                            csz.A0q(context, 0);
                            csz.A0o(fbUserSession);
                            csz.A0q(mailboxThreadSourceKey, 2);
                            csz.A0j(coroutineExceptionHandler);
                            mm4 = new Mm4();
                            mm4.A02 = context;
                            mm4.A06 = fbUserSession;
                            mm4.A0C = mailboxThreadSourceKey;
                            mm4.A0D = threadThemeInfo;
                            mm4.A0M = z7;
                            mm4.A0N = z8;
                            mm4.A0I = coroutineExceptionHandler;
                            3Bf r5 = 3Bd.A00((Object) null);
                            mm4.A0K = r5;
                            mm4.A0L = r5;
                            mm4.A0B = mailboxThreadSourceKey.A00;
                            mm4.A0O = new int[2];
                            mm4.A03 = new ViewOnLayoutChangeListenerC5448Mq3(mm4, 0);
                            mm4.A08 = 19H.A00(131081);
                            mm4.A09 = 19H.A00(99193);
                            mm4.A07 = Fv4.A0G();
                            Integer num = 0Rv.A0C;
                            mm4.A0H = C1629L7w.A02(num, mm4, 22);
                            mm4.A0G = C1629L7w.A02(num, mm4, 21);
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c5985Mym.A0K = mm4;
                            mm4.A04(c5985Mym.A03, c5985Mym.A01);
                        }
                        fuk = mm4.A0L;
                    } else {
                        fuk = null;
                    }
                    19I.A0F(c5985Mym.A0B);
                    if (1x5.A02(c5985Mym.A06) && ((1x5) 19I.A0F(c5985Mym.A0B)).A05(c5985Mym.A06)) {
                        19I.A0F(c5985Mym.A0B);
                        z3 = 18k.A1Y(18l.A0N(c5985Mym.A06, 0), 36321808277849408L);
                    }
                    Mm4 mm5 = c5985Mym.A0K;
                    if (mm5 != null) {
                        LifecycleOwner viewLifecycleOwner = c5985Mym.A07.getViewLifecycleOwner();
                        if (mm5.A0K.getValue() == null) {
                            mm5.A05(Mm4.A01(mm5, null));
                        }
                        5Jf r6 = mm5.A0J;
                        if (r6 == null || !r6.Dta()) {
                            mm5.A0J = 1G9.A04(mm5.A0I, new NIB(viewLifecycleOwner, mm5, (5Bx) null, 36), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
                        }
                    }
                    C2491Lcz c2491Lcz3 = c5985Mym.A0J;
                    String strA03 = c2491Lcz3.A09;
                    String strA04 = strA03;
                    if (strA03 == null) {
                        7HF r7 = c2491Lcz3.A00;
                        strA04 = null;
                        if (r7 != null) {
                            strA04 = 6jj.A03(r7);
                            csz.A0n(strA04);
                            if (!strA04.startsWith("meta_ai_")) {
                                strA04 = 0SF.A0b("meta_ai_", strA04);
                            }
                        }
                    }
                    7HF r13 = c2491Lcz3.A00;
                    if (strA03 == null) {
                        strA03 = r13 == null ? null : 6jj.A03(r13);
                    }
                    FbUserSession fbUserSession2 = c5985Mym.A06;
                    long j = c5985Mym.A0L.A02;
                    String str3 = c2491Lcz3.A07;
                    if (strA04 == null) {
                        strA04 = "";
                    }
                    String strA00 = c2491Lcz3.A08;
                    if (strA00 == null) {
                        strA00 = 5ly.A00(19I.A0F(c5985Mym.A0A));
                    }
                    String strA0f = c2491Lcz3.A06;
                    if (strA0f == null) {
                        strA0f = 18l.A0f();
                    }
                    H7c h7c = (H7c) c5985Mym.A0U.getValue();
                    3Bf r25 = h7c != null ? h7c.A00 : Dhg.A11(ANR.A0i());
                    if (c2491Lcz3.A0B) {
                        z4 = c2491Lcz3.A0A ? false : true;
                    }
                    M9I m9i = M9I.A00;
                    MGY mgy = MGY.A1b;
                    MPF mpf = new MPF();
                    mpf.A03 = z4;
                    mpf.A00 = m9i;
                    mpf.A01 = mgy;
                    mpf.A02 = z3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    6VF r23 = c5985Mym.A0N.A00();
                    19I.A0F(c5985Mym.A0B);
                    if (!18k.A1Y(18k.A0Z(fbUserSession2), 36321808278177093L)) {
                        19I.A0F(c5985Mym.A0B);
                        z5 = 1x5.A03(fbUserSession2);
                    }
                    19I.A0F(c5985Mym.A0B);
                    boolean z9 = 18k.A1Y(1B2.A09(), 36318707312179017L) || 18k.A1Y(1B2.A06(), 72340701102676790L);
                    19I.A0F(c5985Mym.A0B);
                    boolean zA1Y = 18k.A1Y(1B2.A06(), 72341169253785697L);
                    String str4 = c2491Lcz3.A05;
                    19I.A0F(c5985Mym.A0B);
                    boolean zA1Y2 = 18k.A1Y(1B2.A06(), 72340701104184130L);
                    7HZ r18 = 6jj.A00(r13);
                    19I.A0F(c5985Mym.A0B);
                    boolean z10 = c2491Lcz3.A0E;
                    if (c2370Lat != null) {
                        str = c2370Lat.A01;
                        str2 = c2370Lat.A00;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    boolean z11 = c2491Lcz3.A0D;
                    Fuk fuk2 = ((H86) c5985Mym.A0X.getValue()).A04;
                    Boolean boolValueOf = Boolean.valueOf(z6);
                    Boolean boolValueOf2 = Boolean.valueOf(z11);
                    String strA0f2 = 18l.A0f();
                    String strA0f3 = 18l.A0f();
                    csz.A0h(strA0f);
                    MQI mqi = new MQI();
                    mqi.A00 = j;
                    mqi.A0G = str3;
                    mqi.A0E = strA04;
                    mqi.A0H = strA00;
                    mqi.A0D = strA0f;
                    mqi.A0A = strA0f2;
                    mqi.A07 = strA0f3;
                    mqi.A03 = mpf;
                    mqi.A0K = r25;
                    mqi.A02 = r23;
                    mqi.A0L = true;
                    mqi.A0F = strA03;
                    mqi.A0P = z5;
                    mqi.A0N = z9;
                    mqi.A0O = zA1Y;
                    mqi.A0B = str4;
                    mqi.A0M = true;
                    mqi.A0Q = zA1Y2;
                    mqi.A01 = r18;
                    mqi.A06 = null;
                    mqi.A04 = boolValueOf;
                    mqi.A0C = null;
                    mqi.A0S = z10;
                    mqi.A08 = str;
                    mqi.A09 = str2;
                    mqi.A05 = boolValueOf2;
                    mqi.A0I = fuk2;
                    mqi.A0J = fuk;
                    mqi.A0R = z2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    N0X n0x = new N0X();
                    n0x.A00 = fbUserSession2;
                    n0x.A01 = mqi;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    VoiceCardFragment voiceCardFragmentA00 = MUX.A00(c5985Mym.A00, n0x, C6610NOh.A03(c5985Mym, 162));
                    c5985Mym.A05 = voiceCardFragmentA00;
                    LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(voiceCardFragmentA00);
                    L8I l8iA0R = L8I.A0R(c5985Mym, null, 20);
                    1Eu r8 = 1Eu.A00;
                    1G9.A06(r8, l8iA0R, lifecycleScope);
                    Fragment fragment3 = c5985Mym.A05;
                    if (fragment3 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    L8I.A0S(c5985Mym, r8, LifecycleOwnerKt.getLifecycleScope(fragment3), 22);
                    Fragment fragment4 = c5985Mym.A05;
                    if (fragment4 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    1G9.A06(r8, new NHW(c5985Mym, null, 3, z3), LifecycleOwnerKt.getLifecycleScope(fragment4));
                    Fragment fragment5 = c5985Mym.A05;
                    if (fragment5 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    L8I.A0S(c5985Mym, c5985Mym.A0Z, LifecycleOwnerKt.getLifecycleScope(fragment5), 23);
                    Fragment fragment6 = c5985Mym.A05;
                    if (fragment6 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    L8I.A0S(c5985Mym, r8, LifecycleOwnerKt.getLifecycleScope(fragment6), 25);
                    5Jf r9 = c5985Mym.A0b;
                    if (r9 != null) {
                        r9.AUe((CancellationException) null);
                    }
                    c5985Mym.A0b = null;
                    c5985Mym.A0b = 1G9.A04(r8, NIB.A02(c5985Mym, null, 29), LifecycleOwnerKt.getLifecycleScope(c5985Mym.A00()));
                }
            } else {
                ((VoiceCardFragment) fragment2).A0L(false);
            }
            08j r10 = HqC.A0E(c5985Mym.A07);
            int i = A0l;
            Fragment fragment7 = c5985Mym.A05;
            if (fragment7 == null) {
                throw 001.A0P();
            }
            r10.A0O(fragment7, i);
            r10.A09();
        }
    }

    public static final void A08(C4332MLd c4332MLd, C5985Mym c5985Mym, C2549LeX c2549LeX) {
        Integer num;
        FrameLayout frameLayout = c5985Mym.A03;
        if (frameLayout != null) {
            C6569NMr c6569NMrA03 = C6569NMr.A03(c5985Mym.A00(), c5985Mym, 44);
            if (001.A1V(c6569NMrA03.invoke())) {
                Context context = c5985Mym.A00;
                FbUserSession fbUserSession = c5985Mym.A06;
                String str = c4332MLd.A03;
                long size = c4332MLd.A04.size();
                C1629L7w c1629L7wA03 = C1629L7w.A03(c5985Mym, 16);
                csz.A0n(context);
                csz.A0f(fbUserSession);
                csz.A0i(c2549LeX);
                if (str == null || QJX.A19(str) || c2549LeX.A02 || (num = c2549LeX.A00) == null) {
                    return;
                }
                int iIntValue = num.intValue();
                if ((iIntValue == 1 || iIntValue == 37 || iIntValue == 40) && size >= 2 && frameLayout.isAttachedToWindow()) {
                    frameLayout.post(new RunnableC6348NBx(context, frameLayout, fbUserSession, str, c6569NMrA03, c1629L7wA03));
                }
            }
        }
    }

    public static final void A09(C5985Mym c5985Mym) {
        LinearLayout linearLayout;
        5M9 r1 = c5985Mym.A0N;
        c5985Mym.A0k = false;
        if (r1.A02()) {
            A0F(c5985Mym, 001.A1W(r1, 5M9.A05));
        } else {
            if (!r1.A01() || (linearLayout = c5985Mym.A04) == null) {
                return;
            }
            linearLayout.post(new N8F(c5985Mym));
        }
    }

    public static final void A0A(C5985Mym c5985Mym) {
        5zE r2 = AbstractC1602L6v.A0r(c5985Mym);
        FbUserSession fbUserSession = c5985Mym.A06;
        ThreadKey threadKey = c5985Mym.A0L;
        C2491Lcz c2491Lcz = c5985Mym.A0J;
        7HZ r3 = C2491Lcz.A00(c2491Lcz);
        int i = !c2491Lcz.A0B ? 1 : 0;
        VoiceCardFragment voiceCardFragmentA02 = A02(c5985Mym);
        r2.A0W(r3, fbUserSession, threadKey, voiceCardFragmentA02 != null ? VoiceCardFragment.A02(voiceCardFragmentA02).A0I : null, c2491Lcz.A08, i, AbstractC1604L6x.A1Z(c5985Mym.A00));
    }

    public static final void A0B(C5985Mym c5985Mym) {
        String str;
        C4332MLd c4332MLd;
        VoiceCardFragment voiceCardFragmentA02 = A02(c5985Mym);
        if (voiceCardFragmentA02 == null || (str = VoiceCardFragment.A02(voiceCardFragmentA02).A0I) == null || (c4332MLd = c5985Mym.A0I) == null || !str.equals(c4332MLd.A02) || !c4332MLd.A06 || c4332MLd.A05) {
            return;
        }
        5Jf r0 = c5985Mym.A0a;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        c5985Mym.A0a = null;
        c5985Mym.A0a = 1G9.A05(new NIB(c4332MLd, c5985Mym, (5Bx) null, 28), LifecycleOwnerKt.getLifecycleScope(c5985Mym.A00()));
    }

    public static final void A0C(C5985Mym c5985Mym) {
        c5985Mym.A0N = 5M9.A05;
        c5985Mym.A0O.AmZ(new AiVoiceSessionStatusUpdateEvent(true, false));
        C5249Mkb.A00(c5985Mym, true);
        ((1wE) 19I.A0F(c5985Mym.A0H)).A05(true);
        VoiceCardFragment voiceCardFragmentA02 = A02(c5985Mym);
        if (voiceCardFragmentA02 != null) {
            voiceCardFragmentA02.A0K();
        }
    }

    public static final void A0D(C5985Mym c5985Mym) {
        LinearLayout linearLayout = c5985Mym.A04;
        if (linearLayout != null) {
            linearLayout.post(new N8E(c5985Mym));
        }
        5M9 r4 = 5M9.A04;
        A0E(c5985Mym, r4);
        c5985Mym.A0O.AmZ(new AiVoiceSessionStatusUpdateEvent(true, false));
        Fragment fragment = c5985Mym.A05;
        AbstractC1603L6w.A0v(fragment instanceof VoiceCardFragment ? 1 : 0, fragment);
        c5985Mym.A0N = r4;
        AbstractC1602L6v.A1H(c5985Mym.A0A);
        A0A(c5985Mym);
    }

    public static final void A0E(C5985Mym c5985Mym, 5M9 r6) {
        Mm4 mm4;
        ViewGroup viewGroup;
        if (r6.A02() && (mm4 = c5985Mym.A0K) != null && (viewGroup = mm4.A04) != null) {
            Mm4.A03(viewGroup, mm4);
        }
        LinearLayout linearLayout = c5985Mym.A04;
        if (linearLayout != null) {
            linearLayout.removeView(c5985Mym.A02);
            linearLayout.removeView(c5985Mym.A01);
            linearLayout.removeView(c5985Mym.A0h);
            int iOrdinal = r6.ordinal();
            if (iOrdinal == 1 || iOrdinal == 0) {
                ViewGroup viewGroup2 = c5985Mym.A02;
                if (viewGroup2 != null) {
                    linearLayout.addView(viewGroup2, 0);
                }
                LithoView lithoView = c5985Mym.A0i;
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
                ViewGroup viewGroup3 = c5985Mym.A01;
                if (viewGroup3 != null) {
                    linearLayout.addView(viewGroup3, 0);
                }
                FrameLayout frameLayout = c5985Mym.A0h;
                if (frameLayout != null) {
                    linearLayout.addView(frameLayout, 1);
                }
                AbstractC1604L6x.A0q(c5985Mym.A0i, linearLayout);
                c5985Mym.A0Y.invoke();
                return;
            }
            ViewGroup viewGroup4 = c5985Mym.A02;
            if (viewGroup4 != null) {
                linearLayout.addView(viewGroup4, 0);
            }
            19I.A0F(c5985Mym.A0B);
            if (!1x5.A02(c5985Mym.A06) || ((1x5) 19I.A0F(c5985Mym.A0B)).A05(c5985Mym.A06)) {
                linearLayout.removeView(c5985Mym.A0i);
            } else {
                AbstractC1604L6x.A0q(c5985Mym.A0i, linearLayout);
                c5985Mym.A0O.AmZ(ClearMessageReplySummaryEvent.A03);
            }
        }
    }

    public static final void A0F(C5985Mym c5985Mym, boolean z) {
        LinearLayout linearLayout;
        VoiceCardFragment voiceCardFragment;
        5M9 r4 = 5M9.A02;
        c5985Mym.A0N = r4;
        c5985Mym.A0O.AmZ(new AiVoiceSessionStatusUpdateEvent(false, false));
        C5249Mkb.A00(c5985Mym, false);
        A01(c5985Mym).A09(false);
        InterfaceC6742NTk interfaceC6742NTk = c5985Mym.A0M;
        if (interfaceC6742NTk != null) {
            interfaceC6742NTk.Ao5();
        }
        A0E(c5985Mym, r4);
        ((1wE) 19I.A0F(c5985Mym.A0H)).A04(true);
        Fragment fragment = c5985Mym.A05;
        if ((fragment instanceof VoiceCardFragment) && (voiceCardFragment = (VoiceCardFragment) fragment) != null) {
            voiceCardFragment.A0J();
        }
        Dhi.A1G(false, ((3Da) ((1wE) 19I.A0F(c5985Mym.A0H))).A05);
        ((1wE) 19I.A0F(c5985Mym.A0H)).A05(false);
        c5985Mym.A03();
        if (z && (linearLayout = c5985Mym.A04) != null) {
            linearLayout.post(new N8F(c5985Mym));
        }
        if (!c5985Mym.A0J.A0B || interfaceC6742NTk == null) {
            return;
        }
        interfaceC6742NTk.Fkg(1.0f);
    }

    public void AAJ(5M9 r3) {
        LinearLayout linearLayout;
        if (r3.A02()) {
            5M9 r1 = this.A0N;
            if (!r1.A02()) {
                0sS.A0E("AiBotThreadViewManagerV2", "Voice state attached before creation");
                return;
            }
            A0E(this, r1);
            if (r1 == 5M9.A04 || (linearLayout = this.A04) == null) {
                return;
            }
            linearLayout.post(new N8F(this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    public void Aei(5M9 r14, float f) {
        boolean z;
        InterfaceC6742NTk interfaceC6742NTk;
        5M9 r1;
        if (r14.A02()) {
            boolean z2 = !this.A0e;
            this.A0e = true;
            C2491Lcz c2491Lcz = this.A0J;
            5M9 r5 = c2491Lcz.A01;
            7HF r4 = c2491Lcz.A00;
            csz.A0f(r5);
            if (z2 && (r14 == (r1 = 5M9.A04) || ((r14 == 5M9.A05 && r5 == r1 && r4 == 7HF.A1F && ((1wE) 19I.A0F(this.A0H)).A07()) || (r4 == 7HF.A1G && ((1wE) 19I.A0F(this.A0H)).A07())))) {
                r14 = r1;
            }
            A01(this).A01 = ((5BD) 1DJ.A06(this.A06, 98581)).A00(this.A0L).A01;
            boolean zA02 = r14.A02();
            A01(this).A08(zA02);
            C5249Mkb c5249MkbA01 = A01(this);
            if (!zA02) {
                z = r14.A01();
            }
            c5249MkbA01.A0A(z);
            ((1wE) 19I.A0F(this.A0H)).A05(zA02);
            this.A0N = r14;
            LifecycleOwner lifecycleOwnerA00 = A00();
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerA00);
            NIB nib = new NIB(lifecycleOwnerA00, this, (5Bx) null, 25);
            1Eu r6 = 1Eu.A00;
            this.A0d = 1G9.A04(r6, nib, lifecycleScope);
            this.A0c = 1G9.A04(r6, new NIB(lifecycleOwnerA00, this, (5Bx) null, 27), LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerA00));
            if (this.A0J.A0B && r14 == 5M9.A04 && (interfaceC6742NTk = this.A0M) != null) {
                interfaceC6742NTk.Fkg(0.03f);
                interfaceC6742NTk.A7Q(this.A0S);
                interfaceC6742NTk.FeI(C6610NOh.A03(this, 164));
            }
            FrameLayout frameLayout = new FrameLayout(this.A00);
            frameLayout.setId(A0l);
            AbstractC1601L6u.A1J(frameLayout, -1, 0);
            this.A02 = frameLayout;
            this.A0j = Integer.valueOf(f == 100.0f ? 3 : 4);
            frameLayout.setKeepScreenOn(true);
            FrameLayout frameLayout2 = this.A03;
            if (frameLayout2 != null) {
                MK4 mk4 = new MK4();
                mk4.A00 = frameLayout2;
                mk4.A01 = new L8A(mk4, 3);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                38y r8 = this.A07;
                MailboxThreadSourceKey mailboxThreadSourceKey = this.A0Q;
                MetaAiRepository metaAiRepository = (MetaAiRepository) 19I.A0F(this.A0E);
                18m.A1A(r8, mailboxThreadSourceKey, metaAiRepository);
                1G9.A07(new NI8((View) null, (Fragment) r8, mk4, metaAiRepository, mailboxThreadSourceKey, (5Bx) null), LifecycleOwnerKt.getLifecycleScope(r8));
            }
        }
    }

    public void Ah1() {
        5Jf r0 = this.A0a;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0a = null;
        5Jf r1 = this.A0b;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        this.A0b = null;
        this.A0I = null;
        ViewGroup viewGroup = this.A02;
        if (viewGroup != null) {
            viewGroup.setKeepScreenOn(false);
        }
        Mm4 mm4 = this.A0K;
        if (mm4 != null) {
            5Jf r2 = mm4.A0J;
            if (r2 != null) {
                r2.AUe((CancellationException) null);
            }
            mm4.A0J = null;
            ViewGroup viewGroup2 = mm4.A05;
            if (viewGroup2 != null) {
                viewGroup2.removeOnLayoutChangeListener(mm4.A03);
            }
            ViewGroup viewGroup3 = mm4.A04;
            if (viewGroup3 != null) {
                viewGroup3.removeOnLayoutChangeListener(mm4.A03);
            }
            mm4.A05 = null;
            mm4.A04 = null;
            mm4.A0A = null;
            mm4.A0E = null;
            mm4.A0F = null;
            mm4.A00 = 0;
            mm4.A01 = 0;
            mm4.A0K.Fpa((Object) null);
        }
        this.A0K = null;
        this.A03 = null;
        this.A04 = null;
        this.A01 = null;
        this.A0i = null;
        this.A0h = null;
        this.A05 = null;
        this.A02 = null;
        InterfaceC6742NTk interfaceC6742NTk = this.A0M;
        if (interfaceC6742NTk != null) {
            interfaceC6742NTk.FUQ(this.A0S);
        }
        C5249Mkb.A00(this, false);
        A01(this).A09(false);
        A01(this).A05(false);
        A01(this).A04(null);
        ((1wE) 19I.A0F(this.A0H)).A05(false);
        19I.A0F(this.A0B);
        if ((!1x5.A03(this.A06)) || this.A0J.A0B) {
            this.A0N = 5M9.A02;
        }
        5Jf r3 = this.A0d;
        if (r3 != null) {
            r3.AUe((CancellationException) null);
        }
        this.A0d = null;
        5Jf r4 = this.A0c;
        if (r4 != null) {
            r4.AUe((CancellationException) null);
        }
        this.A0c = null;
    }

    public void An2(String str, String str2) {
        C2370Lat c2370Lat;
        37n r0;
        if (str != null) {
            c2370Lat = new C2370Lat();
            c2370Lat.A01 = str;
            c2370Lat.A00 = str2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c2370Lat = null;
        }
        37n r4 = 4IE.A00();
        if (r4 != null) {
            if (((1wE) 19I.A0F(this.A0H)).A0D()) {
                AbstractC5182MiR.A00(this.A00, C6571NMt.A02(this.A07.getViewLifecycleOwner(), c2370Lat, this, 23));
                return;
            } else if (!((1wE) 19I.A0F(this.A0H)).A0C() && (((r0 = 4IE.A00()) == null || csz.areEqual(((4IG) r0.getState()).A00(MSM.class), C3882M1p.A00)) && AbstractC4919Mdo.A01())) {
                AbstractC5182MiR.A01(this.A00, L7M.A00(c2370Lat, this, r4, this.A07.getViewLifecycleOwner(), 11));
                return;
            }
        }
        A05(c2370Lat, this);
    }

    public 5M9 DHW() {
        return this.A0N;
    }

    public boolean E7c() {
        Integer num = this.A0j;
        return num != null && num.intValue() == 4;
    }

    public void EOc() {
        5zE r3 = AbstractC1602L6v.A0r(this);
        FbUserSession fbUserSession = this.A06;
        ThreadKey threadKey = this.A0L;
        C2491Lcz c2491Lcz = this.A0J;
        7HZ r4 = C2491Lcz.A00(c2491Lcz);
        int i = !c2491Lcz.A0B ? 1 : 0;
        boolean z = this.A0f;
        String str = c2491Lcz.A08;
        37n r0 = 4IE.A00();
        String str2 = r0 != null ? r0.A03 : null;
        csz.A0n(fbUserSession);
        r3.A0Z(r4, fbUserSession, threadKey, z ? "unmute_output_icon" : "mute_output_icon", str, str2, i);
        VoiceCardFragment voiceCardFragmentA02 = A02(this);
        if (voiceCardFragmentA02 != null) {
            LDY.A08(VoiceCardFragment.A02(voiceCardFragmentA02), this.A0f);
        }
        this.A0V.getValue();
        ViewGroup viewGroup = this.A02;
        if (viewGroup != null) {
            viewGroup.performHapticFeedback(1);
        }
    }

    public void Epm() {
        int i = this.A0N.A02() ? 36 : 24;
        5zE r1 = AbstractC1602L6v.A0r(this);
        FbUserSession fbUserSession = this.A06;
        ThreadKey threadKey = this.A0L;
        C2491Lcz c2491Lcz = this.A0J;
        7HZ r2 = C2491Lcz.A00(c2491Lcz);
        String str = c2491Lcz.A08;
        37n r0 = 4IE.A00();
        r1.A0X(r2, fbUserSession, threadKey, str, r0 != null ? r0.A03 : null, i, AbstractC1604L6x.A1Z(this.A00), false);
    }

    public void Epn() {
        int i = this.A0N.A02() ? 36 : 24;
        5zE r1 = AbstractC1602L6v.A0r(this);
        FbUserSession fbUserSession = this.A06;
        ThreadKey threadKey = this.A0L;
        C2491Lcz c2491Lcz = this.A0J;
        7HZ r2 = C2491Lcz.A00(c2491Lcz);
        String str = c2491Lcz.A08;
        37n r0 = 4IE.A00();
        r1.A0X(r2, fbUserSession, threadKey, str, r0 != null ? r0.A03 : null, i, AbstractC1604L6x.A1Z(this.A00), true);
    }

    public void Eps(boolean z) {
        VoiceCardFragment voiceCardFragmentA02 = A02(this);
        if (voiceCardFragmentA02 != null) {
            VoiceCardFragment.A02(voiceCardFragmentA02).A0D(!z);
        }
        this.A0V.getValue();
        ViewGroup viewGroup = this.A02;
        if (viewGroup != null) {
            viewGroup.performHapticFeedback(1);
        }
    }

    public void FBR() {
        ((5ly) 19I.A0F(this.A0A)).A03();
        5M9 r2 = this.A0N;
        if (r2.A02()) {
            VoiceCardFragment voiceCardFragmentA02 = A02(this);
            19I.A0F(this.A0B);
            boolean zA0N = !1x5.A03(this.A06);
            if (voiceCardFragmentA02 != null) {
                zA0N = voiceCardFragmentA02.A0N(zA0N);
            }
            if (r2 == 5M9.A04 && zA0N) {
                A0F(this, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    public void FBX() {
        boolean zA0F;
        boolean z;
        boolean z2;
        5M9 r4 = this.A0N;
        if (r4.A02()) {
            boolean zA0K = ((1PK) 19I.A0F(this.A0C)).A0K();
            if (zA0K) {
                19I.A0F(this.A0B);
                zA0F = !1x5.A03(this.A06);
            } else {
                zA0F = ((1wE) 19I.A0F(this.A0H)).A0F(true);
            }
            VoiceCardFragment voiceCardFragmentA02 = A02(this);
            if (voiceCardFragmentA02 != null && voiceCardFragmentA02.A0M(zA0F)) {
                z = true;
                z2 = true;
                if (!zA0K) {
                }
                this.A0k = z2;
                if (z) {
                    ((1wE) 19I.A0F(this.A0H)).A04(true);
                    if (r4 == 5M9.A05) {
                        A04();
                    }
                }
                ((1wE) 19I.A0F(this.A0H)).A05(false);
            }
            z = false;
            z2 = false;
            this.A0k = z2;
            if (z) {
                ((1wE) 19I.A0F(this.A0H)).A04(true);
                if (r4 == 5M9.A05) {
                    A04();
                }
            }
            ((1wE) 19I.A0F(this.A0H)).A05(false);
        }
    }

    public void FC6() {
        Fuk fuk;
        C5338Mmi c5338Mmi;
        VoiceCardFragment voiceCardFragmentA02 = A02(this);
        AbstractC4520MSx abstractC4520MSx = (voiceCardFragmentA02 == null || (fuk = VoiceCardFragment.A02(voiceCardFragmentA02).A0e) == null || (c5338Mmi = (C5338Mmi) fuk.getValue()) == null) ? null : c5338Mmi.A08;
        VoiceCardFragment voiceCardFragmentA03 = A02(this);
        if (voiceCardFragmentA03 != null && voiceCardFragmentA03.A04 && this.A0k) {
            voiceCardFragmentA03.A0L(true);
            if (this.A0N == 5M9.A03) {
                A0C(this);
            }
        } else if (this.A0N == 5M9.A04 && (abstractC4520MSx instanceof C3914M4e) && !((C3914M4e) abstractC4520MSx).A00 && !((1wE) 19I.A0F(this.A0H)).A07()) {
            A0F(this, false);
            return;
        }
        if (this.A0N.A02()) {
            ((1wE) 19I.A0F(this.A0H)).A05(true);
        } else if (this.A0J.A0F && ((1wE) 19I.A0F(this.A0H)).A0B()) {
            A06(null, this, 5M9.A04);
        }
        if (((1wE) 19I.A0F(this.A0H)).A0B()) {
            C2491Lcz c2491Lcz = this.A0J;
            7HF r1 = c2491Lcz.A00;
            if ((r1 == 7HF.A1V || r1 == 7HF.A1I) && ((1PK) 19I.A0F(this.A0C)).A0K()) {
                5zE r3 = AbstractC1602L6v.A0r(this);
                FbUserSession fbUserSession = this.A06;
                ThreadKey threadKey = this.A0L;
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
        this.A03 = frameLayout;
        this.A01 = viewGroup;
        this.A0i = lithoView;
        this.A0h = frameLayout2;
        this.A04 = linearLayout;
        Mm4 mm4 = this.A0K;
        if (mm4 != null) {
            mm4.A04(frameLayout, viewGroup);
        }
    }

    public void FuG(boolean z) {
        A07(null, this, z);
    }

    public void Fyu(5M9 r2) {
        A06(null, this, r2);
    }

    public boolean Fyw() {
        return this.A0g;
    }
}
