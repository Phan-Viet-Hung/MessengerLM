package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MCi[], still in use, count: 1, list:
  (r0v4 X.MCi[]) from 0x0031: INVOKE (r0v4 X.MCi[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4113MCi {
    A02(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF19(1),
    /* JADX INFO: Fake field, exist only in values array */
    EF29(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF40(3);

    public static final /* synthetic */ EnumEntries A00;
    public final 69D columnSpacing;

    static {
        A00 = 39G.A00(enumC4113MCiArr);
    }

    public EnumC4113MCi(int i) {
        super(str, i);
        this.columnSpacing = 69d;
    }

    public static EnumC4113MCi valueOf(String str) {
        return (EnumC4113MCi) Enum.valueOf(EnumC4113MCi.class, str);
    }

    public static EnumC4113MCi[] values() {
        return (EnumC4113MCi[]) A01.clone();
    }
}
