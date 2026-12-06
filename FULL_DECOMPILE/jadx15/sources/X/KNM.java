package X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNM implements InterfaceC0791Kpg {
    public final /* synthetic */ KNJ A00;
    public final /* synthetic */ I0i A01;

    public KNM(KNJ knj, I0i i0i) {
        this.A01 = i0i;
        this.A00 = knj;
    }

    @Override // X.InterfaceC0791Kpg
    public void EP6(ThreadSummary threadSummary) {
        this.A01.A0E = null;
        KNJ.A00(threadSummary, this.A00, true);
    }

    @Override // X.InterfaceC0791Kpg
    public void ERw() {
        I0i i0i = this.A01;
        i0i.A0E = null;
        i0i.A0J = false;
    }

    @Override // X.InterfaceC0791Kpg
    public void EdK() {
        ERw();
        I0i i0i = this.A01;
        if (i0i.isAdded()) {
            ANR.A17(i0i.requireContext(), 2132021640, 0);
        }
    }

    @Override // X.InterfaceC0791Kpg
    public void Eua(Runnable runnable) {
        this.A01.A0E = runnable;
    }
}
