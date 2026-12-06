package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KWh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0231KWh implements 2r7 {
    public FbUserSession A00;
    public MigColorScheme A01;

    public /* bridge */ /* synthetic */ 1Jx FVy(1PS r10, Object obj, Object obj2) {
        7lF r11 = (7lF) obj;
        csz.A0o(r11);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        String str = r11.A05;
        String str2 = r11.A02;
        String str3 = r11.A04;
        String str4 = r11.A03;
        View.OnClickListener onClickListener = r11.A01;
        View.OnClickListener onClickListener2 = r11.A00;
        csz.A0n(fbUserSession);
        csz.A0o(migColorScheme);
        IzE izE = new IzE();
        izE.A02 = fbUserSession;
        izE.A03 = migColorScheme;
        izE.A07 = str;
        izE.A04 = str2;
        izE.A06 = str3;
        izE.A05 = str4;
        izE.A01 = onClickListener;
        izE.A00 = onClickListener2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return izE;
    }
}
