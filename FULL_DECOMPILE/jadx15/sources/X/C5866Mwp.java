package X;

import android.content.Context;
import android.graphics.Matrix;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mwp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5866Mwp implements 4Hf {
    public static final C5866Mwp A00 = new C5866Mwp();

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        LBU lbu = new LBU(context);
        lbu.A04 = AbstractC1601L6u.A0A();
        lbu.A03 = new Matrix();
        lbu.A05 = "";
        lbu.A06 = new int[0];
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lbu;
    }
}
