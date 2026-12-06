package X;

import androidx.fragment.app.FragmentActivity;

/* JADX INFO: renamed from: X.Kaq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0343Kaq implements Runnable {
    public static final String __redex_internal_original_name = "ChannelRepliesToggleFragment$checkCreatorEligibility$1$1";
    public final /* synthetic */ I0e A00;
    public final /* synthetic */ boolean A01;

    public RunnableC0343Kaq(I0e i0e, boolean z) {
        this.A01 = z;
        this.A00 = i0e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A01;
        I0e i0e = this.A00;
        if (z) {
            I0e.A01(i0e);
            return;
        }
        FragmentActivity activity = i0e.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }
}
