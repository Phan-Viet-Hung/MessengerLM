package X;

import android.widget.CompoundButton;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKN extends ct3 implements fum {
    public static final NKN A00 = new NKN();

    public NKN() {
        super(2, LCT.class, "setChecked", "setChecked(Z)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        CompoundButton compoundButton = (CompoundButton) obj;
        boolean zA1V = 001.A1V(obj2);
        csz.A0n(compoundButton);
        compoundButton.setChecked(zA1V);
        return Unit.INSTANCE;
    }
}
