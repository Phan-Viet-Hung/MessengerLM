package X;

import android.view.Menu;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRL implements InterfaceC0701KoE {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ K6H A01;
    public final /* synthetic */ InterfaceC0630Kmv A02;
    public final /* synthetic */ User A03;

    public KRL(FbUserSession fbUserSession, K6H k6h, InterfaceC0630Kmv interfaceC0630Kmv, User user) {
        this.A01 = k6h;
        this.A02 = interfaceC0630Kmv;
        this.A03 = user;
        this.A00 = fbUserSession;
    }

    @Override // X.InterfaceC0701KoE
    public final void onClick(View view) {
        csz.A0q(view, 0);
        K6H k6h = this.A01;
        19I.A0H(k6h.A0F);
        T7o t7oA0t = HqC.A0t(view, ANS.A0W(k6h.A06));
        7hh r8 = this.A02;
        Menu menu = ((XOG) t7oA0t).A04;
        W4b w4bA02 = t7oA0t.A02();
        User user = this.A03;
        FbUserSession fbUserSession = this.A00;
        w4bA02.inflate(2131689478, menu);
        7ha r2 = r8.A00;
        7ha.A00(menu, fbUserSession, r2, user, 0Rv.A01);
        7ha.A01(menu, user);
        ((XOG) t7oA0t).A01 = new KBG(1, fbUserSession, r8, user);
        r2.A06.hideSoftInputFromWindow(view.getWindowToken(), 0);
        t7oA0t.A01();
    }
}
