package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* JADX INFO: renamed from: X.Kpu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface InterfaceC0804Kpu {
    void A7U(InterfaceC0659KnY interfaceC0659KnY);

    boolean DyI();

    void FtE(0YG r1, FbUserSession fbUserSession, AOx aOx, ThreadSummary threadSummary, AOv aOv, String str, String str2, String str3);

    void FtF(Integer num, String str);

    void FtG(0YG r1, FbUserSession fbUserSession, ThreadKey threadKey, Long l);

    void FtH(0YG r1, FbUserSession fbUserSession, AOx aOx, ThreadKey threadKey, MigColorScheme migColorScheme, UserKey userKey, AOv aOv, String str);

    void FtI(0YG r1, FbUserSession fbUserSession, HkQ hkQ, InterfaceC0658KnX interfaceC0658KnX, ThreadKey threadKey, String str, String str2, String str3);

    void FtJ(0YG r1, FbUserSession fbUserSession, AOx aOx, ThreadSummary threadSummary, UserKey userKey, AOv aOv, String str);

    void FtK(0YG r1, FbUserSession fbUserSession, ThreadSummary threadSummary, AOv aOv, Long l);

    void FtL(0YG r1, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, AOv aOv);

    void FtM(0YG r1, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str);

    void FtN(0YG r1, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str);

    void FtO(0YG r1, FbUserSession fbUserSession, AOx aOx, ThreadSummary threadSummary, String str);

    void FtP(0YG r1, FbUserSession fbUserSession, AOx aOx, ThreadKey threadKey, String str);

    void FtQ(0YG r1, FbUserSession fbUserSession, AOx aOx, ThreadSummary threadSummary);

    void FtR(0YG r1, FbUserSession fbUserSession, AOx aOx, ThreadSummary threadSummary, AOv aOv);
}
