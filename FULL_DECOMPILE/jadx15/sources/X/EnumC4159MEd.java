package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v10 X.MEd[], still in use, count: 1, list:
  (r0v10 X.MEd[]) from 0x005a: INVOKE (r0v10 X.MEd[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MEd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4159MEd {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BOTTOM_CENTER("BOTTOM_CENTER"),
    /* JADX INFO: Fake field, exist only in values array */
    BOTTOM_LEFT("BOTTOM_LEFT"),
    /* JADX INFO: Fake field, exist only in values array */
    BOTTOM_RIGHT("BOTTOM_RIGHT"),
    CENTER_CENTER("CENTER_CENTER"),
    /* JADX INFO: Fake field, exist only in values array */
    CENTER_LEFT("CENTER_LEFT"),
    /* JADX INFO: Fake field, exist only in values array */
    CENTER_RIGHT("CENTER_RIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_CENTER("TOP_CENTER"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEFT("TOP_LEFT"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_RIGHT("TOP_RIGHT");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4159MEdArr);
    }

    public EnumC4159MEd(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4159MEd valueOf(String str) {
        return (EnumC4159MEd) Enum.valueOf(EnumC4159MEd.class, str);
    }

    public static EnumC4159MEd[] values() {
        return (EnumC4159MEd[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
