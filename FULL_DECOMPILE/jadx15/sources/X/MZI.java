package X;

import androidx.fragment.app.Fragment;
import java.util.Collections;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZI {
    public Object A00(Fragment fragment, 5Bx r6, Function1 function1) {
        String str = 1HQ.__redex_internal_original_name;
        1HQ r2 = new 1HQ(1, 1Gj.A03(r6));
        r2.A0G();
        if (fragment.getActivity() == null) {
            r2.resumeWith(001.A0L());
        } else {
            Set.A01(fragment, new N0E(function1, r2), Collections.singletonList("android.permission.RECORD_AUDIO"));
        }
        return r2.A0F();
    }
}
