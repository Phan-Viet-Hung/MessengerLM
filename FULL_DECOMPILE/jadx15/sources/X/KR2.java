package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR2 implements Q9h {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 6i3 A02;
    public final /* synthetic */ 78N A03;
    public final /* synthetic */ String A04;

    public KR2(FbUserSession fbUserSession, 6i3 r2, 78N r3, String str, int i) {
        this.A02 = r2;
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A00 = i;
        this.A03 = r3;
    }

    public final void onClick(View view) {
        csz.A0n(view);
        JtY jtY = this.A02.A06;
        FbUserSession fbUserSession = this.A01;
        String str = this.A04;
        jtY.A01(fbUserSession, str, new C0579Kkw(view, this.A03, str, 1), this.A00);
    }
}
