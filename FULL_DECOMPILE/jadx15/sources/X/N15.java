package X;

import android.content.Context;
import com.meta.metaai.shared.quota.impl.BenefitQuotaFetcher;
import com.meta.metaai.shared.quota.impl.BenefitQuotaGate;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N15 implements ViK {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 1Xh A01;
    public final /* synthetic */ C4338MLj A02;
    public final /* synthetic */ BenefitQuotaFetcher A03;
    public final /* synthetic */ BenefitQuotaGate A04;
    public final /* synthetic */ AtomicBoolean A05;
    public final /* synthetic */ AtomicBoolean A06;
    public final /* synthetic */ AtomicReference A07;
    public final /* synthetic */ AtomicReference A08;

    public N15(Context context, 1Xh r2, C4338MLj c4338MLj, BenefitQuotaFetcher benefitQuotaFetcher, BenefitQuotaGate benefitQuotaGate, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicReference atomicReference, AtomicReference atomicReference2) {
        this.A06 = atomicBoolean;
        this.A07 = atomicReference;
        this.A08 = atomicReference2;
        this.A01 = r2;
        this.A05 = atomicBoolean2;
        this.A02 = c4338MLj;
        this.A03 = benefitQuotaFetcher;
        this.A04 = benefitQuotaGate;
        this.A00 = context;
    }

    public final void EQI() {
        if (this.A06.compareAndSet(true, false)) {
            this.A07.set(this.A08.get());
            return;
        }
        Set set = (Set) this.A08.get();
        Object andSet = this.A07.getAndSet(set);
        if (set == null || set.isEmpty()) {
            return;
        }
        Object obj = this.A01.A0O.get();
        AtomicBoolean atomicBoolean = this.A05;
        if (obj != null) {
            atomicBoolean.getAndSet(false);
        } else if (atomicBoolean.getAndSet(false) && !set.equals(andSet) && this.A02.A02.get()) {
            return;
        }
        this.A02.A02.set(false);
        this.A03.A09 = -1L;
        this.A04.A05(this.A00, true);
    }
}
