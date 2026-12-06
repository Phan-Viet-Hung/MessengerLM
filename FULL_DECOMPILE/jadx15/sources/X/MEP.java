package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v10 X.MEP[], still in use, count: 1, list:
  (r0v10 X.MEP[]) from 0x005a: INVOKE (r0v10 X.MEP[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MEP {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BLS("BLS"),
    /* JADX INFO: Fake field, exist only in values array */
    CIVIC("CIVIC"),
    /* JADX INFO: Fake field, exist only in values array */
    EIA("EIA"),
    /* JADX INFO: Fake field, exist only in values array */
    KALSHI("KALSHI"),
    /* JADX INFO: Fake field, exist only in values array */
    KG("KG"),
    /* JADX INFO: Fake field, exist only in values array */
    POLYMARKET("POLYMARKET"),
    /* JADX INFO: Fake field, exist only in values array */
    PYTH("PYTH"),
    /* JADX INFO: Fake field, exist only in values array */
    SPORTRADAR("SPORTRADAR"),
    /* JADX INFO: Fake field, exist only in values array */
    TWC("TWC");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mepArr);
    }

    public MEP(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MEP valueOf(String str) {
        return (MEP) Enum.valueOf(MEP.class, str);
    }

    public static MEP[] values() {
        return (MEP[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
