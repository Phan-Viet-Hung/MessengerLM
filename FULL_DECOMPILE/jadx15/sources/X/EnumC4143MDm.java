package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MDm[], still in use, count: 1, list:
  (r0v6 X.MDm[]) from 0x0055: INVOKE (r0v6 X.MDm[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4143MDm {
    A02("NEUTRAL", 0),
    A04("ON_MEDIA", 1),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("BLUE", 2),
    /* JADX INFO: Fake field, exist only in values array */
    EF7("DISABLED", 3),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("WARNING", 4),
    A03("ON_COLOR", 5);

    public static final /* synthetic */ EnumEntries A00;
    public 1js outline;
    public 1js progress;

    static {
        A00 = 39G.A00(enumC4143MDmArr);
    }

    public EnumC4143MDm(String str, int i) {
        super(str, i);
        this.progress = 1jsVar;
        this.outline = 1jsVar;
    }

    public static EnumC4143MDm valueOf(String str) {
        return (EnumC4143MDm) Enum.valueOf(EnumC4143MDm.class, str);
    }

    public static EnumC4143MDm[] values() {
        return (EnumC4143MDm[]) A01.clone();
    }
}
