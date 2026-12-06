package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MFm[], still in use, count: 1, list:
  (r0v4 X.MFm[]) from 0x0028: INVOKE (r0v4 X.MFm[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MFm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4194MFm {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    POSTSEASON("POSTSEASON"),
    /* JADX INFO: Fake field, exist only in values array */
    PRESEASON("PRESEASON"),
    /* JADX INFO: Fake field, exist only in values array */
    REGULAR("REGULAR");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4194MFmArr);
    }

    public EnumC4194MFm(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4194MFm valueOf(String str) {
        return (EnumC4194MFm) Enum.valueOf(EnumC4194MFm.class, str);
    }

    public static EnumC4194MFm[] values() {
        return (EnumC4194MFm[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
