package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v25 X.MCS[], still in use, count: 1, list:
  (r0v25 X.MCS[]) from 0x0153: INVOKE (r0v25 X.MCS[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MCS {
    TEXT_PRIMARY,
    TEXT_SECONDARY,
    TEXT_TERTIARY,
    TEXT_DISABLED,
    TEXT_SUCCESS,
    TEXT_ERROR,
    TEXT_ON_MEDIA,
    /* JADX INFO: Fake field, exist only in values array */
    TEXT_ON_MEDIA_SECONDARY,
    TEXT_PLACEHOLDER,
    TEXT_PRIMARY_ON_COLOR,
    SURFACE_PAGE,
    SURFACE_CARD,
    SURFACE_INSET,
    SURFACE_CHIP,
    ICON_PRIMARY,
    ICON_SECONDARY,
    ACCENT,
    BUTTON_PRIMARY_BG,
    BUTTON_PRIMARY_TEXT,
    BUTTON_SECONDARY_BG,
    BUTTON_SECONDARY_TEXT,
    BUTTON_TERTIARY_BG,
    /* JADX INFO: Fake field, exist only in values array */
    BUTTON_TERTIARY_TEXT,
    DIVIDER,
    DIVIDER_STRONG;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(mcsArr);
    }

    public MCS() {
        super(str, i);
    }

    public static MCS valueOf(String str) {
        return (MCS) Enum.valueOf(MCS.class, str);
    }

    public static MCS[] values() {
        return (MCS[]) A01.clone();
    }
}
