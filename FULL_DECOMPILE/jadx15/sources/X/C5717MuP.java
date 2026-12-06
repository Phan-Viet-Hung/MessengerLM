package X;

import android.view.View;

/* JADX INFO: renamed from: X.MuP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5717MuP implements 5Uo, 5io {
    public 1PS A00;

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    public Object AiM(5nA r7, Object obj) {
        csz.A0q(obj, 1);
        if (!(obj instanceof 1PO)) {
            return null;
        }
        1PO r8 = (1PO) obj;
        View viewA01 = r8.A01();
        int actionMasked = r8.A00().getActionMasked();
        if (actionMasked == 0) {
            viewA01.setPressed(true);
        } else if (actionMasked == 1) {
            viewA01.setPressed(false);
        } else if (actionMasked == 2) {
            float x = r8.A00().getX();
            float y = r8.A00().getY();
            if (x < 0.0f || x > AbstractC1600L6t.A02(viewA01) || y < 0.0f || y > AbstractC1600L6t.A03(viewA01)) {
                viewA01.setPressed(false);
            }
        } else if (actionMasked == 3 || actionMasked == 5) {
            viewA01.setPressed(false);
        }
        return false;
    }

    public 5Uo BeA() {
        return this;
    }
}
