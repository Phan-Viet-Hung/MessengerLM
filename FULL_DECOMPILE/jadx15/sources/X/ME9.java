package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 X.ME9[], still in use, count: 1, list:
  (r0v1 X.ME9[]) from 0x005a: INVOKE (r0v1 X.ME9[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ME9 {
    GENERAL_ERROR(2132541778, 2132023508, 2132023518, 2132023514),
    NETWORK_ERROR(2132541784, 2132023510, 2132023510, 2132023509),
    NOT_FOUND_ERROR(2132541772, 2132023511, 2132023513, 2132023512),
    PERMISSION_ERROR(2132541779, 2132023515, 2132023515, 2132023516);

    public static final /* synthetic */ EnumEntries A00;
    public final int bodyResId;
    public final int iconResId;
    public final int specificTitleResId;
    public final int titleResId;

    static {
        A00 = 39G.A00(me9Arr);
    }

    public ME9(int i, int i2, int i3, int i4) {
        super(str, i);
        this.iconResId = i;
        this.titleResId = i2;
        this.specificTitleResId = i3;
        this.bodyResId = i4;
    }

    public static ME9 valueOf(String str) {
        return (ME9) Enum.valueOf(ME9.class, str);
    }

    public static ME9[] values() {
        return (ME9[]) A01.clone();
    }
}
