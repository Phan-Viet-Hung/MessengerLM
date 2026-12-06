package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcS implements Runnable {
    public static final String __redex_internal_original_name = "ProfileBottomSheetHeaderUnitSection$render$1$1";
    public final /* synthetic */ 2Gk A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ IxV A03;

    public KcS(2Gk r1, 2Vu r2, 2Vu r3, IxV ixV) {
        this.A03 = ixV;
        this.A00 = r1;
        this.A02 = r2;
        this.A01 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadKey threadKey;
        IxV ixV = this.A03;
        2Gk r9 = this.A00;
        FbUserSession fbUserSession = ixV.A03;
        User user = ixV.A09;
        ThreadSummary threadSummary = ixV.A05;
        1CW r8 = ixV.A0A;
        ParcelableSecondaryData parcelableSecondaryData = ixV.A0B;
        LifecycleOwner lifecycleOwner = ixV.A02;
        2Vu r15 = this.A02;
        long jA00 = JxU.A00(threadSummary, r8, parcelableSecondaryData);
        Long lA01 = JxU.A01(threadSummary, r8, parcelableSecondaryData);
        ((JpD) 190.A03(115219)).A00(fbUserSession, lA01, Long.valueOf((threadSummary == null || (threadKey = threadSummary.A0e) == null || !threadKey.A1J()) ? 0L : threadKey.A12()), 7Bs.A07(user)).observe(lifecycleOwner, new KBX(fbUserSession, r9, r15, threadSummary, lA01, jA00));
        2Vu r10 = this.A01;
        K21 k21 = (K21) 1DJ.A06(fbUserSession, 115201);
        MutableLiveData mutableLiveDataA05 = HqA.A05();
        k21.A01 = mutableLiveDataA05;
        mutableLiveDataA05.observeForever(new KBZ(1, fbUserSession, mutableLiveDataA05, parcelableSecondaryData, r8, r9, r10, threadSummary));
    }
}
