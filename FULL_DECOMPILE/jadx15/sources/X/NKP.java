package X;

import androidx.appcompat.widget.SwitchCompat;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKP extends ct3 implements fum {
    public static final NKP A00 = new NKP();

    public NKP() {
        super(2, LCT.class, "setTextOn", "setTextOn(Ljava/lang/CharSequence;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        SwitchCompat switchCompat = (SwitchCompat) obj;
        csz.A0n(switchCompat);
        switchCompat.A09((CharSequence) obj2);
        return Unit.INSTANCE;
    }
}
