package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* JADX INFO: renamed from: X.Kca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0379Kca implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSettingsLiveData$addFacebookContentPreviewCallback$1$onSuccess$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ cwA A01;
    public final /* synthetic */ HtJ A02;
    public final /* synthetic */ List A03;

    public RunnableC0379Kca(cwA cwa, HtJ htJ, List list, int i) {
        this.A02 = htJ;
        this.A03 = list;
        this.A01 = cwa;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HtJ htJ = this.A02;
        List<Ioj> list = this.A03;
        boolean zA1Y = ANR.A1Y(list);
        cwA cwa = this.A01;
        int i = this.A00;
        HtR htR = htJ.A0O;
        if (htR.A03(i)) {
            if (!zA1Y) {
                HtR.A00(htR, new L88(i, 13));
            }
            if (cwa != null) {
                ThreadKey threadKeyA00 = Jzf.A00(htJ);
                for (Ioj ioj : list) {
                    if (!htR.A03(i)) {
                        return;
                    }
                    cwa.A06(ioj.A01, threadKeyA00, (CpY) null, (30F) 19I.A0F(htJ.A0D), ioj.A02, ioj.A00);
                }
            }
        }
    }
}
