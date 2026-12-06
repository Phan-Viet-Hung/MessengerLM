package X;

import android.content.Context;
import com.facebook.fds.instantfeedback.FDSInstantFeedback;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NA2 implements Runnable {
    public static final String __redex_internal_original_name = "CloseFriendsPickerImplementation$handleMutationFailure$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MXW A01;

    public NA2(Context context, MXW mxw) {
        this.A00 = context;
        this.A01 = mxw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.A00;
        if (09Y.A01(context)) {
            1PS r3 = new 1PS(context, (1uG) null, (1Pk) null);
            ady adyVar = ady.A5a;
            C2355Lae c2355Lae = new C2355Lae();
            c2355Lae.A00 = adyVar;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            new FDSInstantFeedback(c2355Lae, null, new C5072MgU(context.getString(2132021015), null), r3).A00.A01();
            this.A01.A01.A0B(true);
        }
    }
}
