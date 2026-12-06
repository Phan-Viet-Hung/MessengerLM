package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v20 X.MI2[], still in use, count: 1, list:
  (r0v20 X.MI2[]) from 0x00e9: INVOKE (r0v20 X.MI2[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MI2 implements NSA {
    SIZE_16(2J6.A0G()),
    SIZE_20(2J6.A0H()),
    SIZE_24(2J6.A0J()),
    SIZE_28(2J6.A0d(28)),
    SIZE_32(2J6.A0K()),
    SIZE_40(2J6.A0B()),
    SIZE_52(2J6.A0d(52)),
    SIZE_54(2J6.A0d(54)),
    SIZE_60(2J6.A0L()),
    SIZE_72(2J6.A0d(72)),
    SIZE_96(2J6.A0d(96)),
    SIZE_132(2J6.A0d(132)),
    SIZE_172(2J6.A0d(172));

    public static final /* synthetic */ EnumEntries A00;
    public final long dp;

    static {
        A00 = 39G.A00(mi2Arr);
    }

    public MI2(long j) {
        super(str, i);
        this.dp = j;
    }

    public static MI2 valueOf(String str) {
        return (MI2) Enum.valueOf(MI2.class, str);
    }

    public static MI2[] values() {
        return (MI2[]) A01.clone();
    }

    @Override // X.NSA
    public long FuS() {
        return this.dp;
    }
}
