package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KW6 implements Hm9 {
    public View A00;
    public FbUserSession A01;
    public ThreadKey A02;

    public void Dis(Context context, Bwn bwn) {
        boolean zA1Q = 18m.A1Q(context, bwn);
        if (bwn instanceof IsG) {
            String str = this.A01.A02;
            java.util.Map mapA15 = 7Bt.A15("thread_user_id", 4HW.A11(this.A02), 02y.A00("client_provided_page_id", str), 02y.A00("entry_point", 4HV.A00(117)), 02y.A00("on_toggle_save_complete", (Object) null));
            LinkedHashMap linkedHashMapA13 = 18k.A13();
            Boolean boolValueOf = Boolean.valueOf(zA1Q);
            if (4HX.A07(linkedHashMapA13, mapA15) < 0) {
                throw 4HW.A0h();
            }
            LinkedHashMap linkedHashMapA14 = 18k.A13();
            Iterator itA15 = 001.A15(linkedHashMapA13);
            while (itA15.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA15);
                4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, KC8.A00);
            }
            new V2k(boolValueOf, (Integer) null, "com.bloks.www.screen_query.MissedCallAutoResponseScreenQuery", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, 0L, zA1Q).FOc(context, Utr.A00.A01(context, 2C2.A00(this.A00), zA1Q), (ViM[]) Arrays.copyOf(new ViM[]{new T2p((T2u) null, (MigColorScheme) null, (Boolean) null, (Boolean) null, (Integer) null, false, false, false)}, zA1Q ? 1 : 0));
        }
    }
}
