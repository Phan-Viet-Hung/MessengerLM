package com.meta.metaai.voicecard.core.impl.fragment;

import X.001;
import X.04M;
import X.05s;
import X.07q;
import X.0Rv;
import X.0V3;
import X.18k;
import X.18l;
import X.195;
import X.19H;
import X.1B2;
import X.1Eu;
import X.1G9;
import X.1HI;
import X.1ww;
import X.1x5;
import X.5Bx;
import X.5Jf;
import X.6VF;
import X.7HZ;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.AbstractC1735LCe;
import X.AbstractC4947MeH;
import X.AbstractC5257Mkj;
import X.C2493Ld1;
import X.C3914M4e;
import X.C4047M9s;
import X.C4049M9u;
import X.C4052M9x;
import X.C4679MZf;
import X.C5168Mi7;
import X.C5212Mjo;
import X.C5300Mlu;
import X.C5338Mmi;
import X.C6562NMk;
import X.C6609NOg;
import X.InterfaceC6707NSb;
import X.LDY;
import X.M4Y;
import X.MBC;
import X.MEJ;
import X.MGY;
import X.MUT;
import X.MZI;
import X.N0U;
import X.N0X;
import X.NGT;
import X.NHT;
import X.NIC;
import X.NIF;
import X.NIY;
import X.NMD;
import X.Nc0;
import X.VNK;
import X.Yoq;
import X.csz;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.litho.LithoView;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class VoiceCardFragment extends AbstractC1735LCe {
    public C5338Mmi A00;
    public 5Jf A01;
    public 5Jf A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public C5168Mi7 A08;
    public final MZI A09;
    public final C4679MZf A0A;
    public final 0V3 A0B;
    public final 0V3 A0C;
    public final 0V3 A0D;

    public VoiceCardFragment() {
        Integer num = 0Rv.A0C;
        this.A0C = C6562NMk.A03(num, this, 161);
        this.A0B = C6562NMk.A03(num, this, 160);
        this.A09 = new MZI();
        this.A04 = true;
        NMD nmdA00 = NMD.A00(this, 3);
        0V3 r3 = C6562NMk.A03(num, C6562NMk.A04(this, 163), 164);
        this.A0D = AbstractC1602L6v.A0R(r3, C6562NMk.A04(r3, 165), nmdA00, 18k.A1D(LDY.class), 24);
        this.A0A = new C4679MZf();
    }

    public static C5338Mmi A01(VoiceCardFragment voiceCardFragment) {
        return (C5338Mmi) A02(voiceCardFragment).A0e.getValue();
    }

    @NeverInline
    public static final LDY A02(VoiceCardFragment voiceCardFragment) {
        return (LDY) voiceCardFragment.A0D.getValue();
    }

    private final C5168Mi7 A03() {
        C5168Mi7 c5168Mi7 = this.A08;
        if (c5168Mi7 != null) {
            return c5168Mi7;
        }
        A0D();
        A0D();
        MEJ mej = MEJ.Default;
        VNK vnk = new VNK(1.0f, false);
        C5168Mi7 c5168Mi8 = new C5168Mi7(null, null, MUT.A00(requireContext(), MGY.A3t), null, CdsBottomSheetDimmingBehaviour.Default.A00, vnk, mej, null, null, 0Rv.A0N, null, 48, true, false, false, false, false, true, false);
        this.A08 = c5168Mi8;
        return c5168Mi8;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    public static final Object A04(VoiceCardFragment voiceCardFragment, 5Bx r6) {
        NGT ngt;
        if (r6 instanceof NGT) {
            ngt = (NGT) r6;
            if (ngt.$t == 9) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(voiceCardFragment, r6, 9);
                }
            } else {
                ngt = new NGT(voiceCardFragment, r6, 9);
            }
        } else {
            ngt = new NGT(voiceCardFragment, r6, 9);
        }
        Object obj = ngt.A01;
        1HI r3 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(obj);
            voiceCardFragment.A03 = true;
            if (07q.A00(voiceCardFragment.requireContext(), "android.permission.RECORD_AUDIO") == 0) {
                A06(voiceCardFragment, true);
            } else {
                MZI mzi = voiceCardFragment.A09;
                C6609NOg c6609NOgA01 = C6609NOg.A01(voiceCardFragment, 52);
                ngt.A00 = 1;
                if (mzi.A00(voiceCardFragment, ngt, c6609NOgA01) == r3) {
                    return r3;
                }
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    private void A05() {
        Object value;
        LDY ldyA02 = A02(this);
        long j = N0X.A00(this).A00;
        NIY niyA13 = AbstractC1600L6t.A13(this, 107);
        long j2 = LDY.A0w;
        Yoq yoq = ldyA02.A0c;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, LDY.A00(this, ldyA02, niyA13, j, false), null, null, null, null, null, null, null, null, null, null, 0, -65, 2047, false, false, false, false, false, false, false, false, false, false)));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x007d  */
    /* JADX WARN: Code duplicated, block: B:15:0x008d  */
    public static final void A06(VoiceCardFragment voiceCardFragment, boolean z) {
        String str;
        if (voiceCardFragment.isAdded()) {
            voiceCardFragment.A03 = false;
            Yoq yoq = A02(voiceCardFragment).A0c;
            if (AbstractC1600L6t.A0f(yoq).A0b == z) {
                if (A01(voiceCardFragment).A0B != N0X.A00(voiceCardFragment).A02) {
                }
                Function1 function1A00 = N0U.A00(voiceCardFragment);
                if (z) {
                    str = "allow";
                } else {
                    str = "deny";
                }
                C4049M9u c4049M9u = new C4049M9u();
                c4049M9u.A00 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5212Mjo.A00(c4049M9u, function1A00);
            }
            yoq.Fpa(C5338Mmi.A00(null, null, null, null, null, null, null, null, null, AbstractC1600L6t.A0f(yoq), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -16777217, 2047, false, false, false, false, false, z, false, false, false, false));
            LDY ldyA02 = A02(voiceCardFragment);
            if (z) {
                ldyA02.A0B(N0X.A00(voiceCardFragment).A02);
                voiceCardFragment.A0L(false);
            } else {
                ldyA02.A0B(6VF.A05);
                A02(voiceCardFragment).A09();
            }
            Function1 function1A01 = N0U.A00(voiceCardFragment);
            if (z) {
                str = "allow";
            } else {
                str = "deny";
            }
            C4049M9u c4049M9u2 = new C4049M9u();
            c4049M9u2.A00 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C5212Mjo.A00(c4049M9u2, function1A01);
        }
    }

    public void A0J() {
        C4679MZf c4679MZf = this.A0A;
        QuickPerformanceLogger quickPerformanceLogger = c4679MZf.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(894512288, "on_stop");
        }
        c4679MZf.A00((short) 4);
        LDY.A04(A02(this));
    }

    public void A0K() {
        if (!A01(this).A0b) {
            NIF.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 90);
        } else {
            if (AbstractC4947MeH.A01(A01(this).A08)) {
                return;
            }
            A0L(true);
            A02(this).A0B(6VF.A05);
        }
    }

    public void A0L(boolean z) {
        String strA00;
        this.A04 = true;
        QuickPerformanceLogger quickPerformanceLogger = this.A0A.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(894512288, "connect");
        }
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
        LDY ldyA02 = A02(this);
        long j = N0X.A00(this).A00;
        String strA0f = 18l.A0f();
        NIY niyA13 = AbstractC1600L6t.A13(this, 108);
        String str = N0X.A00(this).A0E;
        String str2 = N0X.A00(this).A0F;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = N0X.A00(this).A0G;
        String str4 = N0X.A00(this).A0H;
        String str5 = N0X.A00(this).A0D;
        String str6 = N0X.A00(this).A0B;
        String str7 = N0X.A00(this).A08;
        String str8 = N0X.A00(this).A09;
        Boolean bool = N0X.A00(this).A04;
        if (bool == null) {
            strA00 = null;
        } else if (bool.equals(true)) {
            strA00 = "meta_ai_voice_autostart";
        } else {
            if (!bool.equals(001.A0L())) {
                throw 18k.A1A();
            }
            strA00 = Nc0.A00(75);
        }
        Boolean bool2 = N0X.A00(this).A04;
        0V3 r7 = this.A0B;
        csz.A0n(r7.getValue());
        19H.A02(98868);
        int i = 18k.A1Y(1B2.A09(), 36321808277914945L) ? 29 : 1;
        7HZ r1 = N0X.A00(this).A01;
        A0D();
        Boolean bool3 = N0X.A00(this).A05;
        csz.A0n(r7.getValue());
        19H.A02(81950);
        boolean zA1Y = AbstractC1603L6w.A1Y();
        A0D();
        A0D();
        LDY.A02(this, N0X.A00(this).A01, new C2493Ld1(r1, bool2, null, Boolean.valueOf(zA1Y), bool3, str2, null, str3, str4, str5, strA00, str6, str7, str8, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, i, 0, false, false, false, false, false, false, false, false, false, false, false, false), ldyA02, null, null, Long.valueOf(jNow), strA0f, str, N0X.A00(this).A06, niyA13, j, false, z, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public boolean A0M(boolean z) {
        boolean z2;
        boolean zA0N = A0N(z);
        A02(this).A0n = zA0N;
        if (!zA0N || this.A03) {
            return false;
        }
        A05();
        if (!(A01(this).A08 instanceof M4Y)) {
            z2 = A01(this).A08 instanceof C3914M4e ? false : true;
        }
        this.A04 = z2;
        A0J();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    public boolean A0N(boolean z) {
        boolean z2;
        boolean z3;
        FragmentActivity activity;
        1ww r0 = A02(this).A02;
        if (r0 != null) {
            z2 = ((MetaAiRsysSdkRealTimeSession) r0).A03;
        }
        if (!z2) {
            A0F();
            19H.A02(81950);
            z3 = 18k.A1Y(1B2.A09(), 36321808278177093L) ? false : true;
        }
        return (z || z3) && ((activity = getActivity()) == null || !activity.isChangingConfigurations());
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(561599556);
        if (bundle != null) {
            Bundle bundle2 = ((Fragment) this).mArguments;
            if (bundle2 == null) {
                setArguments(bundle);
            } else {
                bundle2.putAll(bundle);
            }
        }
        super.onCreate(bundle);
        this.A06 = N0X.A00(this).A0R;
        this.A05 = N0X.A00(this).A0R;
        05s.A08(-1966157479, iA02);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1617301248);
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(requireContext(), this, AbstractC5257Mkj.A03(requireContext(), A03().A07, ((N0U) A0D()).A00, A0F(), C6562NMk.A04(this, 162)), A03().A07);
        05s.A08(1105864041, iA02);
        return lithoViewA01;
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        int iA02 = 05s.A02(680094711);
        if (this.A07) {
            boolean z = true;
            if (A02(this).A0n) {
                A0J();
                z = false;
            }
            FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = C5300Mlu.A00((InterfaceC6707NSb) this.A0B.getValue());
            if (fOAMessagingAiVoiceLoggerA00 != null && fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
                fOAMessagingAiVoiceLoggerA00.markerPointVoiceSheetDidDisappear();
            }
            Function1 function1A00 = N0U.A00(this);
            C4047M9s c4047M9s = new C4047M9s();
            c4047M9s.A00 = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C5212Mjo.A00(c4047M9s, function1A00);
        }
        5Jf r0 = this.A02;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        5Jf r1 = this.A01;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        super.onDestroy();
        05s.A08(1419919730, iA02);
    }

    public void onPause() {
        int i;
        int iA02 = 05s.A02(-1920770231);
        super.onPause();
        if (N0X.A00(this).A0L) {
            i = -1189308382;
        } else {
            A0M(N0X.A00(this).A0M);
            if (A01(this).A0B == 6VF.A05) {
                A02(this).A0B(6VF.A03);
            }
            i = 398769887;
        }
        05s.A08(i, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0q(view, 0);
        LDY ldyA02 = A02(this);
        FbUserSession fbUserSessionA0F = A0F();
        csz.A0n(fbUserSessionA0F);
        195.A02(81950);
        ldyA02.A0q = 1x5.A02(fbUserSessionA0F) ? false : true;
        A02(this).A0B(N0X.A00(this).A02);
        LDY ldyA03 = A02(this);
        AbstractC1602L6v.A1L(this);
        ldyA03.A0r = 18k.A1Y(1B2.A09(), 36318707313162066L) || 18k.A1Y(1B2.A06(), 72340701103987521L);
        if (this.A04) {
            A0L(false);
        } else {
            A05();
        }
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = C5300Mlu.A00((InterfaceC6707NSb) this.A0B.getValue());
        if (fOAMessagingAiVoiceLoggerA00 != null && fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
            fOAMessagingAiVoiceLoggerA00.markerPointVoiceSheetDidAppear();
        }
        C5212Mjo.A00(C4052M9x.A00, N0U.A00(this));
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        NHT nht = new NHT(this, null, 0);
        1Eu r5 = 1Eu.A00;
        this.A02 = 1G9.A04(r5, nht, lifecycleScope);
        this.A01 = 1G9.A04(r5, new NHT(this, null, 2), LifecycleOwnerKt.getLifecycleScope(this));
        AbstractC1602L6v.A1L(this);
        if (18k.A1Y(1B2.A09(), 36318707313030992L) || 18k.A1Y(1B2.A06(), 72340701105101641L)) {
            LDY ldyA04 = A02(this);
            1G9.A06(r5, new NIC(MBC.ALL, ldyA04, (5Bx) null, 47), ViewModelKt.getViewModelScope(ldyA04));
        }
    }
}
