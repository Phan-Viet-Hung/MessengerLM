package com.facebook.rp.platform.metaai.rsys;

import X.001;
import X.04J;
import X.04M;
import X.0Rv;
import X.0SF;
import X.0Up;
import X.0V3;
import X.18k;
import X.18m;
import X.18n;
import X.1Eg;
import X.1Eu;
import X.1F0;
import X.1F2;
import X.1G9;
import X.1GE;
import X.1HI;
import X.1HN;
import X.1Vl;
import X.1ww;
import X.1xd;
import X.37n;
import X.3Bd;
import X.3Bf;
import X.3CK;
import X.4HW;
import X.4IE;
import X.4IG;
import X.4de;
import X.4sK;
import X.4ur;
import X.5Bx;
import X.5Jf;
import X.5Oq;
import X.5zU;
import X.6Ca;
import X.7Hy;
import X.8pM;
import X.A6T;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC4334MLf;
import X.BbN;
import X.BcY;
import X.Be5;
import X.BxU;
import X.Bxm;
import X.C2386Lb9;
import X.C2490Lcy;
import X.C2493Ld1;
import X.C3883M1t;
import X.C4340MLl;
import X.C4342MLn;
import X.C5024MfZ;
import X.C5166Mi5;
import X.C5302Mlx;
import X.C5398Mni;
import X.C6611NOi;
import X.CVi;
import X.CiX;
import X.ClO;
import X.Db7;
import X.Dhg;
import X.Dhh;
import X.FaT;
import X.Fuk;
import X.Hfv;
import X.InterfaceC6707NSb;
import X.L7B;
import X.L7G;
import X.L82;
import X.L8I;
import X.MLW;
import X.MLX;
import X.N96;
import X.NBI;
import X.NC2;
import X.NC3;
import X.NCN;
import X.NGD;
import X.NGT;
import X.NGa;
import X.NHV;
import X.NHW;
import X.NHf;
import X.NI9;
import X.NIA;
import X.NIK;
import X.NOI;
import X.Pys;
import X.RunnableC6308NAj;
import X.Yoq;
import X.csz;
import X.cwe;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.facebook.rp.platform.appdrivenaudio.AndroidAudioStateManager$teardownAudioStateForRtcAndWait$2;
import com.facebook.rp.platform.metaai.rsys.voicestate.MetaAiVoiceStateProxyImpl;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.facebook.rsys.state.gen.State;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiRsysSdkRealTimeSession implements 1ww {
    public AudioManager A00;
    public MLX A01;
    public Function0 A02;
    public boolean A03;
    public cwe A04;
    public 5Oq A05;
    public final int A06;
    public final AudioManager A07;
    public final C5302Mlx A08;
    public final AbstractC4334MLf A09;
    public final C2493Ld1 A0A;
    public final C4340MLl A0B;
    public final C5166Mi5 A0C;
    public final MetaAiVoiceStateProxyImpl A0D;
    public final BbN A0E;
    public final Be5 A0F;
    public final String A0G;
    public final String A0H;
    public final AtomicBoolean A0I;
    public final AtomicBoolean A0J;
    public final AtomicBoolean A0K;
    public final AtomicBoolean A0L;
    public final AtomicBoolean A0M;
    public final AtomicBoolean A0N;
    public final AtomicInteger A0O;
    public final 0V3 A0P;
    public final 0V3 A0Q;
    public final 0V3 A0R;
    public final 0V3 A0S;
    public final 0V3 A0T;
    public final 0V3 A0U;
    public final 0V3 A0V;
    public final 0V3 A0W;
    public final 0V3 A0X;
    public final 0V3 A0Y;
    public final 1Vl A0Z;
    public final 4sK A0a;
    public final 5zU A0b;
    public final Yoq A0c;
    public final Yoq A0d;
    public final Yoq A0e;
    public final Fuk A0f;
    public final Fuk A0g;
    public final Fuk A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean A0m;
    public final CiX A0n;
    public final Object A0o;
    public final AtomicBoolean A0p;
    public final AtomicBoolean A0q;
    public final AtomicBoolean A0r;
    public final AtomicInteger A0s;
    public final 0V3 A0t;
    public final 0V3 A0u;
    public final 0V3 A0v;
    public final 0V3 A0w;
    public final 0V3 A0x;
    public final 0V3 A0y;
    public final 0V3 A0z;
    public final 3CK A10;
    public volatile boolean A11;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:22:0x024f  */
    public MetaAiRsysSdkRealTimeSession(AudioManager audioManager, C5302Mlx c5302Mlx, AbstractC4334MLf abstractC4334MLf, C2493Ld1 c2493Ld1, C5166Mi5 c5166Mi5, MetaAiVoiceStateProxyImpl metaAiVoiceStateProxyImpl, BbN bbN, CiX ciX, Be5 be5, Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, 4sK r49, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) throws 0Up {
        boolean z10;
        boolean z11;
        Integer num4 = num2;
        csz.A0q(str2, 2);
        csz.A0g(be5);
        csz.A0j(r49);
        csz.A0l(str3);
        csz.A0m(abstractC4334MLf);
        csz.A0q(bbN, 11);
        csz.A0q(num, 12);
        this.A0C = c5166Mi5;
        this.A0G = str;
        this.A0F = be5;
        this.A08 = c5302Mlx;
        this.A0D = metaAiVoiceStateProxyImpl;
        this.A0a = r49;
        this.A0A = c2493Ld1;
        this.A0H = str3;
        this.A09 = abstractC4334MLf;
        this.A0E = bbN;
        this.A0k = z4;
        this.A0j = z5;
        this.A0i = z6;
        this.A07 = audioManager;
        this.A0n = ciX;
        this.A0l = z8;
        1F2 r18 = Dhh.A10(new 1Eg((5Jf) null), r49);
        this.A0b = r18;
        3CK r4 = r49.get(4ur.A00);
        3CK r5 = (!(r4 instanceof 3CK) || (r5 = r4) == null) ? 1GE.A00 : r5;
        this.A10 = r5 != 1GE.A01 ? r5.limitedParallelism(1, (String) null) : r5;
        Integer num5 = 0Rv.A00;
        boolean zA1O = 18m.A1O(num, num5);
        this.A0m = zA1O;
        int iIntValue = num.intValue();
        int i = 0;
        if (iIntValue != 0) {
            i = 3;
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    throw 18k.A1A();
                }
                if (Build.VERSION.SDK_INT >= 37) {
                    i = 11;
                }
            }
        }
        this.A06 = i;
        this.A0T = L7B.A05(num5, 130);
        C4340MLl c4340MLl = new C4340MLl();
        c4340MLl.A02 = c5166Mi5;
        c4340MLl.A09 = z7;
        c4340MLl.A03 = 4IE.A01((InterfaceC6707NSb) null, c5166Mi5.A05, false);
        c4340MLl.A05 = 1F0.A02(r49);
        C2386Lb9 c2386Lb9 = new C2386Lb9();
        c2386Lb9.A00 = 0;
        c2386Lb9.A01 = 0;
        3Bf r1 = Dhh.A0y(c2386Lb9);
        c4340MLl.A08 = r1;
        c4340MLl.A07 = new 6Ca(new NIK(c4340MLl, null, 13), new 6Ca(L8I.A0R(c4340MLl, null, 91), r1, 1), 0);
        c4340MLl.A01 = 16L;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c4340MLl;
        this.A0U = L7G.A02(num5, this, 31);
        this.A0V = L7G.A02(num5, this, 32);
        this.A0s = new AtomicInteger(1);
        this.A0o = 001.A0V();
        this.A0I = 4HW.A1B(false);
        this.A0K = 4HW.A1B(false);
        this.A0J = 4HW.A1B(false);
        this.A0p = 4HW.A1B(false);
        this.A0N = 4HW.A1B(false);
        this.A0O = new AtomicInteger((z5 ? 1 : 0) + (z6 ? 1 : 0));
        this.A0r = 4HW.A1B(!z3);
        this.A0L = 4HW.A1B(false);
        this.A0M = 4HW.A1B(false);
        this.A0q = 4HW.A1B(false);
        this.A0X = L7G.A02(num5, this, 34);
        3Bf r0 = Dhg.A11(false);
        this.A0d = r0;
        this.A0g = Dhg.A10((5Jf) null, r0);
        3Bf r2 = Dhg.A11(false);
        this.A0c = r2;
        this.A0f = Dhg.A10((5Jf) null, r2);
        boolean z12 = abstractC4334MLf.A00;
        this.A11 = !z12;
        this.A0P = L7G.A02(0Rv.A0C, this, 22);
        this.A0Q = L7G.A02(num5, this, 24);
        this.A0t = L7G.A02(num5, this, 23);
        this.A0S = L7G.A02(num5, this, 28);
        this.A0x = L7G.A02(num5, this, 30);
        this.A0w = L7G.A02(num5, this, 29);
        this.A0Y = L7G.A02(num5, this, 37);
        this.A0W = L7G.A02(num5, this, 33);
        this.A0R = L7G.A02(num5, this, 27);
        this.A0u = L7G.A02(num5, this, 25);
        this.A0v = L7G.A02(num5, this, 26);
        this.A0z = L7G.A02(num5, this, 36);
        this.A0y = L7G.A02(num5, this, 35);
        3Bf r3 = 3Bd.A00((Object) null);
        this.A0e = r3;
        this.A0h = r3;
        boolean z13 = abstractC4334MLf.A04;
        this.A0Z = new 1Vl(10);
        4de r16 = 4de.A00;
        String str6 = this.A0G;
        boolean z14 = abstractC4334MLf.A05;
        boolean z15 = abstractC4334MLf.A02;
        StringBuilder sbA0w = 001.A0w("Session init: localCallId=", str6);
        sbA0w.append(", deferRtcAudio=");
        sbA0w.append(z12);
        sbA0w.append(", preBufferingEnabled=");
        sbA0w.append(z14);
        sbA0w.append(", muteMicAtStart=");
        sbA0w.append(z13);
        r16.A03("MetaAiRsysSdkRealTimeSession", 18n.A0Y(", muteBotAtStart=", sbA0w, z15), (Throwable) null);
        C3883M1t c3883M1t = new C3883M1t(this);
        if (!z12) {
            z10 = z14;
        }
        if (num2 == null) {
            num4 = this.A06 == 11 ? 7 : null;
        }
        int i2 = this.A06;
        Integer numValueOf = i2 == 11 ? Integer.valueOf(i2) : null;
        C2490Lcy c2490Lcy = new C2490Lcy();
        c2490Lcy.A0C = z10;
        c2490Lcy.A08 = z9;
        c2490Lcy.A0B = z;
        c2490Lcy.A0E = zA1O;
        c2490Lcy.A0D = z2;
        c2490Lcy.A09 = z12;
        c2490Lcy.A0A = z3;
        c2490Lcy.A03 = num4;
        c2490Lcy.A04 = numValueOf;
        c2490Lcy.A00 = bool;
        c2490Lcy.A01 = bool2;
        c2490Lcy.A02 = bool3;
        c2490Lcy.A07 = str4;
        c2490Lcy.A06 = str5;
        c2490Lcy.A05 = num3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!z12) {
            if (c5302Mlx != null) {
                c5302Mlx.A04.execute(new NC2(c5302Mlx, c2490Lcy, c3883M1t, ciX, this.A0G, z13));
            }
            if ((z5 || z6) && (((z11 = this.A0j) || this.A0i) && this.A0L.compareAndSet(false, true))) {
                5Jf r6 = (5Jf) this.A0X.getValue();
                if (z11) {
                    5zU r7 = this.A0b;
                    NIA niaA01 = NIA.A01(r6, this, null, 2);
                    csz.A0t(r6, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext");
                    1G9.A03(num5, r6, niaA01, r7);
                    AudioManager audioManager2 = this.A07;
                    if (Build.VERSION.SDK_INT < 31 || audioManager2 == null) {
                        if (!this.A0k) {
                            this.A0N.set(true);
                            A07(this, "Playing the deferred start earcon without an output-route signal");
                        }
                        A0C(this, "Playing the deferred start earcon without an output-route signal");
                        if (this.A0O.get() == 0) {
                            r6.AUe((CancellationException) null);
                        }
                    } else {
                        1G9.A03(num5, r6, new NI9(audioManager2, r6, this, (5Bx) null, 15), this.A0b);
                    }
                }
                if (this.A0i) {
                    5zU r8 = this.A0b;
                    NHf nHf = new NHf(this, null, r6);
                    csz.A0t(r6, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext");
                    1G9.A03(num5, r6, nHf, r8);
                }
            }
        } else if (c5302Mlx != null) {
            c5302Mlx.A04.execute(new NC3(c5302Mlx, c2490Lcy, c3883M1t, ciX, this.A0G, z13));
        }
        1G9.A03(num5, 1Eu.A00, L8I.A0R(this, null, 98), r18);
        this.A02 = 4IE.A01((InterfaceC6707NSb) null, this.A0G, false).A01(C6611NOi.A03(this, 147), true);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x008b: INVOKE (r9v0 ?? I:android.media.AudioManager), (r8 I:android.media.AudioManager$OnCommunicationDeviceChangedListener) VIRTUAL call: android.media.AudioManager.removeOnCommunicationDeviceChangedListener(android.media.AudioManager$OnCommunicationDeviceChangedListener):void A[Catch: all -> 0x0091, MD:(android.media.AudioManager$OnCommunicationDeviceChangedListener):void (c), TRY_ENTER], block:B:30:0x008b */
    public static final Object A00(AudioManager audioManager, MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, 8pM r11, 5Bx r12) {
        boolean z;
        NGa nGa;
        Unit unitA1C;
        AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListenerRemoveOnCommunicationDeviceChangedListener;
        C5398Mni c5398Mni;
        Unit unitA1C2;
        if (r12 instanceof NGa) {
            z = ((NGa) r12).$t == 2;
        }
        if (z) {
            nGa = (NGa) r12;
            int i = nGa.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                nGa.A00 = i - Integer.MIN_VALUE;
            } else {
                nGa = new NGa(metaAiRsysSdkRealTimeSession, r12, 2);
            }
        } else {
            nGa = new NGa(metaAiRsysSdkRealTimeSession, r12, 2);
        }
        Object obj = nGa.A05;
        1HI r5 = 1HI.A02;
        int i2 = nGa.A00;
        try {
            try {
                if (i2 == 0) {
                    04M.A01(obj);
                    if (!A0A(audioManager.getCommunicationDevice(), r11)) {
                        1HN r1 = new 1HN((5Jf) null);
                        c5398Mni = new C5398Mni(metaAiRsysSdkRealTimeSession, r11, r1);
                        audioManager.addOnCommunicationDeviceChangedListener(NCN.A00, c5398Mni);
                        if (A0A(audioManager.getCommunicationDevice(), r11)) {
                            r1.A0P(Unit.INSTANCE);
                        }
                        nGa.A01 = audioManager;
                        nGa.A02 = null;
                        nGa.A03 = null;
                        nGa.A04 = c5398Mni;
                        nGa.A00 = 1;
                        if (r1.AQi(nGa) == r5) {
                            return r5;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                c5398Mni = (AudioManager.OnCommunicationDeviceChangedListener) nGa.A04;
                audioManager = (AudioManager) nGa.A01;
                04M.A01(obj);
                audioManager.removeOnCommunicationDeviceChangedListener(c5398Mni);
                unitA1C2 = Unit.INSTANCE;
            } catch (Throwable th) {
                unitA1C2 = 4HW.A1C(th);
            }
            Throwable thA00 = 04J.A00(unitA1C2);
            if (thA00 != null) {
                4de.A00.A05("MetaAiRsysSdkRealTimeSession", "Failed to remove output-route listener", thA00);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            try {
                audioManager.removeOnCommunicationDeviceChangedListener(onCommunicationDeviceChangedListenerRemoveOnCommunicationDeviceChangedListener);
                unitA1C = Unit.INSTANCE;
            } catch (Throwable th3) {
                unitA1C = 4HW.A1C(th3);
            }
            Throwable thA01 = 04J.A00(unitA1C);
            if (thA01 == null) {
                throw th2;
            }
            4de.A00.A05("MetaAiRsysSdkRealTimeSession", "Failed to remove output-route listener", thA01);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    public static final Object A01(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, String str, 5Bx r14, int i, boolean z) {
        NGD ngd;
        String str2 = str;
        boolean z2 = z;
        int i2 = i;
        if (r14 instanceof NGD) {
            ngd = (NGD) r14;
            int i3 = ngd.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ngd.label = i3 - Integer.MIN_VALUE;
            } else {
                ngd = new NGD(metaAiRsysSdkRealTimeSession, r14);
            }
        } else {
            ngd = new NGD(metaAiRsysSdkRealTimeSession, r14);
        }
        Object objA00 = ngd.result;
        1HI r3 = 1HI.A02;
        int i4 = ngd.label;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    i2 = ngd.I$0;
                    z2 = ngd.Z$0;
                    str2 = (String) ngd.L$0;
                    04M.A01(objA00);
                } else {
                    if (i4 != 2) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                }
                if (!metaAiRsysSdkRealTimeSession.A09.A01 && csz.areEqual(objA00, CVi.A00) && !A0B(metaAiRsysSdkRealTimeSession)) {
                    throw 001.A0Q("Call remained active after end request");
                }
                4de.A00.A02("MetaAiRsysSdkRealTimeSession", 0SF.A0b("end: call reached ENDED/IDLE, localCallId=", metaAiRsysSdkRealTimeSession.A0G));
                return Unit.INSTANCE;
            }
            04M.A01(objA00);
            4de r11 = 4de.A00;
            String str3 = metaAiRsysSdkRealTimeSession.A0G;
            r11.A03("MetaAiRsysSdkRealTimeSession", 0SF.A0y("Session ending: localCallId=", str3, ", reason=", str == null ? "unknown" : str), (Throwable) null);
            if (metaAiRsysSdkRealTimeSession.A0L.get()) {
                ((5Jf) metaAiRsysSdkRealTimeSession.A0X.getValue()).AUe((CancellationException) null);
            }
            boolean z3 = metaAiRsysSdkRealTimeSession.A09.A01;
            C5302Mlx c5302Mlx = metaAiRsysSdkRealTimeSession.A08;
            if (z3) {
                if (c5302Mlx != null) {
                    ngd.L$0 = str;
                    ngd.Z$0 = z2;
                    ngd.I$0 = i;
                    ngd.label = 1;
                    Object objA01 = 7Hy.A01(ngd, new AndroidAudioStateManager$teardownAudioStateForRtcAndWait$2(c5302Mlx, str3, null, z2), 10000L);
                    if (objA01 != r3) {
                        objA01 = Unit.INSTANCE;
                    }
                    if (objA01 == r3) {
                        return r3;
                    }
                }
            } else if (c5302Mlx != null) {
                c5302Mlx.A04.execute(new NBI(c5302Mlx, str3, z2));
            }
        } catch (Exception e) {
            4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Audio teardown failed before call end; ending anyway", e);
        }
        C5166Mi5 c5166Mi5 = metaAiRsysSdkRealTimeSession.A0C;
        if (str2 == null) {
            str2 = "unknown_subreason";
        }
        c5166Mi5.A02(i2, str2);
        4de.A00.A03("MetaAiRsysSdkRealTimeSession", 0SF.A0b("end: call.end() done, waiting for ENDED/IDLE, localCallId=", metaAiRsysSdkRealTimeSession.A0G), (Throwable) null);
        String str4 = c5166Mi5.A05;
        L82 l82A01 = L82.A01(45);
        C6611NOi c6611NOiA03 = C6611NOi.A03(metaAiRsysSdkRealTimeSession, 149);
        ngd.L$0 = null;
        ngd.Z$0 = z2;
        ngd.I$0 = i2;
        ngd.label = 2;
        objA00 = BcY.A00(str4, ngd, l82A01, c6611NOiA03, 10000L);
        if (objA00 == r3) {
            return r3;
        }
        if (!metaAiRsysSdkRealTimeSession.A09.A01) {
        }
        4de.A00.A02("MetaAiRsysSdkRealTimeSession", 0SF.A0b("end: call reached ENDED/IDLE, localCallId=", metaAiRsysSdkRealTimeSession.A0G));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public static final Object A02(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, String str, 5Bx r9, int i, boolean z) throws Throwable {
        boolean z2;
        Pys pys;
        int i2;
        MLX mlx;
        Function0 function0;
        if (r9 instanceof Pys) {
            z2 = ((Pys) r9).$t == 1;
        }
        if (z2) {
            pys = (Pys) r9;
            int i3 = pys.A02;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pys.A02 = i3 - Integer.MIN_VALUE;
            } else {
                pys = new Pys(metaAiRsysSdkRealTimeSession, r9);
            }
        } else {
            pys = new Pys(metaAiRsysSdkRealTimeSession, r9);
        }
        Object obj = pys.A03;
        1HI r3 = 1HI.A02;
        int i4 = pys.A02;
        if (i4 == 0) {
            04M.A01(obj);
            if (metaAiRsysSdkRealTimeSession.A09.A01) {
                try {
                    pys.A05 = z;
                    pys.A00 = i;
                    pys.A01 = 0;
                    pys.A02 = 1;
                    if (A01(metaAiRsysSdkRealTimeSession, str, pys, i, z) == r3) {
                        return r3;
                    }
                    metaAiRsysSdkRealTimeSession.A09(true);
                } catch (Throwable th) {
                    th = th;
                    i2 = 0;
                    metaAiRsysSdkRealTimeSession.A09(i2 != 0);
                    throw th;
                }
            } else {
                pys.A05 = z;
                pys.A00 = i;
                pys.A02 = 2;
                if (A01(metaAiRsysSdkRealTimeSession, str, pys, i, z) == r3) {
                    return r3;
                }
                metaAiRsysSdkRealTimeSession.A03 = false;
                1F0.A04((CancellationException) null, metaAiRsysSdkRealTimeSession.A0b);
                mlx = metaAiRsysSdkRealTimeSession.A01;
                if (mlx != null) {
                    1F0.A04((CancellationException) null, AbstractC1600L6t.A16(mlx.A03));
                }
                A06(metaAiRsysSdkRealTimeSession);
                function0 = metaAiRsysSdkRealTimeSession.A02;
                if (function0 != null) {
                    function0.invoke();
                }
                metaAiRsysSdkRealTimeSession.A02 = null;
                metaAiRsysSdkRealTimeSession.A0C.A01();
                4de.A00.A03("MetaAiRsysSdkRealTimeSession", 0SF.A0b("end: cleanup complete, localCallId=", metaAiRsysSdkRealTimeSession.A0G), (Throwable) null);
            }
        } else if (i4 == 1) {
            i2 = pys.A01;
            try {
                04M.A01(obj);
                metaAiRsysSdkRealTimeSession.A09(true);
            } catch (Throwable th2) {
                th = th2;
                metaAiRsysSdkRealTimeSession.A09(i2 != 0);
                throw th;
            }
        } else {
            if (i4 != 2) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            metaAiRsysSdkRealTimeSession.A03 = false;
            1F0.A04((CancellationException) null, metaAiRsysSdkRealTimeSession.A0b);
            mlx = metaAiRsysSdkRealTimeSession.A01;
            if (mlx != null) {
                1F0.A04((CancellationException) null, AbstractC1600L6t.A16(mlx.A03));
            }
            A06(metaAiRsysSdkRealTimeSession);
            function0 = metaAiRsysSdkRealTimeSession.A02;
            if (function0 != null) {
                function0.invoke();
            }
            metaAiRsysSdkRealTimeSession.A02 = null;
            metaAiRsysSdkRealTimeSession.A0C.A01();
            4de.A00.A03("MetaAiRsysSdkRealTimeSession", 0SF.A0b("end: cleanup complete, localCallId=", metaAiRsysSdkRealTimeSession.A0G), (Throwable) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    public static final Object A03(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, 5Bx r8) {
        NGT ngt;
        if (r8 instanceof NGT) {
            ngt = (NGT) r8;
            if (ngt.$t == 2) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(metaAiRsysSdkRealTimeSession, r8, 2);
                }
            } else {
                ngt = new NGT(metaAiRsysSdkRealTimeSession, r8, 2);
            }
        } else {
            ngt = new NGT(metaAiRsysSdkRealTimeSession, r8, 2);
        }
        Object obj = ngt.A01;
        1HI r2 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(obj);
            String str = metaAiRsysSdkRealTimeSession.A0C.A05;
            L82 l82A01 = L82.A01(51);
            BxU bxU = new BxU(22);
            ngt.A00 = 1;
            if (BcY.A00(str, ngt, l82A01, bxU, 10000L) == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    public static final 5Oq A04(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, String str) {
        5Oq r1;
        synchronized (metaAiRsysSdkRealTimeSession.A0o) {
            r1 = metaAiRsysSdkRealTimeSession.A05;
            if (r1 == null || r1.isCancelled()) {
                5zU r2 = AbstractC1600L6t.A16(metaAiRsysSdkRealTimeSession.A0T);
                r1 = 1G9.A02(1Eu.A00, new Hfv(metaAiRsysSdkRealTimeSession, str, (5Bx) null, 1, false), r2);
                metaAiRsysSdkRealTimeSession.A05 = r1;
                r1.DtN(L82.A01(48));
            }
        }
        return r1;
    }

    public static final void A05(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession) {
        if (18m.A1Z(metaAiRsysSdkRealTimeSession.A0p)) {
            try {
                metaAiRsysSdkRealTimeSession.A0C.A01();
            } catch (Exception e) {
                4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Failed to release call resources", e);
            }
            4de.A00.A02("MetaAiRsysSdkRealTimeSession", 0SF.A0b("end: cleanup complete, localCallId=", metaAiRsysSdkRealTimeSession.A0G));
        }
    }

    public static final void A06(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession) {
        cwe cweVar = metaAiRsysSdkRealTimeSession.A04;
        metaAiRsysSdkRealTimeSession.A04 = null;
        if (Build.VERSION.SDK_INT < 29 || cweVar == null) {
            return;
        }
        cweVar.A05((Function1) metaAiRsysSdkRealTimeSession.A0P.getValue());
    }

    public static final void A07(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, String str) {
        if (metaAiRsysSdkRealTimeSession.A0N.get() && metaAiRsysSdkRealTimeSession.A0O.get() == 0 && 18m.A1Z(metaAiRsysSdkRealTimeSession.A0r)) {
            4de.A01("MetaAiRsysSdkRealTimeSession", str);
            C5302Mlx c5302Mlx = metaAiRsysSdkRealTimeSession.A08;
            if (c5302Mlx != null) {
                c5302Mlx.A04.execute(new RunnableC6308NAj(c5302Mlx, metaAiRsysSdkRealTimeSession.A0G));
            }
        }
    }

    public static final void A08(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, String str) {
        AtomicInteger atomicInteger;
        int i;
        if (metaAiRsysSdkRealTimeSession.A0i && metaAiRsysSdkRealTimeSession.A0q.compareAndSet(false, true)) {
            do {
                atomicInteger = metaAiRsysSdkRealTimeSession.A0O;
                i = atomicInteger.get();
                if (i == 0) {
                    return;
                }
            } while (!atomicInteger.compareAndSet(i, i - 1));
            if (i == 1) {
                A07(metaAiRsysSdkRealTimeSession, str);
            }
        }
    }

    private final void A09(boolean z) {
        if (Dhh.A1Z(this.A0J)) {
            this.A03 = false;
            1F0.A04((CancellationException) null, this.A0b);
            try {
                MLX mlx = this.A01;
                if (mlx != null) {
                    1F0.A04((CancellationException) null, AbstractC1600L6t.A16(mlx.A03));
                }
            } catch (Exception e) {
                4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Failed to release volume observer", e);
            }
            try {
                A06(this);
            } catch (Exception e2) {
                4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Failed to release audio recording listener", e2);
            }
            Function0 function0 = this.A02;
            this.A02 = null;
            if (function0 != null) {
                try {
                    function0.invoke();
                } catch (Exception e3) {
                    4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Failed to release shared call subscription", e3);
                }
            }
        }
        if (z || A0B(this)) {
            A05(this);
        }
    }

    public static final boolean A0A(AudioDeviceInfo audioDeviceInfo, 8pM r4) {
        return Build.VERSION.SDK_INT >= 31 && audioDeviceInfo != null && ClO.A00(audioDeviceInfo) == r4;
    }

    public static final boolean A0B(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession) {
        State state;
        int i;
        37n r1 = 4IE.A02(metaAiRsysSdkRealTimeSession.A0C.A05);
        return r1 == 4IE.A01 || ((state = (State) ((4IG) r1.getState()).A00(State.class)) != null && ((i = state.callState) == 4 || i == 0));
    }

    public static final boolean A0C(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, String str) {
        AtomicInteger atomicInteger;
        int i;
        if (!metaAiRsysSdkRealTimeSession.A0j || !metaAiRsysSdkRealTimeSession.A0M.compareAndSet(false, true)) {
            return false;
        }
        do {
            atomicInteger = metaAiRsysSdkRealTimeSession.A0O;
            i = atomicInteger.get();
            if (i != 0) {
            }
            return true;
        } while (!atomicInteger.compareAndSet(i, i - 1));
        if (i == 1) {
            A07(metaAiRsysSdkRealTimeSession, str);
        }
        return true;
    }

    public final void A0D(Context context) {
        if (this.A09.A01 && Build.VERSION.SDK_INT >= 29 && this.A04 == null) {
            cwe cweVarA01 = cwe.A01((AudioManager) AbstractC1602L6v.A12(context), new A6T());
            cweVarA01.A07((Function1) this.A0P.getValue(), C6611NOi.A03(this, 150));
            this.A04 = cweVarA01;
        }
    }

    @NeverInline
    public Object AmE(String str, 5Bx r5) {
        Object objA02 = !this.A09.A01 ? A02(this, str, r5, 1, false) : A04(this, str).E80(r5);
        return objA02 != 1HI.A02 ? Unit.INSTANCE : objA02;
    }

    public String BAI() {
        String str;
        0V3 r1 = this.A0V;
        1xd r0 = (1xd) ((MLW) r1.getValue()).A05.getValue();
        if (r0 != null && (str = r0.A00) != null) {
            return str;
        }
        1xd r2 = (1xd) ((MLW) r1.getValue()).A04.getValue();
        if (r2 != null) {
            return r2.A00;
        }
        return null;
    }

    public Fuk BLH() {
        return (Fuk) this.A0t.getValue();
    }

    public void Fdh(int i) {
        1G9.A06(this.A10, new NHV(this, null, i, 1), this.A0b);
    }

    public void Fdi(String str) {
        1G9.A06(this.A10, new FaT(this, str, (5Bx) null, 15, 2), this.A0b);
    }

    public void Ff6(boolean z) {
        AudioManager audioManager;
        if (z && this.A0m && (audioManager = this.A00) != null) {
            int i = this.A06;
            if (audioManager.getStreamVolume(i) <= audioManager.getStreamMinVolume(i)) {
                return;
            }
        }
        C4342MLn c4342MLn = (C4342MLn) this.A0U.getValue();
        Boolean boolValueOf = Boolean.valueOf(z);
        c4342MLn.A02 = boolValueOf;
        3Bf.A00((Object) null, boolValueOf, c4342MLn.A05);
        4de.A00.A03("SessionAudioStateProvider", 0SF.A1V("Optimistic update for bot audio state: ", z), (Throwable) null);
        if (!c4342MLn.A09) {
            5Jf r0 = c4342MLn.A04;
            if (r0 != null) {
                r0.AUe((CancellationException) null);
            }
            c4342MLn.A04 = 1G9.A05(L8I.A0R(c4342MLn, null, 94), c4342MLn.A03);
        }
        1G9.A07(new NHW(this, null, 6, z), this.A0b);
    }

    public void FkM(boolean z) {
        if (z && !this.A11 && !this.A11) {
            C5302Mlx c5302Mlx = this.A08;
            if (c5302Mlx != null) {
                c5302Mlx.A04.execute(new N96(c5302Mlx));
            }
            this.A11 = true;
        }
        C5166Mi5 c5166Mi5 = this.A0C;
        NOI noi = new NOI(z, 13);
        Db7 db7 = c5166Mi5.A0D;
        if (db7 != null) {
            noi.invoke(db7);
        } else {
            C5024MfZ.A00(4de.A00, c5166Mi5, noi, "ToggleMicEnabled called before call object is available. Caching the action to execute later");
        }
        Bxm bxm = new Bxm(new EnableAudioParameters((String) null, 1, z), 38);
        Db7 db8 = c5166Mi5.A0D;
        if (db8 != null) {
            bxm.invoke(db8);
        } else {
            C5024MfZ.A00(4de.A00, c5166Mi5, bxm, "EnableAudioParameters called before call object is available. Caching the action to execute later");
        }
    }
}
