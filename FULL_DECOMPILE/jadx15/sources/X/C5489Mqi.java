package X;

import androidx.lifecycle.Observer;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5489Mqi implements Observer {
    public final int $t;
    public final Object A00;

    public C5489Mqi(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws 0S4 {
        switch (this.$t) {
            case 0:
                MII mii = (MII) obj;
                csz.A0n(mii);
                C3871M1d c3871M1d = (C3871M1d) this.A00;
                if (mii instanceof C3831LzT) {
                    FbUserSession fbUserSession = c3871M1d.A02;
                    List list = ((C3831LzT) mii).A00;
                    MigColorScheme migColorScheme = c3871M1d.A08;
                    String str = c3871M1d.A0A;
                    String str2 = c3871M1d.A0B;
                    ThreadKey threadKey = c3871M1d.A07;
                    4HX.A1O(fbUserSession, migColorScheme, str);
                    csz.A0h(str2);
                    C2993Llt c2993Llt = new C2993Llt();
                    c2993Llt.A00 = fbUserSession;
                    c2993Llt.A05 = list;
                    c2993Llt.A02 = migColorScheme;
                    c2993Llt.A03 = str;
                    c2993Llt.A04 = str2;
                    c2993Llt.A01 = threadKey;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    LithoView lithoView = c3871M1d.A05;
                    if (lithoView != null) {
                        lithoView.A11(c2993Llt);
                        return;
                    }
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                if (001.A1V(obj)) {
                    Fv3.A1W(this.A00);
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Boolean bool = (Boolean) obj;
                C1789LFg c1789LFg = (C1789LFg) this.A00;
                int i = C1789LFg.A0K;
                LithoView lithoView2 = c1789LFg.A03;
                if (lithoView2 != null) {
                    long j = C3328LrI.A04;
                    MigColorScheme migColorScheme2 = c1789LFg.A05;
                    if (migColorScheme2 == null) {
                        csz.A0x("userColorScheme");
                        throw 0S4.createAndThrow();
                    }
                    FbUserSession fbUserSession2 = c1789LFg.A02;
                    if (fbUserSession2 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    C4623MWx c4623MWx = c1789LFg.A0H;
                    csz.A0p(bool);
                    boolean zBooleanValue = bool.booleanValue();
                    csz.A0f(c4623MWx);
                    C3328LrI c3328LrI = new C3328LrI();
                    c3328LrI.A01 = migColorScheme2;
                    c3328LrI.A00 = fbUserSession2;
                    c3328LrI.A02 = c4623MWx;
                    c3328LrI.A03 = zBooleanValue;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView2.A12(c3328LrI);
                    return;
                }
                return;
            case 3:
                csz.A0n(obj);
                Fv3.A1Y(this.A00, obj);
                return;
            default:
                csz.A0n(obj);
                csz.A0x("logger");
                throw 0S4.createAndThrow();
        }
    }
}
