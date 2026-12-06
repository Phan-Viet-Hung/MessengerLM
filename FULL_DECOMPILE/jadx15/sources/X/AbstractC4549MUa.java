package X;

import android.app.Application;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MUa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4549MUa {
    public static final MO3 A00(MC9 mc9) {
        Drawable drawable;
        Application applicationA00 = 0ZN.A00();
        FbUserSession fbUserSessionA00 = 85X.A00();
        Integer num = null;
        if (!18k.A1Y(1B2.A09(), 36310503941866462L) || mc9 == MC9.ICON || mc9 == MC9.PROFILE_PIC) {
            return null;
        }
        API apiCVT = new 5HE(fbUserSessionA00).CVT(applicationA00, AQE.valueOf(mc9.name()));
        if (apiCVT != null) {
            drawable = apiCVT.A00;
            num = apiCVT.A06;
        } else {
            drawable = null;
        }
        MO3 mo3 = new MO3();
        mo3.A00 = drawable;
        mo3.A01 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mo3;
    }
}
