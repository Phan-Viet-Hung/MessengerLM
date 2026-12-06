package X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY4 implements 655 {
    public final /* synthetic */ 2lT A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ 2UQ A02;
    public final /* synthetic */ String A03;

    public KY4(2lT r1, ThreadKey threadKey, 2UQ r3, String str) {
        this.A01 = threadKey;
        this.A00 = r1;
        this.A02 = r3;
        this.A03 = str;
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        ThreadKey threadKey = this.A01;
        if (threadKey != null) {
            2lT.A0E(this.A00, threadKey, this.A02, this.A03);
        } else {
            0sS.A0O(18j.A00(13), th, "Failed to resolve thread key for close connection item (e2ee-aware)");
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ThreadKey threadKey = (ThreadKey) obj;
        if (threadKey == null && (threadKey = this.A01) == null) {
            0sS.A0F(18j.A00(13), "Failed to resolve thread key for close connection item (e2ee-aware)");
        } else {
            2lT.A0E(this.A00, threadKey, this.A02, this.A03);
        }
    }
}
