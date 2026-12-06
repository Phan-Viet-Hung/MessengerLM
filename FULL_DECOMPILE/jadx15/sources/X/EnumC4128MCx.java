package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MCx[], still in use, count: 1, list:
  (r0v2 X.MCx[]) from 0x001e: INVOKE (r0v2 X.MCx[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4128MCx {
    A03(0),
    A02(1);

    public static final /* synthetic */ EnumEntries A00;
    public final 1js color;

    static {
        A00 = 39G.A00(enumC4128MCxArr);
    }

    public EnumC4128MCx(int i) {
        super(str, i);
        this.color = 1jsVar;
    }

    public static EnumC4128MCx valueOf(String str) {
        return (EnumC4128MCx) Enum.valueOf(EnumC4128MCx.class, str);
    }

    public static EnumC4128MCx[] values() {
        return (EnumC4128MCx[]) A01.clone();
    }
}
