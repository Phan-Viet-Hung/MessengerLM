package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MBm[], still in use, count: 1, list:
  (r0v6 X.MBm[]) from 0x003e: INVOKE (r0v6 X.MBm[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MBm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4092MBm {
    NON_MEDIA,
    MEDIA,
    NON_MEDIA_ON_MEDIA,
    HIGH_CONTRAST,
    /* JADX INFO: Fake field, exist only in values array */
    AREA_PRESSED,
    /* JADX INFO: Fake field, exist only in values array */
    COLOR;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4092MBmArr);
    }

    public EnumC4092MBm() {
        super(str, i);
    }

    public static EnumC4092MBm valueOf(String str) {
        return (EnumC4092MBm) Enum.valueOf(EnumC4092MBm.class, str);
    }

    public static EnumC4092MBm[] values() {
        return (EnumC4092MBm[]) A01.clone();
    }
}
