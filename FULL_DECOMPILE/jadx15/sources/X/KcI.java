package X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.GroupMembersViewData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcI implements Runnable {
    public static final String __redex_internal_original_name = "GroupMembersViewData$removePendingMKMigrationMember$1$1$1";
    public final /* synthetic */ 63B A00;
    public final /* synthetic */ GroupMembersViewData A01;
    public final /* synthetic */ IoW A02;
    public final /* synthetic */ String A03;

    public KcI(63B r1, GroupMembersViewData groupMembersViewData, IoW ioW, String str) {
        this.A01 = groupMembersViewData;
        this.A03 = str;
        this.A00 = r1;
        this.A02 = ioW;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GroupMembersViewData groupMembersViewData = this.A01;
        groupMembersViewData.A0H.remove(this.A03);
        InterfaceC1391KzO interfaceC1391KzO = (InterfaceC1391KzO) this.A00.Cue();
        if (interfaceC1391KzO == null || !interfaceC1391KzO.Dgb()) {
            0sS.A0F("GroupMembersViewData", "Remove pending member mutation unsuccessful, re-adding");
            MutableLiveData mutableLiveData = groupMembersViewData.A05;
            List listA0w = HqD.A0w(mutableLiveData);
            IoW ioW = this.A02;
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
}
