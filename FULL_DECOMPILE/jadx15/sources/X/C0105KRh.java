package X;

import com.facebook.msys.mca.MailboxCallback;
import java.util.List;

/* JADX INFO: renamed from: X.KRh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0105KRh implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ HtQ A01;
    public final /* synthetic */ boolean A02;

    public C0105KRh(HtQ htQ, int i, boolean z) {
        this.A02 = z;
        this.A01 = htQ;
        this.A00 = i;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Boolean bool = (Boolean) obj;
        if (this.A02) {
            boolean zBooleanValue = bool.booleanValue();
            HtQ htQ = this.A01;
            if (zBooleanValue) {
                HtQ.A01(htQ, this.A00, false);
            } else {
                HtQ.A00(JEW.A02, htQ, (List) null, this.A00, true, false);
            }
        }
    }
}
