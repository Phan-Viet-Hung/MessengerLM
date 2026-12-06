package X;

import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZY implements Runnable {
    public static final String __redex_internal_original_name = "OpenChatCreationScreenFragment$submissionTimeoutRunnable$1";
    public final /* synthetic */ I11 A00;

    public KZY(I11 i11) {
        this.A00 = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CommunityCreationStatus communityCreationStatus;
        I11 i11 = this.A00;
        i11.A07 = null;
        if (i11.A0C) {
            i11.A0C = false;
            i11.A0D = true;
        } else {
            CommunityCreationState communityCreationState = i11.A04;
            if (communityCreationState == null || (communityCreationStatus = communityCreationState.A01) == null) {
                communityCreationStatus = CommunityCreationStatus.A04;
            }
            if (communityCreationStatus != CommunityCreationStatus.A05) {
                return;
            } else {
                i11.A0F = true;
            }
        }
        I11.A08(i11);
    }
}
