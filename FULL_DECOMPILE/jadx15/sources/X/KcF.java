package X;

import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.inboxfolders.model.RAccountRestrictionData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus.CommunityInviteStatusMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcF implements Runnable {
    public static final String __redex_internal_original_name = "CommunityWarningClickHandler$navigateIfRestricted$1$1";
    public final /* synthetic */ CgZ A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ Function1 A02;
    public final /* synthetic */ Function1 A03;

    public KcF(CgZ cgZ, ImmutableList immutableList, Function1 function1, Function1 function2) {
        this.A01 = immutableList;
        this.A00 = cgZ;
        this.A02 = function1;
        this.A03 = function2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1;
        ThreadSummary threadSummary;
        ImmutableList<KJz> immutableList = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        for (KJz kJz : immutableList) {
            if ((kJz instanceof KJz) && (threadSummary = kJz.A00) != null) {
                arrayListA0z.add(threadSummary);
            }
        }
        if ((arrayListA0z instanceof Collection) && arrayListA0z.isEmpty()) {
            function1 = this.A03;
        } else {
            Iterator it = arrayListA0z.iterator();
            while (it.hasNext()) {
                Capabilities capabilities = 18k.A0U(it).A0y;
                if (capabilities != null && capabilities.A00(306)) {
                    CgZ cgZ = this.A00;
                    if (18k.A1Y(1B2.A06(), 72342973139989433L)) {
                        ThreadSummary threadSummary2 = cgZ.A04.A03;
                        ThreadKey threadKey = threadSummary2.A0e;
                        long jA12 = threadKey.A12();
                        long j = threadSummary2.A08;
                        String str = threadSummary2.A1n;
                        if (str == null) {
                            str = "";
                        }
                        CommunityInviteStatusMetadata communityInviteStatusMetadata = (CommunityInviteStatusMetadata) threadSummary2.A0B().A06(CommunityInviteStatusMetadata.A02);
                        2sH r12 = 2sH.A00(communityInviteStatusMetadata != null ? Integer.valueOf(communityInviteStatusMetadata.A00) : null);
                        String strValueOf = String.valueOf(j);
                        3o3 r4 = new 3o3();
                        r4.A02(new CommunityExtraData(r12, (CommunityMessagingCommunityType) null, 001.A0L(), (Boolean) null, (Integer) null, (Long) null, strValueOf, (String) null, jA12));
                        r4.A02(new CommunityDrawerFolderKey((CommunityMessagingCommunityType) null, strValueOf, jA12));
                        RAccountRestrictionData rAccountRestrictionData = new RAccountRestrictionData();
                        rAccountRestrictionData.A00 = true;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r4.A02(rAccountRestrictionData);
                        3kB r2 = new 3kB();
                        r2.A08 = true;
                        r2.A00(1CW.A0F);
                        r2.A03 = r4.A01();
                        r2.A00 = threadKey;
                        r2.A06 = str;
                        cgZ.A03.Ftv(new 3kh(r2));
                        function1 = this.A02;
                    }
                }
            }
            function1 = this.A03;
        }
        function1.invoke(arrayListA0z);
    }
}
