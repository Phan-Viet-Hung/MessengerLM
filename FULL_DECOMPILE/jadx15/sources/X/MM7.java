package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotSearchService;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MM7 {
    public FbUserSession A00;
    public UgcAiBotPickerFetchSectionService A01;
    public UgcAiBotPickerFetchService A02;
    public UgcAiBotSearchService A03;

    public final 1fT A00(Context context, LifecycleOwner lifecycleOwner) {
        csz.A0q(lifecycleOwner, 1);
        1wR r5 = new 1wR(new NI9(context, this, null, 1));
        1F2 r4 = Fv5.A17(lifecycleOwner);
        5FY r3 = 1wI.A01;
        QJa qJa = QJa.A00;
        return 1wL.A02(new C2505LdG(qJa, qJa, true, false), r4, r5, r3);
    }
}
