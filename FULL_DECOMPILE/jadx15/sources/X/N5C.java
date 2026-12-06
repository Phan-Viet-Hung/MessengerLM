package X;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5C implements InterfaceC6714NSi {
    public final /* synthetic */ 5Jf A00;

    public N5C(5Jf r1) {
        this.A00 = r1;
    }

    @Override // X.InterfaceC6714NSi
    public final void cancel() {
        this.A00.AUe((CancellationException) null);
    }
}
