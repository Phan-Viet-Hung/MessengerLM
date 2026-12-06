package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MRv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4495MRv {
    public static final void A00(Context context, Fragment fragment, FbUserSession fbUserSession, MigColorScheme migColorScheme, Function0 function0, long j) {
        18n.A1B(fbUserSession, context, migColorScheme, fragment);
        19I r7 = 19h.A00(131416);
        Integer num = 0Rv.A0C;
        0V3 r9 = C1617L7k.A02(num, fbUserSession, 141);
        0V3 r1 = L75.A03(num, 151);
        0V3 r8 = C1617L7k.A02(num, context, 142);
        r1.getValue();
        HvU hvU = new HvU(context, migColorScheme);
        hvU.A0L(2132033231);
        hvU.A03(2132033230);
        hvU.A0F(DialogInterfaceOnClickListenerC5379MnP.A00, 2132033298);
        hvU.A0G(new DialogInterfaceOnClickListenerC5372MnI(context, fragment, fbUserSession, r7, r8, r9, function0, j), 2132033229);
        Fv4.A12(hvU);
    }
}
