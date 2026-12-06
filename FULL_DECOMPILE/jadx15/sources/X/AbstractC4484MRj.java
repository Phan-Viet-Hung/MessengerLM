package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MRj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4484MRj {
    public static final C3721Lxg A00(Uri uri, FbUserSession fbUserSession, 1PS r12, Message message, Ckh ckh, int i, int i2) {
        csz.A0q(ckh, 3);
        C3721Lxg c3721Lxg = new C3721Lxg();
        Lf3 lf3 = new Lf3(c3721Lxg, r12, 0);
        lf3.A03 = new String[]{"audioPlaybackControllerProvider", "audioPlaybackUri", "buttonBackgroundColor", "fbUserSession", "progressIndicatorColor"};
        BitSet bitSetA0y = Fv3.A0y(5);
        lf3.A02 = bitSetA0y;
        lf3.A01 = c3721Lxg;
        lf3.A00 = r12;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3721Lxg.A03 = fbUserSession;
        bitSetA0y.set(3);
        c3721Lxg.A02 = uri;
        bitSetA0y.set(1);
        c3721Lxg.A05 = ckh;
        bitSetA0y.set(0);
        c3721Lxg.A01 = i;
        bitSetA0y.set(4);
        c3721Lxg.A00 = i2;
        bitSetA0y.set(2);
        c3721Lxg.A04 = message;
        lf3.A1e(2J8.A07, 2132410395);
        lf3.A0I();
        3DF.A05(lf3.A02, lf3.A03, 5);
        lf3.A0B();
        C3721Lxg c3721Lxg2 = lf3.A01;
        csz.A0a(c3721Lxg2);
        return c3721Lxg2;
    }
}
