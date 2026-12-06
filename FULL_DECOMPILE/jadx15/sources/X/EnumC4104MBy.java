package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v10 X.MBy[], still in use, count: 1, list:
  (r0v10 X.MBy[]) from 0x0062: INVOKE (r0v10 X.MBy[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MBy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4104MBy {
    PRIMARY,
    /* JADX INFO: Fake field, exist only in values array */
    PRIMARY_DEEMPHASIZED,
    SECONDARY,
    /* JADX INFO: Fake field, exist only in values array */
    SECONDARY_OPAQUE,
    NO_BACKGROUND,
    DEFAULT,
    /* JADX INFO: Fake field, exist only in values array */
    HIGHLIGHTED,
    MEDIA_OVERLAY,
    /* JADX INFO: Fake field, exist only in values array */
    NO_BACKGROUND_ON_MEDIA,
    /* JADX INFO: Fake field, exist only in values array */
    NO_BACKGROUND_ON_COLOR;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4104MByArr);
    }

    public EnumC4104MBy() {
        super(str, i);
    }

    public static EnumC4104MBy valueOf(String str) {
        return (EnumC4104MBy) Enum.valueOf(EnumC4104MBy.class, str);
    }

    public static EnumC4104MBy[] values() {
        return (EnumC4104MBy[]) A01.clone();
    }
}
