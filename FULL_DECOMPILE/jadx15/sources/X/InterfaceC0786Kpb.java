package X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: X.Kpb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface InterfaceC0786Kpb {
    ListenableFuture ApQ(FbUserSession fbUserSession, PEn pEn, UserKey userKey);

    ListenableFuture ApR(FbUserSession fbUserSession, ThreadSummary threadSummary, ImmutableList immutableList);

    ListenableFuture ApS(FbUserSession fbUserSession, PEn pEn, ImmutableList immutableList);

    LiveData Apk(FbUserSession fbUserSession, UserKey userKey);
}
