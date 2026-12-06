package X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcT implements Runnable {
    public static final String __redex_internal_original_name = "OpenChatCreationScreenFragment$dispatchTopicsResult$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ I11 A01;
    public final /* synthetic */ ListenableFuture A02;
    public final /* synthetic */ Object A03;

    public KcT(I11 i11, ListenableFuture listenableFuture, Object obj, long j) {
        this.A00 = j;
        this.A01 = i11;
        this.A02 = listenableFuture;
        this.A03 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Is2 is2;
        long j = this.A00;
        I11 i11 = this.A01;
        if (j == i11.A00 && i11.A06 == this.A02) {
            i11.A06 = null;
            Object obj = this.A03;
            Throwable thA00 = 04J.A00(obj);
            if (thA00 == null) {
                List list = (List) obj;
                i11.A0B = Jay.A00(list, i11.A0B);
                is2 = new Is2();
                is2.A00 = list;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                0sS.A0H("OpenChatCreationScreenFragment", "Failed to load Open Chat topics", thA00);
                is2 = KNR.A00;
            }
            i11.A05 = is2;
            I11.A08(i11);
        }
    }
}
