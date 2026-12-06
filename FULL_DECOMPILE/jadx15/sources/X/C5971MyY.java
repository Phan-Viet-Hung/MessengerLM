package X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.MyY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5971MyY implements 0Jq {
    public fum A00;

    public ArrayList Bza() {
        return 3Bc.A0B(new IntentFilter[]{new IntentFilter("com.meta.ai.notify.ACTION_DOWNLOAD_COMPLETE")});
    }

    public void EzR(Context context, Intent intent, 0Md r6) {
        csz.A0o(intent);
        this.A00.invoke(Boolean.valueOf(intent.getBooleanExtra("download_success", false)), (Object) null);
    }
}
