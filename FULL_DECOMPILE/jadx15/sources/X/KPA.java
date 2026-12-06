package X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.GroupMembersViewData;
import com.facebook.messaging.groups.plugins.core.threadsettings.memberssurface.GroupMembersSurface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPA implements AFx {
    public final /* synthetic */ I1K A00;
    public final /* synthetic */ ThreadSummary A01;

    public KPA(I1K i1k, ThreadSummary threadSummary) {
        this.A00 = i1k;
        this.A01 = threadSummary;
    }

    public void EQY(User user) {
        I1K i1k = this.A00;
        ImmutableList immutableList = I1K.A0g;
        JlN jlN = i1k.A09;
        if (jlN != null) {
            GroupMembersSurface groupMembersSurface = jlN.A02;
            if (!18k.A1Y(18k.A0Y(((Bj4) 19I.A0F(groupMembersSurface.A03)).A00), 36314820366050162L)) {
                groupMembersSurface.A07.FJC(null, user.A0p, null, null, null, 3, -1L, false, false);
                return;
            }
            LiveData liveDataApj = ((Q6D) 18k.A0n(groupMembersSurface.A02)).Apj(groupMembersSurface.A01, groupMembersSurface.A04);
            liveDataApj.observe(jlN.A00.getViewLifecycleOwner(), new KBW(3, jlN.A01, liveDataApj, user, groupMembersSurface));
        }
    }

    public void ElK() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void EtA(User user) throws 0S4 {
        I1K i1k = this.A00;
        ImmutableList immutableList = I1K.A0g;
        GroupMembersViewData groupMembersViewData = i1k.A08;
        if (groupMembersViewData == null) {
            csz.A0x("groupMembersViewData");
        } else {
            ThreadKey threadKeyA04 = groupMembersViewData.A04();
            ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(threadKeyA04, ImmutableMap.of("group_member_tab_type", ((JF7) I1K.A0g.get(i1k.A00)).contactRowsType.name()), "thread_setting_member_list", "user_list_item", false);
            Htp htp = (Htp) 19I.A0F(i1k.A0T);
            FbUserSession fbUserSession = i1k.A02;
            if (fbUserSession != null) {
                Htp.A00(i1k.getContext(), i1k.getParentFragmentManager(), fbUserSession, (5KX) null, threadKeyA04, htp, user, this.A01.A10, (ParcelableSecondaryData) null, contextualProfileLoggingData, true);
                return;
            }
            18k.A1I();
        }
        throw 0S4.createAndThrow();
    }
}
