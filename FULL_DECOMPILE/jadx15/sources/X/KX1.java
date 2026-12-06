package X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.common.util.TriState;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX1 implements ScJ {
    public TriState E05(Intent intent) {
        Uri data = intent.getData();
        return (data == null || !"smsto".equals(data.getScheme())) ? TriState.UNSET : TriState.YES;
    }
}
