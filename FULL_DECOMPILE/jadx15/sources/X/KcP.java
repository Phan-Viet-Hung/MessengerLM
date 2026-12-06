package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.inboxfolders.model.RAccountRestrictionData;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcP implements Runnable {
    public static final String __redex_internal_original_name = "FoldersFragment$checkCommunityChildThreadRestriction$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 1oU A02;
    public final /* synthetic */ ImmutableList A03;

    public KcP(FbUserSession fbUserSession, 1oU r2, ImmutableList immutableList, long j) {
        this.A02 = r2;
        this.A03 = immutableList;
        this.A01 = fbUserSession;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Capabilities capabilities;
        String str;
        CommunityExtraData communityExtraDataA0R;
        1oU r4 = this.A02;
        if (r4.getContext() == null || !r4.isAdded()) {
            return;
        }
        ImmutableList immutableList = this.A03;
        DPY dpyA0V = 18l.A0V(immutableList);
        while (dpyA0V.hasNext()) {
            KJz kJz = (InterfaceC0611Kmc) dpyA0V.next();
            if ((kJz instanceof KJz) && (capabilities = kJz.A00.A0y) != null && capabilities.A00(306)) {
                if (!18k.A1Y(1B2.A06(), 72342973139989433L)) {
                    break;
                }
                ParcelableSecondaryData parcelableSecondaryData = r4.A0Y;
                if (parcelableSecondaryData == null || (communityExtraDataA0R = HqD.A0R(parcelableSecondaryData)) == null || (str = communityExtraDataA0R.A07) == null) {
                    str = "";
                }
                3o3 r3 = new 3o3();
                r3.A02(new CommunityExtraData(2sH.A04, (CommunityMessagingCommunityType) null, false, (Boolean) null, (Integer) null, (Long) null, str, (String) null, this.A00));
                RAccountRestrictionData rAccountRestrictionData = new RAccountRestrictionData();
                rAccountRestrictionData.A00 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r4.A0Y = HqB.A0U(rAccountRestrictionData, r3);
                1oU.A0B(r4);
                1oU.A0F(r4, false);
                return;
            }
        }
        if (immutableList.isEmpty()) {
            return;
        }
        r4.A0p = true;
    }
}
