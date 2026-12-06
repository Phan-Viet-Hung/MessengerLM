package X;

import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO5 {
    public LruCache A00;
    public FbUserSession A01;
    public 0MK A02;

    public final C2495Ld6 A00(String str) {
        csz.A0n(str);
        C2369Las c2369Las = (C2369Las) this.A00.get(str);
        if (c2369Las != null) {
            long jA08 = 002.A08();
            18l.A1N(this.A02);
            if (jA08 - c2369Las.A00 < 18k.A0J(18l.A0M(this.A01), 72621171065619045L)) {
                return c2369Las.A01;
            }
            this.A00.remove(str);
        }
        return null;
    }

    public final void A01(C2495Ld6 c2495Ld6) {
        String strValueOf;
        csz.A0n(c2495Ld6);
        ThreadKey threadKey = c2495Ld6.A0B;
        if (threadKey.A1C()) {
            strValueOf = c2495Ld6.A0D;
            if (strValueOf == null) {
                throw 001.A0Q("cache item id should not be null");
            }
        } else {
            strValueOf = String.valueOf(threadKey.A02);
        }
        LruCache lruCache = this.A00;
        long jA08 = 002.A08();
        C2369Las c2369Las = new C2369Las();
        c2369Las.A01 = c2495Ld6;
        c2369Las.A00 = jA08;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lruCache.put(strValueOf, c2369Las);
    }

    public final void A02(List list) {
        csz.A0n(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A01((C2495Ld6) it.next());
        }
    }
}
