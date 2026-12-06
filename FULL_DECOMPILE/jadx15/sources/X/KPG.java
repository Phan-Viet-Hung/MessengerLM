package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPG implements InterfaceC0755Kp6 {
    public final int $t;
    public final Object A00;

    public KPG(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0755Kp6
    public final void Fu6(ThreadKey threadKey, int i, boolean z) {
        InterfaceC0753Kp4 interfaceC0753Kp4;
        switch (this.$t) {
            case 0:
                I1K i1k = (I1K) this.A00;
                i1k.A00 = 0;
                I1K.A04(i1k);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                interfaceC0753Kp4 = ((ThreadSettingsLeaveGroupClickHandler) this.A00).A0B;
                break;
            default:
                interfaceC0753Kp4 = ((LeaveConversationMenuItem) this.A00).A08;
                break;
        }
        interfaceC0753Kp4.FJB(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0755Kp6
    public /* synthetic */ void Fu7(ThreadKey threadKey, String str, int i, boolean z) throws 0S4 {
        throw 0S4.createAndThrow();
    }
}
