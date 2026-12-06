package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N18 implements NTQ {
    public final /* synthetic */ C1795LFn A00;

    public N18(C1795LFn c1795LFn) {
        this.A00 = c1795LFn;
    }

    @Override // X.NTQ
    public boolean AXk() {
        this.A00.A03.ErQ();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NTQ
    public void Dig(MQG mqg, boolean z) throws 0S4 {
        String str;
        MNG mng = mqg.A01;
        if (mng == null || (str = mng.A00) == null) {
            return;
        }
        long j = Long.parseLong(str);
        C1795LFn c1795LFn = this.A00;
        FbUserSessionImpl fbUserSessionImpl = c1795LFn.A00;
        if (fbUserSessionImpl == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        ThreadKey threadKeyA0R = ThreadKey.A0R(j, Long.parseLong(fbUserSessionImpl.A02));
        HoA hoA = c1795LFn.A02;
        if (hoA != null) {
            if (c1795LFn.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            hoA.E8g(c1795LFn.requireContext(), 7HZ.A04, threadKeyA0R, (Long) null, (String) null, z);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NTQ
    public void Dii() throws 0S4 {
        String string;
        C1795LFn c1795LFn = this.A00;
        HoA hoA = c1795LFn.A02;
        if (hoA != null) {
            FbUserSession fbUserSession = c1795LFn.A00;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            Context contextRequireContext = c1795LFn.requireContext();
            Bundle bundle = ((Fragment) c1795LFn).mArguments;
            hoA.E8y(contextRequireContext, (bundle == null || (string = bundle.getString("arg_entry_point")) == null) ? null : 7HZ.valueOf(string), fbUserSession);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NTQ
    public void Dij() throws 0S4 {
        String string;
        C1795LFn c1795LFn = this.A00;
        HoA hoA = c1795LFn.A02;
        if (hoA != null) {
            FbUserSession fbUserSession = c1795LFn.A00;
            if (fbUserSession == null) {
                18k.A1I();
            } else {
                c1795LFn.requireContext();
                5KX r2 = c1795LFn.A01;
                if (r2 != null) {
                    Bundle bundle = ((Fragment) c1795LFn).mArguments;
                    hoA.E8r((bundle == null || (string = bundle.getString("arg_entry_point")) == null) ? null : 7HZ.valueOf(string), fbUserSession, r2);
                    return;
                }
                csz.A0x("contentViewManager");
            }
            throw 0S4.createAndThrow();
        }
    }
}
