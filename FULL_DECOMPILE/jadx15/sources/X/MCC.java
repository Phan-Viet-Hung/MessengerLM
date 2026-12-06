package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 X.MCC[], still in use, count: 1, list:
  (r0v7 X.MCC[]) from 0x004a: INVOKE (r0v7 X.MCC[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MCC {
    ON_SURFACE,
    ON_COLOR,
    ON_MEDIA,
    ON_OVERLAY,
    ON_OVERLAY_LIGHT,
    ON_OVERLAY_EXTRA_LIGHT,
    /* JADX INFO: Fake field, exist only in values array */
    ON_USER_GENERATED_CONTENT;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(mccArr);
    }

    public MCC() {
        super(str, i);
    }

    public static MCC valueOf(String str) {
        return (MCC) Enum.valueOf(MCC.class, str);
    }

    public static MCC[] values() {
        return (MCC[]) A01.clone();
    }
}
