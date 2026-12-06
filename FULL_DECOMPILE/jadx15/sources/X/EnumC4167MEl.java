package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 X.MEl[], still in use, count: 1, list:
  (r0v7 X.MEl[]) from 0x0040: INVOKE (r0v7 X.MEl[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MEl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4167MEl {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CHEAP("CHEAP"),
    /* JADX INFO: Fake field, exist only in values array */
    EXPENSIVE("EXPENSIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    MODERATE("MODERATE"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_APPLICABLE("NOT_APPLICABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    SPLURGE("SPLURGE"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSPECIFIED("UNSPECIFIED");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4167MElArr);
    }

    public EnumC4167MEl(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4167MEl valueOf(String str) {
        return (EnumC4167MEl) Enum.valueOf(EnumC4167MEl.class, str);
    }

    public static EnumC4167MEl[] values() {
        return (EnumC4167MEl[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
