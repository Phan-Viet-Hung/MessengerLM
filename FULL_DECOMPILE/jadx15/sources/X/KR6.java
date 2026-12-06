package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR6 implements Q9h {
    public final /* synthetic */ 7HZ A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 6f3 A02;
    public final /* synthetic */ Capabilities A03;
    public final /* synthetic */ 78N A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public KR6(7HZ r1, FbUserSession fbUserSession, 6f3 r3, Capabilities capabilities, 78N r5, String str, String str2) {
        this.A02 = r3;
        this.A01 = fbUserSession;
        this.A05 = str;
        this.A00 = r1;
        this.A03 = capabilities;
        this.A04 = r5;
        this.A06 = str2;
    }

    public final void onClick(View view) {
        csz.A0n(view);
        19I.A0H(this.A02.A02);
        FbUserSession fbUserSession = this.A01;
        HqE.A0z(this.A00, this.A03.A00(243) ? JGj.A02 : JGj.A01, 1Nf.A00(fbUserSession), 18j.A00(891), this.A05);
        this.A04.EQv(view, this.A06, 35);
    }
}
