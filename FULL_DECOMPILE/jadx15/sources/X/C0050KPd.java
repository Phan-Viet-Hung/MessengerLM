package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.KPd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0050KPd implements InterfaceC0805Kpv {
    public Context A00;
    public FbUserSession A01;
    public 19I A02;
    public JtK A03;
    public 0V3 A04;

    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) {
        1rX r2 = HqC.A0e(this.A02);
        JtK jtK = this.A03;
        if (r2.A04(jtK.A00()).A03()) {
            jtK.A00 = 0Rv.A0C;
            jtK.A01(JEJ.A03);
            return;
        }
        K1v k1v = (K1v) this.A04.getValue();
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKeyA00 = jtK.A00();
        J3v j3v = jtK.A01;
        k1v.A01(fbUserSession, threadKeyA00, j3v.A04, JEJ.A03);
        j3v.A1q();
    }
}
