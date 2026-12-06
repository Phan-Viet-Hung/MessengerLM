package X;

import android.content.Intent;
import com.facebook.common.util.TriState;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX3 implements ScJ {
    public TriState E05(Intent intent) {
        String action = intent.getAction();
        return (action == null || !(action.equals("android.provider.Telephony.ACTION_CHANGE_DEFAULT") || (action.equals("android.app.role.action.REQUEST_ROLE") && intent.getExtras() != null && "android.app.role.SMS".equals(intent.getExtras().get("android.intent.extra.ROLE_NAME"))))) ? TriState.UNSET : TriState.YES;
    }
}
