package X;

import android.content.Context;
import com.meta.metaai.shared.quota.impl.BenefitQuotaFetcher;
import com.meta.metaai.shared.quota.impl.BenefitQuotaGate;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N14 implements 53G {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 1Xh A01;
    public final /* synthetic */ C4338MLj A02;
    public final /* synthetic */ BenefitQuotaFetcher A03;
    public final /* synthetic */ BenefitQuotaGate A04;
    public final /* synthetic */ AtomicBoolean A05;
    public final /* synthetic */ AtomicReference A06;

    public N14(Context context, 1Xh r2, C4338MLj c4338MLj, BenefitQuotaFetcher benefitQuotaFetcher, BenefitQuotaGate benefitQuotaGate, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.A06 = atomicReference;
        this.A05 = atomicBoolean;
        this.A01 = r2;
        this.A02 = c4338MLj;
        this.A03 = benefitQuotaFetcher;
        this.A04 = benefitQuotaGate;
        this.A00 = context;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public void EM9(Set set) {
        boolean z;
        boolean z2;
        boolean z3;
        csz.A0q(set, 0);
        Set set2 = (Set) this.A06.getAndSet(set);
        if (set2 != null) {
            if (!set2.equals(set)) {
                this.A05.set(true);
            }
            if (!set.isEmpty()) {
                z = this.A01.A0O.get() != null;
            }
            if (!set.isEmpty()) {
                if (set2.isEmpty()) {
                    z2 = set.isEmpty() ? false : true;
                }
                if (!set2.isEmpty()) {
                    z3 = 1F8.A02(set2, set).isEmpty() ? false : true;
                }
                if (!z2 && !z3) {
                    if (!z) {
                        return;
                    }
                }
            } else if (!z) {
                return;
            }
            this.A02.A02.set(false);
            this.A03.A09 = -1L;
            this.A04.A05(this.A00, true);
        }
    }
}
