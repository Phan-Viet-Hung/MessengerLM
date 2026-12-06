package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MBc[], still in use, count: 1, list:
  (r0v6 X.MBc[]) from 0x003c: INVOKE (r0v6 X.MBc[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MBc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4082MBc {
    /* JADX INFO: Fake field, exist only in values array */
    ASK_META_AI_PROMPTS,
    /* JADX INFO: Fake field, exist only in values array */
    CREATED_FOR_YOU_PROMPTS,
    /* JADX INFO: Fake field, exist only in values array */
    CHAT_META_AI_PROMPTS,
    CHAT_SECTIONED_PROMPTS,
    META_AI_POLL,
    META_AI;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4082MBcArr);
    }

    public EnumC4082MBc() {
        super(str, i);
    }

    public static EnumC4082MBc valueOf(String str) {
        return (EnumC4082MBc) Enum.valueOf(EnumC4082MBc.class, str);
    }

    public static EnumC4082MBc[] values() {
        return (EnumC4082MBc[]) A01.clone();
    }
}
