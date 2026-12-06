package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KW5 implements Hm9 {
    public View A00;
    public FbUserSession A01;
    public ThreadKey A02;

    public void Dis(Context context, Bwn bwn) {
        csz.A0o(bwn);
        if ((bwn instanceof IsF) && ((IsF) bwn).A00 == Avf.A06) {
            1JE.A0G(HrE.A00(this, 8), HqD.A0l(7Br.A0O(HqD.A0M(4HW.A11(this.A02)), new 1cj(IUn.class, "GetB2PCallConsentStatusQuery", (String) null, "fbandroid", KhH.A00, 780565428, 0, 3584795330L, 3584795330L, false)), this.A01), HqD.A0x());
        }
    }
}
