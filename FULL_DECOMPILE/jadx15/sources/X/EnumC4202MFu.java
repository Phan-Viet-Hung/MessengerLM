package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MFu[], still in use, count: 1, list:
  (r0v5 X.MFu[]) from 0x0030: INVOKE (r0v5 X.MFu[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MFu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4202MFu {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FINAL_SCORE("FINAL_SCORE"),
    /* JADX INFO: Fake field, exist only in values array */
    GENERIC("GENERIC"),
    /* JADX INFO: Fake field, exist only in values array */
    GOAL("GOAL"),
    /* JADX INFO: Fake field, exist only in values array */
    RED_CARD("RED_CARD");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4202MFuArr);
    }

    public EnumC4202MFu(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4202MFu valueOf(String str) {
        return (EnumC4202MFu) Enum.valueOf(EnumC4202MFu.class, str);
    }

    public static EnumC4202MFu[] values() {
        return (EnumC4202MFu[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
