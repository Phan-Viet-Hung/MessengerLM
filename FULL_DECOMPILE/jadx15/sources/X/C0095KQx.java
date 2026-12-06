package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.KQx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0095KQx implements Q9h {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 6i3 A01;
    public final /* synthetic */ 78N A02;
    public final /* synthetic */ String A03;

    public C0095KQx(FbUserSession fbUserSession, 6i3 r2, 78N r3, String str) {
        this.A01 = r2;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A02 = r3;
    }

    public final void onClick(View view) {
        csz.A0n(view);
        JtY jtY = this.A01.A06;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        jtY.A00(fbUserSession, str, new C0579Kkw(view, this.A02, str, 0));
    }
}
