package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRT {
    public static final boolean A00(NQZ nqz) {
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        OJw oJw = nqz instanceof OJw ? (OJw) nqz : null;
        return (nqz instanceof C2539LeN) || !(oJw == null || oJw.A03 || (threadSummary = oJw.A00) == null || (threadKey = threadSummary.A0e) == null || !threadKey.A1b());
    }
}
