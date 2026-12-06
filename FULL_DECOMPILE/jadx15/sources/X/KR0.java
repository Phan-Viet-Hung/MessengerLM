package X;

import android.view.View;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR0 implements Q9h {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public KR0(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    public final void onClick(View view) {
        int i = this.$t;
        2Vu r1 = (2Vu) this.A00;
        boolean zA1X = 4HX.A1X(r1);
        if (i != 0) {
            if (zA1X) {
                return;
            }
            r1.A00();
            ((InterfaceC0779KpU) this.A01).EkY(this.A02);
            return;
        }
        if (zA1X) {
            return;
        }
        r1.A00();
        JhH jhH = (JhH) this.A01;
        String str = this.A02;
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = jhH.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        19I.A0H(groupInviteLinkJoinFragment.A05);
        K28.A01(((BaseMigBottomSheetDialogFragment) groupInviteLinkJoinFragment).fbUserSession);
        if (groupInviteLinkJoinFragment.A25().A04 == JF0.A07) {
            elp elpVar = (elp) Fv3.A0v(groupInviteLinkJoinFragment, 229688);
            ThreadKey threadKey = groupInviteLinkJoinFragment.A25().A05;
            JHG jhgA03 = GroupInviteLinkJoinFragment.A03(groupInviteLinkJoinFragment);
            LinkedHashMap linkedHashMapA00 = elp.A00(groupInviteLinkJoinFragment.A02, groupInviteLinkJoinFragment.A01);
            elp.A05(new dPT(JHN.A0D, JGx.A03, (JHD) null, JHG.A05, jhgA03, (Integer) null, (Integer) null, (Integer) null, (Integer) null, threadKey != null ? 18m.A0j(threadKey) : null, (String) null, QJa.A00, linkedHashMapA00), elpVar, threadKey);
        }
        GroupInviteLinkJoinFragment.A06(groupInviteLinkJoinFragment, str);
    }
}
