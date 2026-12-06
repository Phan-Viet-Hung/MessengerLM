package X;

import android.view.animation.Interpolator;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A02' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ME6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ME6[] A01;
    public static final ME6 A02;
    public static final ME6 A03;
    public final int duration;
    public final int endValue;
    public final Interpolator interpolator;
    public final int startValue;

    static {
        MEL mel = MEL.BODY2;
        int iA00 = mel.A00(null);
        MEL mel2 = MEL.META3;
        A02 = new ME6(7YF.A08.value, "FLOAT_IN", 0, iA00, mel2.A00(null));
        ME6 me6 = new ME6(7YF.A09.value, "FLOAT_OUT", 1, mel2.A00(null), mel.A00(null));
        A03 = me6;
        ME6[] me6Arr = {A02, me6};
        A01 = me6Arr;
        A00 = 39G.A00(me6Arr);
    }

    public ME6(Interpolator interpolator, String str, int i, int i2, int i3) {
        super(str, i);
        this.startValue = i2;
        this.endValue = i3;
        this.duration = 100;
        this.interpolator = interpolator;
    }

    public static ME6 valueOf(String str) {
        return (ME6) Enum.valueOf(ME6.class, str);
    }

    public static ME6[] values() {
        return (ME6[]) A01.clone();
    }
}
