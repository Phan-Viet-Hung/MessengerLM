package X;

import com.facebook.common.stringformat.StringFormatUtil;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MR2 {
    public static final StringBuilder A00(NQS nqs, 1PS r5, CharSequence charSequence) {
        int i;
        String strLocaleSafe;
        MI3 mi3 = MI3.A03;
        if (nqs == mi3 || nqs == MI3.A04) {
            if (charSequence == null) {
                i = 2132023789;
                if (nqs == mi3) {
                    i = 2132023788;
                }
            } else {
                i = 2132023787;
                if (nqs == mi3) {
                    i = 2132023786;
                }
            }
            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(r5.A04().getString(i), charSequence);
        } else {
            strLocaleSafe = null;
        }
        return 2Jt.A03(new CharSequence[]{strLocaleSafe, null});
    }
}
