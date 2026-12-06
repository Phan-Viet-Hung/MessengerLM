package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 X.MF5[], still in use, count: 1, list:
  (r0v9 X.MF5[]) from 0x0052: INVOKE (r0v9 X.MF5[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MF5 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIDAY("FRIDAY"),
    /* JADX INFO: Fake field, exist only in values array */
    MONDAY("MONDAY"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_A_DAY_OF_WEEK("NOT_A_DAY_OF_WEEK"),
    /* JADX INFO: Fake field, exist only in values array */
    SATURDAY("SATURDAY"),
    /* JADX INFO: Fake field, exist only in values array */
    SUNDAY("SUNDAY"),
    /* JADX INFO: Fake field, exist only in values array */
    THURSDAY("THURSDAY"),
    /* JADX INFO: Fake field, exist only in values array */
    TUESDAY("TUESDAY"),
    /* JADX INFO: Fake field, exist only in values array */
    WEDNESDAY("WEDNESDAY");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mf5Arr);
    }

    public MF5(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MF5 valueOf(String str) {
        return (MF5) Enum.valueOf(MF5.class, str);
    }

    public static MF5[] values() {
        return (MF5[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
