package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.MQa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4450MQa {
    public static final String A00(emx emxVar, String str) {
        csz.A0o(emxVar);
        if (str != null) {
            6F0 r0 = (6F0) 1DJ.A06(7Lr.A03().A01, 164925);
            CallerContext.A0A(str);
            if (r0.A01()) {
                String strDAJ = emxVar.A0F.A00.DAJ(1Dr.A0A, 1189803763168314722L);
                if (!Dhg.A1W(strDAJ)) {
                    return strDAJ;
                }
            }
        }
        return null;
    }
}
