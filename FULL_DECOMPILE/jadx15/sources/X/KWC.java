package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.filesharing.composer.FilePickerProxyActivity;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWC implements 78I {
    public final 19I A00;
    public final Context A01;
    public final FbUserSession A02;
    public final String[] A03;

    public KWC(Context context, FbUserSession fbUserSession, String[] strArr) {
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = strArr;
        this.A00 = 1DJ.A01(fbUserSession, 116209);
    }

    private final boolean A00(4nJ r8) {
        boolean zA0A;
        0MK r5 = this.A00.A00;
        Jps jps = (Jps) r5.get();
        JMP jmp = new JMP();
        jmp.A00 = 81761;
        jmp.A01 = 18k.A10(r8);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0f = 18l.A0f();
        jps.A00.put(strA0f, jmp);
        try {
            09v r6 = 18l.A0Q();
            Context context = this.A01;
            FbUserSession fbUserSession = this.A02;
            String[] strArr = this.A03;
            Bundle bundleA06 = 001.A06();
            JuX.A01(bundleA06, fbUserSession);
            Intent intentAddFlags = 18k.A0K(context, FilePickerProxyActivity.class).putExtras(bundleA06).putExtra("file_picker_mime_types", strArr).putExtra("file_picker_launch_id", strA0f).addFlags(268435456);
            csz.A0a(intentAddFlags);
            zA0A = r6.A0A(context, intentAddFlags);
            if (!zA0A) {
                ((Jps) r5.get()).A00((Intent) null, strA0f, 0);
            }
        } catch (ActivityNotFoundException unused) {
            zA0A = false;
        }
        return zA0A;
    }

    public int Cse() {
        return 81761;
    }

    public boolean E8o(4nJ r2) {
        csz.A0n(r2);
        return A00(r2);
    }

    public boolean E8p(Bundle bundle, 4nJ r3) {
        csz.A0n(r3);
        return A00(r3);
    }

    public void Efx(Fragment fragment, 4nJ r2) {
    }
}
