package X;

import android.text.TextUtils;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MYQ {
    public int A00;
    public TextUtils.TruncateAt A01;
    public List A02;
    public List A03;

    public MYQ() {
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        QJa qJa = QJa.A00;
        this.A00 = 1;
        this.A01 = truncateAt;
        this.A02 = qJa;
        this.A03 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
