package X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.KVr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0217KVr implements 0Iw {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C0217KVr(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public void EzR(Context context, Intent intent, 0Md r10) {
        int iA00;
        int i;
        switch (this.$t) {
            case 0:
                iA00 = 0BS.A00(1730262598);
                K3G.A01((FbUserSession) this.A00, (K3G) this.A01);
                i = 172203605;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                iA00 = 0BS.A00(285839084);
                csz.A0q(intent, 1);
                I1J i1j = (I1J) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(18j.A00(39));
                if (parcelableArrayListExtra != null && parcelableArrayListExtra.contains(i1j.A0C)) {
                    4uo r2 = (4uo) 19I.A0F(i1j.A0b);
                    ThreadKey threadKey = i1j.A0C;
                    if (threadKey == null) {
                        throw 001.A0P();
                    }
                    7Bs.A0M(fbUserSession, r2, threadKey, "GroupRequestsFragment").A03(new KKH(i1j, 1));
                }
                i = -1796307357;
                break;
            default:
                iA00 = 18l.A05(intent, -606424664);
                Parcelable parcelableExtra = intent.getParcelableExtra("updated_user");
                if (parcelableExtra != null && parcelableExtra.equals(this.A00)) {
                    ((InterfaceC0677Knq) this.A01).G4Y();
                }
                i = -1267038997;
                break;
        }
        0BS.A01(i, iA00);
    }
}
