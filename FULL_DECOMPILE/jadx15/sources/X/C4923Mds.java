package X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.Mds, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4923Mds {
    public static final void A00(Context context, 3FW r14, FbUserSession fbUserSession, NSG nsg, eSf esf, User user, String str, int i) {
        190.A03(82008);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        19I r7 = 1EB.A00(context, 116078);
        Resources resources = (Resources) 195.A02(163871);
        190.A03(98853);
        HvU hvUA03 = 7lj.A03(context, migColorSchemeA0H);
        hvUA03.A0O(resources.getString(2132025736));
        hvUA03.A0C(4HW.A0y(resources, user.A0b.A02(), 23E.A05(fbUserSession) ? 2132025749 : 2132025735));
        hvUA03.A0J(new DialogInterfaceOnClickListenerC5371MnH(r14, fbUserSession, r7, nsg, esf, user, str, i), resources.getString(2132025734));
        hvUA03.A0H(new DialogInterfaceOnClickListenerC5370MnG(r14, fbUserSession, r7, nsg, user, str, i), resources.getString(2132025733));
        hvUA03.A04(new DialogInterfaceOnCancelListenerC5365MnB(r14, fbUserSession, r7, nsg, user, str, i));
        hvUA03.A0E();
    }
}
