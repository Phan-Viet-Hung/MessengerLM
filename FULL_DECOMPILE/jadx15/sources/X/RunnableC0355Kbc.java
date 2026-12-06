package X;

import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.GroupMembersViewData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: X.Kbc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0355Kbc implements Runnable {
    public static final String __redex_internal_original_name = "GroupMembersViewData$removePendingMKMigrationMember$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ GroupMembersViewData A01;
    public final /* synthetic */ String A02;

    public RunnableC0355Kbc(Handler handler, GroupMembersViewData groupMembersViewData, String str) {
        this.A01 = groupMembersViewData;
        this.A02 = str;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        GroupMembersViewData groupMembersViewData = this.A01;
        Set set = groupMembersViewData.A0H;
        String str = this.A02;
        if (set.add(str)) {
            MutableLiveData mutableLiveData = groupMembersViewData.A05;
            List list = (List) mutableLiveData.getValue();
            if (list != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!csz.areEqual(((IoW) next).A00, str));
                IoW ioW = (IoW) next;
                if (ioW != null) {
                    ArrayList arrayListA0z = 001.A0z();
                    for (Object obj : list) {
                        ANS.A1I(((IoW) obj).A00, str, obj, arrayListA0z);
                    }
                    Fv6.A0E(groupMembersViewData.A0B).A00(mutableLiveData, arrayListA0z);
                    String strA10 = 4HW.A10(groupMembersViewData.A04());
                    GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                    graphQlQueryParamSetA0Q.A06("thread_id", strA10);
                    graphQlQueryParamSetA0Q.A06("user_id", str);
                    1dx r9 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(Ihe.class, "RemovePendingMKMigrationMemberMutation", (String) null, (String) null, "fbandroid", Kk1.A00, -1738463210, 0, 3546215613L, 3546215613L, false));
                    try {
                        5tF r8 = (5tF) 1DJ.A06(groupMembersViewData.A07, 65620);
                        Handler handler = this.A00;
                        r8.Ank(new ewU(handler, groupMembersViewData, ioW, str, 2), new ewX(handler, groupMembersViewData, ioW, str, 2), r9, 1Ip.A01);
                        return;
                    } catch (Exception e) {
                        0sS.A0H("GroupMembersViewData", "Failed to execute remove pending member mutation", e);
                        set.remove(str);
                        List listA0w = HqD.A0w(mutableLiveData);
                        if (!(listA0w instanceof Collection) || !listA0w.isEmpty()) {
                            Iterator it2 = listA0w.iterator();
                            while (it2.hasNext()) {
                                if (csz.areEqual(((IoW) it2.next()).A00, ioW.A00)) {
                                    return;
                                }
                            }
                        }
                        Fv6.A0E(groupMembersViewData.A0B).A00(mutableLiveData, QJb.A1E(ioW, listA0w));
                        return;
                    }
                }
            }
            set.remove(str);
        }
    }
}
