package X;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: X.MyX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5970MyX implements 0Jq {
    public fum A00;

    public ArrayList Bza() {
        return 3Bc.A0B(new IntentFilter[]{new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE")});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void EzR(Context context, Intent intent, 0Md r11) {
        boolean zContains;
        int iA1Q = 18m.A1Q(context, intent);
        long longExtra = intent.getLongExtra("extra_download_id", -1L);
        if (longExtra != -1) {
            LinkedHashSet linkedHashSet = MgP.A01;
            synchronized (linkedHashSet) {
                zContains = linkedHashSet.contains(Long.valueOf(longExtra));
            }
            if (zContains) {
                Object systemService = context.getSystemService("download");
                csz.A0t(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                DownloadManager.Query query = new DownloadManager.Query();
                long[] jArr = new long[iA1Q];
                jArr[0] = longExtra;
                Cursor cursorQuery = ((DownloadManager) systemService).query(query.setFilterById(jArr));
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int i = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                            if (i == 8) {
                                this.A00.invoke(Boolean.valueOf((boolean) iA1Q), cursorQuery.getString(cursorQuery.getColumnIndex("local_uri")));
                            } else if (i == 16) {
                                this.A00.invoke(false, (Object) null);
                            }
                        }
                        cursorQuery.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ct0.A00(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
            }
        }
    }
}
