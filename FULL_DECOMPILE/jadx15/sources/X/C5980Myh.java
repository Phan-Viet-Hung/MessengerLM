package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.Myh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5980Myh implements Hna {
    public View A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public MigColorScheme A03;
    public 5Os A04;
    public String A05;
    public String A06;

    public void Eoz(1PS r11, 5Du r12, H8b h8b, BFb bFb) {
        csz.A0n(r11);
        C5226Mk5 c5226Mk5 = (C5226Mk5) 195.A02(131304);
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A02;
        C5226Mk5.A01(EnumC4236MHl.LONG_PRESS_MENU, EnumC4233MHi.LONG_PRESS_MENU, fbUserSession, threadKey, c5226Mk5, null, null);
        0YG r3 = this.A04.EHM();
        if (r3 == null || r3.A0B) {
            return;
        }
        Activity activity = r3.A05.A00;
        if (activity == null || !activity.isFinishing()) {
            Activity activity2 = r3.A05.A00;
            if ((activity2 == null || !activity2.isDestroyed()) && (r3.A05.A00 instanceof FragmentActivity)) {
                Fv7.A0i().A7G(r11.A0B, r3, 7HZ.A0w, fbUserSession, threadKey, C6571NMt.A02(r3, r11, this, 19), C6566NMo.A07(104));
            }
        }
    }

    public /* synthetic */ void Ep1(View view, 1PS r2, 5Du r3, H8b h8b, BFb bFb) {
        6bS.A00(r2, r3, h8b, this, bFb);
    }

    public void Ep3(FbUserSession fbUserSession, 1PS r12, BFb bFb) {
        csz.A0n(fbUserSession);
        C5226Mk5 c5226Mk5 = (C5226Mk5) 195.A02(131304);
        ThreadKey threadKey = this.A02;
        c5226Mk5.A02(EnumC4236MHl.LONG_PRESS_MENU, EnumC4233MHi.LONG_PRESS_MENU, fbUserSession, threadKey, null, null, 0SF.A0b(this.A05, Fv2.A00(230)));
    }
}
