package X;

import android.view.View;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKO extends ct3 implements fum {
    public static final NKO A00 = new NKO();

    public NKO() {
        super(2, LCT.class, "setClickable", "setClickable(Z)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        boolean zA1V = 001.A1V(obj2);
        csz.A0n(view);
        view.setClickable(zA1V);
        return Unit.INSTANCE;
    }
}
