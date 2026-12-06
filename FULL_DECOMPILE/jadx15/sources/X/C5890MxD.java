package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MxD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5890MxD implements 4Hf {
    public static final C5890MxD A00 = new C5890MxD();

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0n(context);
        LBX lbx = new LBX(context);
        lbx.A09 = true;
        lbx.A04 = AbstractC1601L6u.A01(context);
        lbx.setClickable(true);
        lbx.setFocusable(true);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lbx;
    }
}
