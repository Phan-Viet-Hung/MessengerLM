package X;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: X.Mgj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5085Mgj {
    public static final C5085Mgj A00 = new C5085Mgj();

    public final void A00(Context context) {
        csz.A0q(context, 0);
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("imagine_intent_sheet_upsell_impression_tracker", 0).edit();
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("imagine_intent_sheet_upsell_impression_tracker", 0);
        String strA00 = 18j.A00(392);
        editorEdit.putInt(strA00, sharedPreferences.getInt(strA00, 0) + 1).putLong("last_impression_timestamp", System.currentTimeMillis()).apply();
    }

    public final boolean A01(Context context, int i) {
        csz.A0q(context, 0);
        long j = context.getApplicationContext().getSharedPreferences("imagine_intent_sheet_upsell_impression_tracker", 0).getLong("last_impression_timestamp", 0L);
        if (j != 0) {
            if (System.currentTimeMillis() - j < TimeUnit.HOURS.toMillis(i)) {
                return false;
            }
        }
        return true;
    }
}
