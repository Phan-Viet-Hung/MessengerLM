package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotSearchService;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRE {
    public static final MM7 A00(Object obj) {
        FbUserSession fbUserSessionA0D = Fv3.A0D(obj);
        MM7 mm7 = new MM7();
        mm7.A00 = fbUserSessionA0D;
        mm7.A02 = (UgcAiBotPickerFetchService) 190.A03(213339);
        mm7.A01 = (UgcAiBotPickerFetchSectionService) 190.A03(213338);
        mm7.A03 = (UgcAiBotSearchService) 190.A03(213340);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mm7;
    }
}
