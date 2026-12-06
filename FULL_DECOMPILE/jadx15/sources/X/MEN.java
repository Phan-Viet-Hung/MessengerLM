package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MEN[], still in use, count: 1, list:
  (r0v5 X.MEN[]) from 0x002e: INVOKE (r0v5 X.MEN[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MEN {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    PRIMARY_ON_MEDIA("PRIMARY_ON_MEDIA"),
    /* JADX INFO: Fake field, exist only in values array */
    SECONDARY_ON_COLOR("SECONDARY_ON_COLOR"),
    /* JADX INFO: Fake field, exist only in values array */
    SECONDARY_ON_MEDIA("SECONDARY_ON_MEDIA"),
    /* JADX INFO: Fake field, exist only in values array */
    TRANSPARENT("TRANSPARENT");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(menArr);
    }

    public MEN(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MEN valueOf(String str) {
        return (MEN) Enum.valueOf(MEN.class, str);
    }

    public static MEN[] values() {
        return (MEN[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
