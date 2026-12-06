package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 X.MDX[], still in use, count: 1, list:
  (r0v7 X.MDX[]) from 0x0061: INVOKE (r0v7 X.MDX[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDX {
    UNINITIALIZED("uninitialized"),
    TEST("test"),
    FB_SEARCH("fb_search"),
    META_AI("meta_ai"),
    BIZ_AI("biz_ai"),
    THREADS("threads"),
    AI_COACH("ai_coach");

    public static final /* synthetic */ EnumEntries A00;
    public final String stringValue;

    static {
        A00 = 39G.A00(mdxArr);
    }

    public MDX(String str) {
        super(str, i);
        this.stringValue = str;
    }

    public static MDX valueOf(String str) {
        return (MDX) Enum.valueOf(MDX.class, str);
    }

    public static MDX[] values() {
        return (MDX[]) A01.clone();
    }
}
