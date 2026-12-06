package X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.GroupMembersViewData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Kbb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0354Kbb implements Runnable {
    public static final String __redex_internal_original_name = "GroupMembersViewData$removePendingMKMigrationMember$1$2$1";
    public final /* synthetic */ GroupMembersViewData A00;
    public final /* synthetic */ IoW A01;
    public final /* synthetic */ String A02;

    public RunnableC0354Kbb(GroupMembersViewData groupMembersViewData, IoW ioW, String str) {
        this.A00 = groupMembersViewData;
        this.A02 = str;
        this.A01 = ioW;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GroupMembersViewData groupMembersViewData = this.A00;
        groupMembersViewData.A0H.remove(this.A02);
        MutableLiveData mutableLiveData = groupMembersViewData.A05;
        List listA0w = HqD.A0w(mutableLiveData);
        IoW ioW = this.A01;
        if (!(listA0w instanceof Collection) || !listA0w.isEmpty()) {
            Iterator it = listA0w.iterator();
            while (it.hasNext()) {
                if (csz.areEqual(((IoW) it.next()).A00, ioW.A00)) {
                    return;
                }
            }
        }
        Fv6.A0E(groupMembersViewData.A0B).A00(mutableLiveData, QJb.A1E(ioW, listA0w));
    }
}
