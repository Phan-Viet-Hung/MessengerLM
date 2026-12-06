package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ka2 implements Runnable {
    public static final String __redex_internal_original_name = "AppThemeSetting$createSettingsRowItem$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;

    public Ka2(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EPj ePjA00 = ES7.A00(this.A00, 86s.A06, this.A01);
        if (ePjA00 != null) {
            ePjA00.A01();
        }
    }
}
