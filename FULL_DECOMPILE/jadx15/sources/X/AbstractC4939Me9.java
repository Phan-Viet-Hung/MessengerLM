package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Me9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4939Me9 {
    public static int A00(2Gk r1, MGS mgs) {
        int iA01 = A01(r1, mgs);
        r1.A07();
        return iA01;
    }

    public static /* synthetic */ int A01(2Gk r4, MGS mgs) {
        boolean zBooleanValue;
        NTV ntv = (NTV) AbstractC1601L6u.A0y(r4, AbstractC4597MVw.A01);
        csz.A0o(mgs);
        csz.A0f(ntv);
        Boolean bool = (Boolean) AbstractC1601L6u.A0y(r4, AbstractC4597MVw.A00);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = r4.A0D.A0B;
            zBooleanValue = false;
            csz.A0q(context, 0);
            if ((18l.A09(context).uiMode & 48) == 32) {
                zBooleanValue = true;
            }
        }
        return ntv.AYR(mgs, zBooleanValue);
    }
}
