package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MDn[], still in use, count: 1, list:
  (r0v4 X.MDn[]) from 0x0035: INVOKE (r0v4 X.MDn[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4144MDn {
    CONSUMPTION_VIEW_IMPRESSION(0, "CONSUMPTION_VIEW_IMPRESSION"),
    REPLY(1, "REPLY"),
    /* JADX INFO: Fake field, exist only in values array */
    ACTIVE_NOW_TRAY_IMPRESSION(2, "ACTIVE_NOW_TRAY_IMPRESSION"),
    REACTION(3, "REACTION");

    public static final /* synthetic */ EnumEntries A00;
    public final Integer intValue;
    public final String stringValue;

    static {
        A00 = 39G.A00(enumC4144MDnArr);
    }

    public EnumC4144MDn(int i, String str) {
        super(str, i);
        this.intValue = num;
        this.stringValue = str;
    }

    public static EnumC4144MDn valueOf(String str) {
        return (EnumC4144MDn) Enum.valueOf(EnumC4144MDn.class, str);
    }

    public static EnumC4144MDn[] values() {
        return (EnumC4144MDn[]) A01.clone();
    }
}
