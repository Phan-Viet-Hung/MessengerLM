package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcE implements Runnable {
    public static final String __redex_internal_original_name = "CommunityProfileComponent$render$1$1";
    public final /* synthetic */ 2Gk A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ Iwh A03;

    public KcE(2Gk r1, 2Vu r2, 2Vu r3, Iwh iwh) {
        this.A03 = iwh;
        this.A00 = r1;
        this.A02 = r2;
        this.A01 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        Iwh iwh = this.A03;
        2Gk r5 = this.A00;
        FbUserSession fbUserSession = iwh.A03;
        User user = iwh.A06;
        ParcelableSecondaryData parcelableSecondaryData = iwh.A07;
        LifecycleOwner lifecycleOwner = iwh.A02;
        2Vu r8 = this.A02;
        Community communityA00 = ParcelableSecondaryData.A00(parcelableSecondaryData, Community.class, (String) null);
        Long lA0Z = (communityA00 == null || (str3 = communityA00.A0Z) == null) ? null : 18l.A0Z(str3);
        JpD jpD = (JpD) 190.A03(115219);
        String str4 = user.A18;
        Hqa.A02(lifecycleOwner, jpD.A00(fbUserSession, lA0Z, 18m.A0b(), HqB.A04(str4)), r8, 36);
        2Vu r3 = this.A01;
        Community communityA01 = ParcelableSecondaryData.A00(parcelableSecondaryData, Community.class, (String) null);
        Long lA0Z2 = null;
        Long lA0Z3 = (communityA01 == null || (str2 = communityA01.A0Z) == null) ? null : 18l.A0Z(str2);
        Community communityA02 = ParcelableSecondaryData.A00(parcelableSecondaryData, Community.class, (String) null);
        if (communityA02 != null && (str = communityA02.A0a) != null) {
            lA0Z2 = 18l.A0Z(str);
        }
        K21 k21A0C = HqF.A0C(fbUserSession);
        MutableLiveData mutableLiveDataA05 = HqA.A05();
        k21A0C.A01 = mutableLiveDataA05;
        k21A0C.A04(r5.A0D.A0B, lA0Z3, lA0Z2, HqB.A04(str4), 0L);
        Hqa.A02(lifecycleOwner, mutableLiveDataA05, r3, 35);
    }
}
