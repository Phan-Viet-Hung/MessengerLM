package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.KQy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0096KQy implements Q9h {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ K5J A01;
    public final /* synthetic */ FeedbackPage A02;
    public final /* synthetic */ boolean A03;

    public C0096KQy(FbUserSession fbUserSession, K5J k5j, FeedbackPage feedbackPage, boolean z) {
        this.A03 = z;
        this.A01 = k5j;
        this.A00 = fbUserSession;
        this.A02 = feedbackPage;
    }

    public final void onClick(View view) {
        K5J k5j;
        if (this.A03 || (k5j = this.A01) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A02.A00;
        csz.A0a(immutableList);
        K5J.A01(fbUserSession, k5j, immutableList, false);
    }
}
