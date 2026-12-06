package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MGb[], still in use, count: 1, list:
  (r0v3 X.MGb[]) from 0x002a: INVOKE (r0v3 X.MGb[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MGb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4209MGb {
    A03(0),
    A02(1),
    A04(2);

    public static final /* synthetic */ EnumEntries A00;
    public final 7HS iconName;

    static {
        A00 = 39G.A00(enumC4209MGbArr);
    }

    public EnumC4209MGb(int i) {
        super(str, i);
        this.iconName = 7hs;
    }

    public static final EnumC4209MGb A00(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return A03;
        }
        if (iIntValue == 0) {
            return A02;
        }
        if (iIntValue == 2) {
            return A04;
        }
        return null;
    }

    public static EnumC4209MGb valueOf(String str) {
        return (EnumC4209MGb) Enum.valueOf(EnumC4209MGb.class, str);
    }

    public static EnumC4209MGb[] values() {
        return (EnumC4209MGb[]) A01.clone();
    }
}
