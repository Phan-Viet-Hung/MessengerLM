package X;

import android.app.Application;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.neue.MainActivity;

/* JADX INFO: renamed from: X.MjZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5197MjZ {
    public static final C5197MjZ A00 = new C5197MjZ();

    public static void A00(FbUserSession fbUserSession, 1ww r9) {
        csz.A0q(fbUserSession, 1);
        5o8 r3 = (5o8) 1DJ.A06(fbUserSession, 81953);
        if (r3.A03(B5K.A09)) {
            1G9.A07(new NHe(r3, r9, null, null, null, 4), 1EX.A08());
        } else {
            Application applicationA00 = 0ZN.A00();
            Intent intent = new Intent(0ZN.A00(), (Class<?>) MainActivity.class);
            intent.putExtra("EXTRA_LAUNCH_META_AI_SUMMARY_NUX_FOR_VOICE", true);
            0e7.A09(applicationA00, intent);
        }
    }
}
