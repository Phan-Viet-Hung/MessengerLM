package X;

import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbS implements Runnable {
    public static final String __redex_internal_original_name = "OmnipickerRealtimeMemberSearchFragment$updateContentListener$1$onSearchResultsReceived$1$1";
    public final /* synthetic */ I0z A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ boolean A02;

    public KbS(I0z i0z, ImmutableList immutableList, boolean z) {
        this.A00 = i0z;
        this.A01 = immutableList;
        this.A02 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        I0z i0z = this.A00;
        if (i0z.getContext() != null) {
            LithoView lithoView = i0z.A02;
            if (lithoView == null) {
                csz.A0x("contentView");
                throw 0S4.createAndThrow();
            }
            ImmutableList immutableList = this.A01;
            boolean z = this.A02;
            i0z.A0F = false;
            lithoView.A11(I0z.A01(i0z, immutableList, z));
            I0z.A03(lithoView, i0z);
        }
    }
}
