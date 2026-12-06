package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MDk[], still in use, count: 1, list:
  (r0v2 X.MDk[]) from 0x0023: INVOKE (r0v2 X.MDk[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4141MDk {
    A03("android.widget.EditText", 0),
    A02("android.widget.Button", 1);

    public static final /* synthetic */ EnumEntries A00;
    public final String accessibilityRole;
    public final ady iconName;

    static {
        A00 = 39G.A00(enumC4141MDkArr);
    }

    public EnumC4141MDk(String str, int i) {
        super(str, i);
        this.iconName = adyVar;
        this.accessibilityRole = str;
    }

    public static EnumC4141MDk valueOf(String str) {
        return (EnumC4141MDk) Enum.valueOf(EnumC4141MDk.class, str);
    }

    public static EnumC4141MDk[] values() {
        return (EnumC4141MDk[]) A01.clone();
    }
}
