package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.ui.ManageMessagesFragment;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.KOw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0043KOw implements InterfaceC0684Knx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ManageMessagesFragment A01;
    public final /* synthetic */ K0N A02;

    public C0043KOw(FbUserSession fbUserSession, ManageMessagesFragment manageMessagesFragment, K0N k0n) {
        this.A02 = k0n;
        this.A00 = fbUserSession;
        this.A01 = manageMessagesFragment;
    }

    @Override // X.InterfaceC0684Knx
    public ImmutableList CCh() {
        return ImmutableList.of(new Jo6((1vG) null, new KP6(0, this.A00, this, this.A02), 1, 2132039187, 0, 0, true, false));
    }
}
