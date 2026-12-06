package X;

import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.meta.metaai.shared.quota.impl.BenefitQuotaFetcher;
import com.meta.metaai.shared.quota.impl.BenefitQuotaGate;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5482Mqb implements DefaultLifecycleObserver {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 1Xh A01;
    public final /* synthetic */ ViK A02;
    public final /* synthetic */ AbstractC4297MJu A03;
    public final /* synthetic */ BenefitQuotaFetcher A04;
    public final /* synthetic */ N14 A05;
    public final /* synthetic */ BenefitQuotaGate A06;
    public final /* synthetic */ C5282Ml9 A07;
    public final /* synthetic */ boolean A08;

    public C5482Mqb(Context context, 1Xh r2, ViK viK, AbstractC4297MJu abstractC4297MJu, BenefitQuotaFetcher benefitQuotaFetcher, N14 n14, BenefitQuotaGate benefitQuotaGate, C5282Ml9 c5282Ml9, boolean z) {
        this.A06 = benefitQuotaGate;
        this.A08 = z;
        this.A04 = benefitQuotaFetcher;
        this.A03 = abstractC4297MJu;
        this.A01 = r2;
        this.A00 = context;
        this.A05 = n14;
        this.A02 = viK;
        this.A07 = c5282Ml9;
    }

    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    public void onDestroy(LifecycleOwner lifecycleOwner) {
        1Xh r2 = this.A01;
        r2.A0F.remove(this.A05);
        r2.A0E.remove(this.A02);
        C5282Ml9.A02(this.A07);
    }

    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x00be  */
    public void onResume(LifecycleOwner lifecycleOwner) throws 0Up {
        C4401MOc c4401MOc;
        Object obj;
        BenefitQuotaGate benefitQuotaGate = this.A06;
        AtomicBoolean atomicBoolean = benefitQuotaGate.A04;
        5Jf r0 = benefitQuotaGate.A0D;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        benefitQuotaGate.A0D = null;
        atomicBoolean.set(false);
        if (this.A08) {
            return;
        }
        this.A04.A02();
        if (!this.A03.equals(M9T.A00) && !benefitQuotaGate.A09.get()) {
            InterfaceC6694NRo interfaceC6694NRo = (InterfaceC6694NRo) benefitQuotaGate.A01.A07.getValue();
            if (interfaceC6694NRo instanceof N72) {
                c4401MOc = ((N72) interfaceC6694NRo).A00;
            } else {
                if (interfaceC6694NRo instanceof N71) {
                    c4401MOc = ((N71) interfaceC6694NRo).A00;
                    if (c4401MOc != null) {
                        BenefitQuotaFetcher benefitQuotaFetcher = benefitQuotaGate.A01;
                        if (benefitQuotaFetcher.A0A == null || SystemClock.elapsedRealtime() - benefitQuotaFetcher.A08 > benefitQuotaFetcher.A00) {
                        }
                    }
                    obj = M9W.A00;
                } else {
                    if (!(interfaceC6694NRo instanceof N70) && !(interfaceC6694NRo instanceof N73)) {
                        throw 18k.A1A();
                    }
                    obj = M9V.A00;
                }
                if (obj instanceof M9U) {
                    BenefitQuotaGate.A00(((M9U) obj).A00, benefitQuotaGate, null);
                } else if (!(obj instanceof M9V)) {
                    if (obj instanceof M9W) {
                        throw 18k.A1A();
                    }
                    5zU r1 = benefitQuotaGate.A0C;
                    3CK r2 = 1GE.A00;
                    benefitQuotaGate.A0D = 1G9.A04(1vc.A00, new NHq(null, benefitQuotaGate, null, 7, true), r1);
                }
            }
            if (!c4401MOc.A00.A04) {
                M9U m9u = new M9U();
                m9u.A00 = c4401MOc;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = m9u;
            } else {
                obj = M9V.A00;
            }
            if (obj instanceof M9U) {
                BenefitQuotaGate.A00(((M9U) obj).A00, benefitQuotaGate, null);
            } else if (!(obj instanceof M9V)) {
                if (obj instanceof M9W) {
                    throw 18k.A1A();
                }
                5zU r3 = benefitQuotaGate.A0C;
                3CK r4 = 1GE.A00;
                benefitQuotaGate.A0D = 1G9.A04(1vc.A00, new NHq(null, benefitQuotaGate, null, 7, true), r3);
            }
        }
        AtomicReference atomicReference = this.A01.A0O;
        boolean z = false;
        if (atomicReference.get() != null) {
            z = true;
            atomicReference.set(null);
        }
        benefitQuotaGate.A05(this.A00, z);
    }

    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
