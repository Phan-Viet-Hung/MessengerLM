package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 X.MFO[], still in use, count: 1, list:
  (r0v9 X.MFO[]) from 0x0051: INVOKE (r0v9 X.MFO[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MFO {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADD("ADD"),
    /* JADX INFO: Fake field, exist only in values array */
    ANIMATE("ANIMATE"),
    /* JADX INFO: Fake field, exist only in values array */
    FRAME("FRAME"),
    /* JADX INFO: Fake field, exist only in values array */
    LIGHT("LIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    OTHER("OTHER"),
    /* JADX INFO: Fake field, exist only in values array */
    RETOUCH("RETOUCH"),
    /* JADX INFO: Fake field, exist only in values array */
    SCENE("SCENE"),
    /* JADX INFO: Fake field, exist only in values array */
    STYLE("STYLE");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mfoArr);
    }

    public MFO(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MFO valueOf(String str) {
        return (MFO) Enum.valueOf(MFO.class, str);
    }

    public static MFO[] values() {
        return (MFO[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
