package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kaz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0352Kaz implements Runnable {
    public static final String __redex_internal_original_name = "ThreadDetailsSharedContentLoadCoordinator$start$1$loadTimeout$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ HtP A01;

    public RunnableC0352Kaz(HtP htP, int i) {
        this.A01 = htP;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        HtP htP = this.A01;
        int i = this.A00;
        synchronized (htP) {
            Integer num = htP.A02;
            if (num != null && num.intValue() == i && htP.A04 == this) {
                QJa qJa = htP.A06;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                HtP.A00(htP);
                if (18m.A1b(htP.A08)) {
                    Function1 function1 = htP.A0A;
                    Integer numValueOf = Integer.valueOf(i);
                    if (18n.A1W(numValueOf, function1)) {
                        htP.A0B.invoke(numValueOf, qJa);
                    }
                }
            }
        }
    }
}
