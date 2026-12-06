package X;

import android.content.Context;
import com.facebook.friending.messenger.MessengerQPMoreDetailsActivity;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbL implements Runnable {
    public static final String __redex_internal_original_name = "MessengerQPMoreDetailsActivity$deleteFriendRequest$2$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MessengerQPMoreDetailsActivity A01;
    public final /* synthetic */ 1PS A02;

    public KbL(Context context, MessengerQPMoreDetailsActivity messengerQPMoreDetailsActivity, 1PS r3) {
        this.A01 = messengerQPMoreDetailsActivity;
        this.A02 = r3;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessengerQPMoreDetailsActivity.A1H(this.A02, this.A00.getString(2132036335));
    }
}
