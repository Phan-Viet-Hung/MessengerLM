package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 X.MDw[], still in use, count: 1, list:
  (r0v1 X.MDw[]) from 0x0032: INVOKE (r0v1 X.MDw[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4153MDw {
    A02(1js.A20, "MEDIA", 0),
    A03(null, "SURFACE", 1),
    /* JADX INFO: Fake field, exist only in values array */
    EF41(null, "COLOR", 2);

    public static final /* synthetic */ EnumEntries A00;
    public final 1js activeDotColor;
    public final 1js backgroundColor;
    public final 1js defaultDotColor;

    static {
        A00 = 39G.A00(enumC4153MDwArr);
    }

    public EnumC4153MDw(1js r3, String str, int i) {
        super(str, i);
        this.activeDotColor = 1jsVar;
        this.defaultDotColor = 1jsVar;
        this.backgroundColor = r3;
    }

    public static EnumC4153MDw valueOf(String str) {
        return (EnumC4153MDw) Enum.valueOf(EnumC4153MDw.class, str);
    }

    public static EnumC4153MDw[] values() {
        return (EnumC4153MDw[]) A01.clone();
    }
}
