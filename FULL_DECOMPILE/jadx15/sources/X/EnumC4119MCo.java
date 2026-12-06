package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MCo[], still in use, count: 1, list:
  (r0v2 X.MCo[]) from 0x001e: INVOKE (r0v2 X.MCo[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4119MCo {
    TEAMS(2132040533),
    /* JADX INFO: Fake field, exist only in values array */
    ALL_GAMES(2132040513);

    public static final /* synthetic */ EnumEntries A00;
    public final int labelRes;

    static {
        A00 = 39G.A00(enumC4119MCoArr);
    }

    public EnumC4119MCo(int i) {
        super(str, i);
        this.labelRes = i;
    }

    public static EnumC4119MCo valueOf(String str) {
        return (EnumC4119MCo) Enum.valueOf(EnumC4119MCo.class, str);
    }

    public static EnumC4119MCo[] values() {
        return (EnumC4119MCo[]) A01.clone();
    }
}
