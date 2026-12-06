package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v13 X.MEw[], still in use, count: 1, list:
  (r0v13 X.MEw[]) from 0x0077: INVOKE (r0v13 X.MEw[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MEw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4178MEw {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIO("AUDIO"),
    /* JADX INFO: Fake field, exist only in values array */
    FLASH_IMAGE("FLASH_IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    FLASH_RECAP_VIDEO("FLASH_RECAP_VIDEO"),
    /* JADX INFO: Fake field, exist only in values array */
    GIF("GIF"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGE("IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_3D("MODEL_3D"),
    /* JADX INFO: Fake field, exist only in values array */
    REEL("REEL"),
    /* JADX INFO: Fake field, exist only in values array */
    STICKER("STICKER"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN("UNKNOWN"),
    /* JADX INFO: Fake field, exist only in values array */
    UPLOADED_IMAGE("UPLOADED_IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO("VIDEO"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_MASK("VIDEO_MASK");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4178MEwArr);
    }

    public EnumC4178MEw(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4178MEw valueOf(String str) {
        return (EnumC4178MEw) Enum.valueOf(EnumC4178MEw.class, str);
    }

    public static EnumC4178MEw[] values() {
        return (EnumC4178MEw[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
