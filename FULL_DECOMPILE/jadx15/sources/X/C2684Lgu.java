package X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fds.text.FDSText;

/* JADX INFO: renamed from: X.Lgu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2684Lgu extends 1NX {
    public int A00;
    public int A01;

    public 1Jx render(2Gk r9) {
        int i = this.A01;
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/%s", Integer.valueOf(i), Integer.valueOf(this.A00));
        csz.A0a(strLocaleSafe);
        return new FDSText(i < 55 ? 1js.A2C : 1js.A18, null, 5Hc.A06, null, null, strLocaleSafe);
    }
}
