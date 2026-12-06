package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MCc[], still in use, count: 1, list:
  (r0v6 X.MCc[]) from 0x0044: INVOKE (r0v6 X.MCc[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4108MCc {
    A02(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF19(1),
    /* JADX INFO: Fake field, exist only in values array */
    EF29(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF39(3),
    /* JADX INFO: Fake field, exist only in values array */
    EF49(4),
    /* JADX INFO: Fake field, exist only in values array */
    EF59(5);

    public static final /* synthetic */ EnumEntries A00;
    public final ME5 jdfsStyle;

    static {
        A00 = 39G.A00(enumC4108MCcArr);
    }

    public EnumC4108MCc(int i) {
        super(str, i);
        this.jdfsStyle = me5;
    }

    public static EnumC4108MCc valueOf(String str) {
        return (EnumC4108MCc) Enum.valueOf(EnumC4108MCc.class, str);
    }

    public static EnumC4108MCc[] values() {
        return (EnumC4108MCc[]) A01.clone();
    }
}
