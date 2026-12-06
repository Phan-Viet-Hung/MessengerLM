package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MEJ[], still in use, count: 1, list:
  (r0v3 X.MEJ[]) from 0x0024: INVOKE (r0v3 X.MEJ[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MEJ {
    ForceDarkMode,
    ForceLightMode,
    Default;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(mejArr);
    }

    public MEJ() {
        super(str, i);
    }

    public static MEJ valueOf(String str) {
        return (MEJ) Enum.valueOf(MEJ.class, str);
    }

    public static MEJ[] values() {
        return (MEJ[]) A01.clone();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final boolean A00() throws 0Up {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return 1bu.A00();
        }
        throw 18k.A1A();
    }
}
