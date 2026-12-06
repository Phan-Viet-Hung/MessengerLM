package X;

import android.view.View;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: X.L8v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1654L8v implements 0Vk {
    public final Set A00 = 4HW.A18();

    public 0OP EO7(View view, 0OP r4) {
        csz.A0n(view);
        csz.A0o(r4);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((0Vk) it.next()).EO7(view, r4);
        }
        return r4;
    }
}
