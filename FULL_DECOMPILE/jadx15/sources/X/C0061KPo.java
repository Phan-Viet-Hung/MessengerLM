package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.plugins.core.mesetting.ChatHeadsMeSetting;

/* JADX INFO: renamed from: X.KPo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0061KPo implements InterfaceC0805Kpv {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 0YG A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ 2ST A03;
    public final /* synthetic */ boolean A04;

    public C0061KPo(Context context, 0YG r2, FbUserSession fbUserSession, 2ST r4, boolean z) {
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A04 = z;
        this.A01 = r2;
        this.A03 = r4;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        190.A03(115174);
        FbUserSession fbUserSession = this.A02;
        K2T.A00(fbUserSession, "ChatHeadMeSetting");
        190.A03(114853);
        boolean z = this.A04;
        ChatHeadsMeSetting.A00(fbUserSession, z, z, ChatHeadsMeSetting.A01());
        this.A03.A03(this.A01);
    }
}
