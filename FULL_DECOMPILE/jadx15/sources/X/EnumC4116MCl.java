package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 X.MCl[], still in use, count: 1, list:
  (r0v7 X.MCl[]) from 0x0059: INVOKE (r0v7 X.MCl[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4116MCl {
    /* JADX INFO: Fake field, exist only in values array */
    NAVIGATION_VIDEO("navigation_video"),
    NAVIGATION_BAR("navigation_bar"),
    /* JADX INFO: Fake field, exist only in values array */
    VERTICAL_UFI("vertical_ufi"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_POST_HEADER("video_post_header"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_POST_TEXT("video_post_text"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_SPONSORED_LABEL("video_sponsored_label"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSET("unset");

    public static final /* synthetic */ EnumEntries A00;
    public final String label;

    static {
        A00 = 39G.A00(enumC4116MClArr);
    }

    public EnumC4116MCl(String str) {
        super(str, i);
        this.label = str;
    }

    public static EnumC4116MCl valueOf(String str) {
        return (EnumC4116MCl) Enum.valueOf(EnumC4116MCl.class, str);
    }

    public static EnumC4116MCl[] values() {
        return (EnumC4116MCl[]) A01.clone();
    }
}
