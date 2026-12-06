package X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kbr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0370Kbr implements Runnable {
    public static final String __redex_internal_original_name = "ThreadActionsMenuListComponent$render$2$1";
    public final /* synthetic */ 2Gk A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ Iyr A02;

    public RunnableC0370Kbr(2Gk r1, 2Vu r2, Iyr iyr) {
        this.A02 = iyr;
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iyr iyr = this.A02;
        2Gk r8 = this.A00;
        FbUserSession fbUserSession = iyr.A03;
        User user = iyr.A08;
        ThreadSummary threadSummary = iyr.A05;
        1CW r5 = iyr.A0A;
        ParcelableSecondaryData parcelableSecondaryData = iyr.A0B;
        2Vu r3 = this.A01;
        if (threadSummary == null || threadSummary.A0c == null) {
            JNG jng = new JNG();
            jng.A00 = 2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r3.A02(jng);
            return;
        }
        long jA01 = HqA.A01(threadSummary);
        K21 k21A0C = HqF.A0C(fbUserSession);
        JQu jQu = new JQu();
        jQu.A02 = threadSummary;
        jQu.A03 = r5;
        jQu.A04 = parcelableSecondaryData;
        jQu.A00 = null;
        jQu.A01 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context context = r8.A0D.A0B;
        long jA07 = 7Bs.A07(user);
        csz.A0o(context);
        K1E k1eA0D = HqF.A0D();
        MutableLiveData mutableLiveDataA04 = k21A0C.A04(context, Long.valueOf(k1eA0D.A02(jQu)), Long.valueOf(k1eA0D.A01(jQu)), jA07, jA01);
        mutableLiveDataA04.observeForever(new KBi(14, r3, mutableLiveDataA04, iyr));
    }
}
