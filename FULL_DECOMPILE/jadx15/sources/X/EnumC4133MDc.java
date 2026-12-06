package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v13 X.MDc[], still in use, count: 1, list:
  (r0v13 X.MDc[]) from 0x00a7: INVOKE (r0v13 X.MDc[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4133MDc {
    SIZE_16(16),
    SIZE_20(20),
    SIZE_24(24),
    SIZE_28(28),
    SIZE_32(32),
    SIZE_40(40),
    SIZE_52(52),
    SIZE_54(54),
    SIZE_60(60),
    SIZE_72(72),
    SIZE_96(96),
    SIZE_132(132),
    SIZE_172(172);

    public static final /* synthetic */ EnumEntries A00;
    public final int sizeDip;

    static {
        A00 = 39G.A00(enumC4133MDcArr);
    }

    public EnumC4133MDc(int i) {
        super(str, i);
        this.sizeDip = i;
    }

    public static EnumC4133MDc valueOf(String str) {
        return (EnumC4133MDc) Enum.valueOf(EnumC4133MDc.class, str);
    }

    public static EnumC4133MDc[] values() {
        return (EnumC4133MDc[]) A01.clone();
    }
}
