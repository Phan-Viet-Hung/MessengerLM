package X;

import android.content.Intent;
import com.facebook.common.util.TriState;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX0 implements ScJ {
    public TriState E05(Intent intent) {
        String action = intent.getAction();
        return (action == null || !Yor.A00(115).equals(action)) ? TriState.UNSET : TriState.YES;
    }
}
