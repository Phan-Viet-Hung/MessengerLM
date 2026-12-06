package X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import java.util.List;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MRd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4478MRd {
    public static final C2405LbS A00(List list, List list2, List list3, java.util.Map map, int i) {
        MsgrQuicksnapArchive msgrQuicksnapArchive;
        String str = (String) QJb.A13(list, i);
        if (str != null) {
            msgrQuicksnapArchive = (MsgrQuicksnapArchive) map.get(str);
            if (msgrQuicksnapArchive == null) {
                msgrQuicksnapArchive = (MsgrQuicksnapArchive) QJb.A13(list3, list2.indexOf(str));
            }
        } else {
            msgrQuicksnapArchive = null;
        }
        if (i < 0) {
            i = 0;
        }
        Set setA1Z = QJb.A1Z(QJb.A1S(list, i));
        csz.A0f(setA1Z);
        C2405LbS c2405LbS = new C2405LbS();
        c2405LbS.A01 = str;
        c2405LbS.A00 = msgrQuicksnapArchive;
        c2405LbS.A02 = setA1Z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2405LbS;
    }
}
