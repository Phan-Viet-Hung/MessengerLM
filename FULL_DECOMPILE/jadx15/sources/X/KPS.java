package X;

import android.content.Context;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPS implements Hlt {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ MessengerQuickPromotionViewModel A02;
    public final /* synthetic */ String A03;

    public KPS(Context context, 19I r2, MessengerQuickPromotionViewModel messengerQuickPromotionViewModel, String str) {
        this.A02 = messengerQuickPromotionViewModel;
        this.A03 = str;
        this.A00 = context;
        this.A01 = r2;
    }

    public final void onDismiss() {
        ((7cP) 19I.A0F(this.A01)).A05(this.A00, this.A02.A02, this.A03, (List) null, (java.util.Map) null);
    }
}
