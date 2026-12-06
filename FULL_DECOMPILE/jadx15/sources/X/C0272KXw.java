package X;

import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.KXw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0272KXw implements 655 {
    public JtD A00;

    public void Edf(Throwable th) {
        csz.A0n(th);
        0sS.A0H("BlockedPeopleFetcher", "Query to get a list blocked people failed", th);
        JtD jtD = this.A00;
        if (jtD != null) {
            jtD.A01(th);
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableList immutableList = (ImmutableList) obj;
        if (immutableList == null) {
            Edf(001.A0O("Null result from server"));
            return;
        }
        JtD jtD = this.A00;
        if (jtD != null) {
            jtD.A00(immutableList);
        }
    }
}
