package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 X.MFz[], still in use, count: 1, list:
  (r0v9 X.MFz[]) from 0x0055: INVOKE (r0v9 X.MFz[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MFz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4207MFz {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    GOAL("GOAL"),
    /* JADX INFO: Fake field, exist only in values array */
    PENALTY_AWARDED("PENALTY_AWARDED"),
    /* JADX INFO: Fake field, exist only in values array */
    PENALTY_MISSED("PENALTY_MISSED"),
    /* JADX INFO: Fake field, exist only in values array */
    PENALTY_SHOOTOUT("PENALTY_SHOOTOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    RED_CARD("RED_CARD"),
    /* JADX INFO: Fake field, exist only in values array */
    SUBSTITUTION("SUBSTITUTION"),
    /* JADX INFO: Fake field, exist only in values array */
    YELLOW_CARD("YELLOW_CARD"),
    /* JADX INFO: Fake field, exist only in values array */
    YELLOW_RED_CARD("YELLOW_RED_CARD");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4207MFzArr);
    }

    public EnumC4207MFz(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4207MFz valueOf(String str) {
        return (EnumC4207MFz) Enum.valueOf(EnumC4207MFz.class, str);
    }

    public static EnumC4207MFz[] values() {
        return (EnumC4207MFz[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
