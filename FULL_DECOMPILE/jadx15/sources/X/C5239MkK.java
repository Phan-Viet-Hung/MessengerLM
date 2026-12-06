package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.meta.metaai.shared.quota.impl.BenefitQuotaFetcher;
import com.meta.metaai.shared.quota.impl.BenefitQuotaGate;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5239MkK {
    public static volatile InterfaceC6747NTq A05;
    public static final /* synthetic */ C5239MkK A06 = new C5239MkK();
    public static volatile AbstractC4296MJt A04 = M9O.A00;
    public static final ThreadLocal A00 = new ThreadLocal();
    public static final ThreadLocal A02 = new ThreadLocal();
    public static final ThreadLocal A01 = new ThreadLocal();
    public static final ThreadLocal A03 = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:47:0x0178 A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:7:0x0042, B:9:0x004d, B:10:0x0051, B:11:0x0055, B:18:0x00ad, B:19:0x00ae, B:21:0x00b2, B:22:0x00b4, B:24:0x00b8, B:26:0x00c0, B:27:0x00c4, B:29:0x00e4, B:31:0x00f0, B:33:0x00fe, B:34:0x0100, B:38:0x011a, B:40:0x0122, B:41:0x0128, B:44:0x0135, B:45:0x0153, B:47:0x0178, B:48:0x0180, B:50:0x01a0, B:57:0x01d1, B:59:0x01d5, B:60:0x01db, B:61:0x01f0, B:63:0x02a1, B:64:0x02a5, B:56:0x01cb, B:35:0x0113, B:55:0x01ab, B:16:0x00ab, B:70:0x02d0, B:12:0x0056, B:15:0x0065), top: B:74:0x0042, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cb A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:7:0x0042, B:9:0x004d, B:10:0x0051, B:11:0x0055, B:18:0x00ad, B:19:0x00ae, B:21:0x00b2, B:22:0x00b4, B:24:0x00b8, B:26:0x00c0, B:27:0x00c4, B:29:0x00e4, B:31:0x00f0, B:33:0x00fe, B:34:0x0100, B:38:0x011a, B:40:0x0122, B:41:0x0128, B:44:0x0135, B:45:0x0153, B:47:0x0178, B:48:0x0180, B:50:0x01a0, B:57:0x01d1, B:59:0x01d5, B:60:0x01db, B:61:0x01f0, B:63:0x02a1, B:64:0x02a5, B:56:0x01cb, B:35:0x0113, B:55:0x01ab, B:16:0x00ab, B:70:0x02d0, B:12:0x0056, B:15:0x0065), top: B:74:0x0042, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01d5 A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:7:0x0042, B:9:0x004d, B:10:0x0051, B:11:0x0055, B:18:0x00ad, B:19:0x00ae, B:21:0x00b2, B:22:0x00b4, B:24:0x00b8, B:26:0x00c0, B:27:0x00c4, B:29:0x00e4, B:31:0x00f0, B:33:0x00fe, B:34:0x0100, B:38:0x011a, B:40:0x0122, B:41:0x0128, B:44:0x0135, B:45:0x0153, B:47:0x0178, B:48:0x0180, B:50:0x01a0, B:57:0x01d1, B:59:0x01d5, B:60:0x01db, B:61:0x01f0, B:63:0x02a1, B:64:0x02a5, B:56:0x01cb, B:35:0x0113, B:55:0x01ab, B:16:0x00ab, B:70:0x02d0, B:12:0x0056, B:15:0x0065), top: B:74:0x0042, inners: #1 }] */
    public static final InterfaceC6751NTv A00(Context context, Lifecycle lifecycle, InterfaceC6707NSb interfaceC6707NSb, AbstractC4296MJt abstractC4296MJt, AbstractC4297MJu abstractC4297MJu, C5239MkK c5239MkK, String str, Function0 function0, Function0 function1, 5zU r45, boolean z) {
        BenefitQuotaFetcher benefitQuotaFetcher;
        C5282Ml9 c5282Ml9;
        MHQ mhq;
        02y r1;
        Function1 function2;
        Function1 function3;
        C6563NMl c6563NMlA03;
        InterfaceC6751NTv interfaceC6751NTv;
        csz.A0o(context);
        csz.A0f(interfaceC6707NSb);
        c5239MkK.A03();
        if (A05 == null) {
            0sS.A0F("QuotaGateFactory", "createGate: no factory registered, returning NOOP gate");
            return C5006MfF.A00;
        }
        ThreadLocal threadLocal = A00;
        threadLocal.set(function0);
        ThreadLocal threadLocal2 = A02;
        threadLocal2.set(str);
        ThreadLocal threadLocal3 = A01;
        threadLocal3.set(Boolean.valueOf(z));
        ThreadLocal threadLocal4 = A03;
        threadLocal4.set(function1);
        try {
            if (C5340Mmk.A0A(abstractC4297MJu)) {
                C4338MLj c4338MLjA00 = MUF.A00(interfaceC6707NSb);
                synchronized (c4338MLjA00) {
                    benefitQuotaFetcher = (BenefitQuotaFetcher) c4338MLjA00.A01.get(abstractC4297MJu);
                    if (benefitQuotaFetcher == null) {
                        5tF r9 = 1dJ.A00(interfaceC6707NSb);
                        Fcd fcd = Fcd.A00;
                        7Bs.A17(1, r45, abstractC4297MJu, abstractC4296MJt);
                        benefitQuotaFetcher = new BenefitQuotaFetcher();
                        benefitQuotaFetcher.A01 = r9;
                        benefitQuotaFetcher.A0B = r45;
                        benefitQuotaFetcher.A03 = abstractC4297MJu;
                        benefitQuotaFetcher.A02 = abstractC4296MJt;
                        benefitQuotaFetcher.A00 = 30000L;
                        benefitQuotaFetcher.A05 = fcd;
                        N71 n71 = new N71();
                        n71.A00 = null;
                        3Bf r0 = Dhh.A0y(n71);
                        benefitQuotaFetcher.A06 = r0;
                        benefitQuotaFetcher.A07 = Dhg.A10((5Jf) null, r0);
                        benefitQuotaFetcher.A09 = -1L;
                        benefitQuotaFetcher.A04 = 4HW.A1B(false);
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        benefitQuotaFetcher.A01();
                        c4338MLjA00.A01 = Dhh.A0o(abstractC4297MJu, benefitQuotaFetcher, c4338MLjA00.A01);
                    }
                }
                if (benefitQuotaFetcher.A0B != r45) {
                    benefitQuotaFetcher.A0B = r45;
                }
                if (C5007MfG.A00 != null) {
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    Function0 function4 = (Function0) threadLocal.get();
                    String str2 = (String) threadLocal2.get();
                    C3916M4g c3916M4g = C3916M4g.A00;
                    02y r10 = 02y.A00(abstractC4296MJt, abstractC4297MJu);
                    M9P m9p = M9P.A00;
                    if (r10.equals(02y.A00(m9p, M9R.A00)) || r10.equals(02y.A00(m9p, M9S.A00))) {
                        mhq = MHQ.IMAGINE_INTENT_SCREEN;
                    } else {
                        if (r10.equals(02y.A00(M9Q.A00, M9T.A00))) {
                            mhq = MHQ.CHAT;
                        } else {
                            r1 = null;
                        }
                        K1K k1k = new K1K(85X.A00());
                        FbUserSession fbUserSessionA00 = 85X.A00();
                        csz.A0q(fbUserSessionA00, 0);
                        C4286MJj c4286MJj = new C4286MJj();
                        c4286MJj.A00 = 1Nf.A01(fbUserSessionA00);
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C6564NMm c6564NMmA05 = C6564NMm.A05(83);
                        if (r1 != null) {
                            function2 = (Function1) r1.first;
                            function3 = (Function1) r1.second;
                        } else {
                            function2 = null;
                            function3 = null;
                        }
                        NMQ nmq = new NMQ(k1k, abstractC4297MJu, c4286MJj, interfaceC6707NSb, str2, 5);
                        NMQ nmq2 = new NMQ(k1k, abstractC4297MJu, c4286MJj, interfaceC6707NSb, str2, 6);
                        if (!(abstractC4297MJu instanceof M9R) || (abstractC4297MJu instanceof M9S)) {
                            c6563NMlA03 = C6563NMl.A03(activity, 27);
                        } else {
                            c6563NMlA03 = null;
                        }
                        c5282Ml9 = new C5282Ml9(context, interfaceC6707NSb, abstractC4296MJt, c6564NMmA05, nmq, nmq2, c6563NMlA03, abstractC4297MJu instanceof M9T ? C6563NMl.A03(activity, 28) : null, C6570NMs.A00(activity, function4, 137), function2, function3);
                    }
                    String strA02 = C3916M4g.A02(abstractC4297MJu);
                    K1K k1k2 = new K1K(85X.A00());
                    1D6 r11 = new 1D6();
                    if (str2 != null) {
                        r11.put("source", str2);
                    }
                    if (strA02 != null) {
                        r11.put("quota_type", strA02);
                    }
                    1D6 r12 = r11.A06();
                    boolean zA1W = 001.A1W(mhq, MHQ.IMAGINE_INTENT_SCREEN);
                    r1 = 02y.A00(new L7L(13, k1k2, r12, zA1W), new NNQ(k1k2, r12, strA02, str2, 1, zA1W));
                    K1K k1k3 = new K1K(85X.A00());
                    FbUserSession fbUserSessionA01 = 85X.A00();
                    csz.A0q(fbUserSessionA01, 0);
                    C4286MJj c4286MJj2 = new C4286MJj();
                    c4286MJj2.A00 = 1Nf.A01(fbUserSessionA01);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C6564NMm c6564NMmA06 = C6564NMm.A05(83);
                    if (r1 != null) {
                        function2 = (Function1) r1.first;
                        function3 = (Function1) r1.second;
                    } else {
                        function2 = null;
                        function3 = null;
                    }
                    NMQ nmq3 = new NMQ(k1k3, abstractC4297MJu, c4286MJj2, interfaceC6707NSb, str2, 5);
                    NMQ nmq4 = new NMQ(k1k3, abstractC4297MJu, c4286MJj2, interfaceC6707NSb, str2, 6);
                    if (abstractC4297MJu instanceof M9R) {
                        c6563NMlA03 = C6563NMl.A03(activity, 27);
                    } else {
                        c6563NMlA03 = C6563NMl.A03(activity, 27);
                    }
                    c5282Ml9 = new C5282Ml9(context, interfaceC6707NSb, abstractC4296MJt, c6564NMmA06, nmq3, nmq4, c6563NMlA03, abstractC4297MJu instanceof M9T ? C6563NMl.A03(activity, 28) : null, C6570NMs.A00(activity, function4, 137), function2, function3);
                } else {
                    c5282Ml9 = new C5282Ml9(context, interfaceC6707NSb, abstractC4296MJt, C1655L8w.A01(44), null, null, null, null, null, null, null);
                }
                C4338MLj c4338MLjA01 = MUF.A00(interfaceC6707NSb);
                AtomicBoolean atomicBoolean = c4338MLjA01.A02;
                C4764MbH c4764MbH = new C4764MbH();
                c4764MbH.A01 = 10000L;
                c4764MbH.A00 = 3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                csz.A0i(atomicBoolean);
                BenefitQuotaGate benefitQuotaGate = new BenefitQuotaGate();
                benefitQuotaGate.A01 = benefitQuotaFetcher;
                benefitQuotaGate.A03 = c5282Ml9;
                benefitQuotaGate.A0C = r45;
                benefitQuotaGate.A02 = c4764MbH;
                benefitQuotaGate.A00 = abstractC4297MJu;
                benefitQuotaGate.A0A = atomicBoolean;
                benefitQuotaGate.A04 = 4HW.A1B(false);
                benefitQuotaGate.A08 = 4HW.A1B(false);
                benefitQuotaGate.A09 = 4HW.A1B(false);
                benefitQuotaGate.A05 = 4HW.A1B(false);
                benefitQuotaGate.A0B = new AtomicInteger(0);
                benefitQuotaGate.A06 = 4HW.A1B(false);
                benefitQuotaGate.A07 = 4HW.A1B(false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                1Xh r5 = 1XP.A00(interfaceC6707NSb);
                AtomicReference atomicReference = new AtomicReference(null);
                AtomicReference atomicReference2 = new AtomicReference(null);
                AtomicBoolean atomicBooleanA1B = 4HW.A1B(false);
                N14 n14 = new N14(context, r5, c4338MLjA01, benefitQuotaFetcher, benefitQuotaGate, atomicBooleanA1B, atomicReference);
                r5.A0F.add(n14);
                1Xh.A00(r5);
                n14.EM9(QJb.A1Z(r5.A0A));
                N15 n15 = new N15(context, r5, c4338MLjA01, benefitQuotaFetcher, benefitQuotaGate, 4HW.A1B(true), atomicBooleanA1B, atomicReference2, atomicReference);
                r5.A0E.add(n15);
                Boolean bool = (Boolean) threadLocal3.get();
                lifecycle.addObserver(new C5482Mqb(context, r5, n15, abstractC4297MJu, benefitQuotaFetcher, n14, benefitQuotaGate, c5282Ml9, bool != null ? bool.booleanValue() : false));
                interfaceC6751NTv = benefitQuotaGate;
            } else {
                interfaceC6751NTv = C5006MfF.A00;
            }
            threadLocal.remove();
            threadLocal2.remove();
            threadLocal3.remove();
            threadLocal4.remove();
            return interfaceC6751NTv;
        } catch (Throwable th) {
            threadLocal.remove();
            threadLocal2.remove();
            threadLocal3.remove();
            threadLocal4.remove();
            throw th;
        }
    }

    public final InterfaceC6751NTv A01(Context context, Lifecycle lifecycle, InterfaceC6707NSb interfaceC6707NSb, String str, Function0 function0, Function0 function1, 5zU r18) {
        if (interfaceC6707NSb == null) {
            0sS.A0F("QuotaGateFactory", "createImageGenGate: session is null, returning NOOP gate");
            return C5006MfF.A00;
        }
        return A00(context, lifecycle, interfaceC6707NSb, A04, M9R.A00, this, str, function0, function1, r18, false);
    }

    public final InterfaceC6751NTv A02(Context context, Lifecycle lifecycle, InterfaceC6707NSb interfaceC6707NSb, String str, Function0 function0, Function0 function1, 5zU r18, boolean z) {
        if (interfaceC6707NSb == null) {
            0sS.A0F("QuotaGateFactory", "createImagineVideoGate: session is null, returning NOOP gate");
            return C5006MfF.A00;
        }
        return A00(context, lifecycle, interfaceC6707NSb, A04, M9S.A00, this, str, function0, function1, r18, z);
    }

    public final void A03() {
        InterfaceC6747NTq interfaceC6747NTq;
        if (A05 == null) {
            try {
                Object obj = Class.forName("com.meta.metaai.shared.quota.impl.BenefitQuotaGate").getDeclaredField("Companion").get(null);
                if (!(obj instanceof InterfaceC6747NTq) || (interfaceC6747NTq = (InterfaceC6747NTq) obj) == null) {
                    return;
                }
                A05 = interfaceC6747NTq;
            } catch (ClassNotFoundException unused) {
                0sS.A0F("QuotaGateFactory", "tryRegisterDefaultImpl: com.meta.metaai.shared.quota.impl.BenefitQuotaGate not available, using NOOP");
            } catch (Exception e) {
                0sS.A0I("QuotaGateFactory", "tryRegisterDefaultImpl: failed to register", e);
            }
        }
    }
}
