package X;

import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcC implements Runnable {
    public static final String __redex_internal_original_name = "SAYTStateTracker$afterTextChanged$1$1";
    public final /* synthetic */ K3G A00;
    public final /* synthetic */ SuggestedReplyOpenTopSheetParams A01;
    public final /* synthetic */ ACu A02;
    public final /* synthetic */ HoB A03;

    public KcC(K3G k3g, SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams, ACu aCu, HoB hoB) {
        this.A01 = suggestedReplyOpenTopSheetParams;
        this.A02 = aCu;
        this.A00 = k3g;
        this.A03 = hoB;
    }

    @Override // java.lang.Runnable
    public final void run() {
        7rW r0;
        9rY r1;
        SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = this.A01;
        if (suggestedReplyOpenTopSheetParams != null) {
            7pu r4 = this.A02;
            7rW r2 = 7pu.A00(r4).A0a;
            if ((r2 == null || (r1 = (9rY) r2.A04.get("biim_suggest_as_you_type")) == null || !r1.A04) && (r0 = 7pu.A00(r4).A0a) != null) {
                Collection collectionValues = r0.A04.values();
                csz.A0a(collectionValues);
                if (!collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((9rY) it.next()).A04) {
                        }
                    }
                }
            }
            this.A03.FJZ(suggestedReplyOpenTopSheetParams, "biim_suggest_as_you_type");
            return;
        }
        this.A03.Dqo("biim_suggest_as_you_type");
    }
}
