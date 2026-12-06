package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.GroupCreateAskToUnblockDialog;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQY implements InterfaceC0760KpB {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KQY(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0760KpB
    public void Edf(Throwable th) {
        String str;
        Long lA1S;
        if (this.$t == 0) {
            GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = (GroupCreateAskToUnblockDialog) this.A01;
            19I.A06(groupCreateAskToUnblockDialog.A04).A05(new Ka3((Xy7) this.A00, groupCreateAskToUnblockDialog));
            return;
        }
        7kq r1 = (7kq) this.A01;
        User user = r1.A02;
        long jLongValue = (user == null || (str = user.A18) == null || (lA1S = Skh.A1S(str)) == null) ? -1L : lA1S.longValue();
        7kq.A02(r1);
        K4H.A01((FbUserSession) this.A00, "failure", r1.A03, "block", r1.A0G, jLongValue);
    }

    @Override // X.InterfaceC0760KpB
    public void onSuccess() {
        String str;
        Long lA1S;
        if (this.$t == 0) {
            GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = (GroupCreateAskToUnblockDialog) this.A01;
            19I.A06(groupCreateAskToUnblockDialog.A04).A05(new Ka4((Xy7) this.A00, groupCreateAskToUnblockDialog));
            return;
        }
        7kq r1 = (7kq) this.A01;
        User user = r1.A02;
        long jLongValue = (user == null || (str = user.A18) == null || (lA1S = Skh.A1S(str)) == null) ? -1L : lA1S.longValue();
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        7kq.A01(fbUserSession, r1, "BLOCKED");
        7kq.A02(r1);
        K4H.A01(fbUserSession, "success", r1.A03, "block", r1.A0G, jLongValue);
    }
}
