package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* JADX INFO: renamed from: X.MYj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4661MYj {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FragmentActivity A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ Bi5 A05;

    public C4661MYj(Context context, FragmentActivity fragmentActivity, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Bi5 bi5) {
        this.A00 = context;
        this.A05 = bi5;
        this.A01 = fragmentActivity;
        this.A02 = fbUserSession;
        this.A03 = threadKey;
        this.A04 = threadSummary;
    }
}
