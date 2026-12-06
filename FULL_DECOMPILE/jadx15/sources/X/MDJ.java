package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MDJ[], still in use, count: 1, list:
  (r0v3 X.MDJ[]) from 0x002d: INVOKE (r0v3 X.MDJ[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDJ {
    MEMORY("memory"),
    DISK("disk"),
    NONE("none");

    public static final /* synthetic */ EnumEntries A00;
    public final String annotationValue;

    static {
        A00 = 39G.A00(mdjArr);
    }

    public MDJ(String str) {
        super(str, i);
        this.annotationValue = str;
    }

    public static MDJ valueOf(String str) {
        return (MDJ) Enum.valueOf(MDJ.class, str);
    }

    public static MDJ[] values() {
        return (MDJ[]) A01.clone();
    }
}
