package X;

import androidx.appcompat.widget.SwitchCompat;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKQ extends ct3 implements fum {
    public static final NKQ A00 = new NKQ();

    public NKQ() {
        super(2, LCT.class, "setTextOff", "setTextOff(Ljava/lang/CharSequence;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        SwitchCompat switchCompat = (SwitchCompat) obj;
        csz.A0n(switchCompat);
        switchCompat.A08((CharSequence) obj2);
        return Unit.INSTANCE;
    }
}
