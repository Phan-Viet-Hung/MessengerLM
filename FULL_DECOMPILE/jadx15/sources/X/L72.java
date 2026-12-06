package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class L72 implements 5yh {
    public final FbUserSession A00;

    public L72(FbUserSession fbUserSession) {
        csz.A0n(fbUserSession);
        this.A00 = fbUserSession;
    }

    public void A00(7OI r3, int i) {
        M0L m0l = (M0L) this;
        if (r3 == m0l.A01.A03) {
            Fv3.A1R(m0l.A00, i);
        }
    }

    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, 1Dh r8) {
        csz.A0n(fbSharedPreferences);
        csz.A0o(r8);
        7OI[] r5 = 7OI.values();
        ArrayList arrayListA0z = 001.A0z();
        for (7OI r1 : r5) {
            if (r1.A00().equals(r8)) {
                arrayListA0z.add(r1);
            }
        }
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            3lp.A00(new RunnableC6329NBe((7OI) it.next(), this, fbSharedPreferences, r8));
        }
    }
}
