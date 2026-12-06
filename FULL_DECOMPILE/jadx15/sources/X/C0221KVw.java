package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dogfooding.ui.bottomsheet.DogfoodingAssistantBottomSheetActivity;

/* JADX INFO: renamed from: X.KVw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0221KVw implements 779 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ DogfoodingAssistantBottomSheetActivity A02;
    public final /* synthetic */ 5vJ A03;

    public C0221KVw(Context context, FbUserSession fbUserSession, DogfoodingAssistantBottomSheetActivity dogfoodingAssistantBottomSheetActivity, 5vJ r4) {
        this.A02 = dogfoodingAssistantBottomSheetActivity;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = r4;
    }

    public /* bridge */ /* synthetic */ 1Jx FVx(1PS r5, Object obj) {
        QN9 qn9 = (QN9) obj;
        csz.A0o(qn9);
        return DogfoodingAssistantBottomSheetActivity.A1H(this.A00, this.A01, this.A02, qn9, this.A03);
    }

    public 1Jx FWC(1PS r6) {
        csz.A0n(r6);
        QN9 qn9A00 = QN9.A00();
        return DogfoodingAssistantBottomSheetActivity.A1H(this.A00, this.A01, this.A02, qn9A00, this.A03);
    }
}
