package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.MQz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4474MQz {
    public static final TGq A00(Resources resources, Drawable drawable) {
        C2475Lcj c2475LcjA03 = C1834LHb.A03(MCA.ON_MEDIA);
        return C1834LHb.A04(drawable, c2475LcjA03, null, 1Ok.A00(c2475LcjA03.A00 * resources.getDisplayMetrics().density));
    }
}
