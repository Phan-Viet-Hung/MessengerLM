package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 X.MEu[], still in use, count: 1, list:
  (r0v8 X.MEu[]) from 0x004a: INVOKE (r0v8 X.MEu[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MEu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4176MEu {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CAMERA_ROLL_IMAGES("CAMERA_ROLL_IMAGES"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGE_WITH_TEXT("IMAGE_WITH_TEXT"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE_USER_UPLOADED_IMAGE("IMAGINE_USER_UPLOADED_IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    PROMPT_TO_ANIMATE("PROMPT_TO_ANIMATE"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT_ONLY("TEXT_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_ONLY("VIDEO_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_WITH_TEXT("VIDEO_WITH_TEXT");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4176MEuArr);
    }

    public EnumC4176MEu(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4176MEu valueOf(String str) {
        return (EnumC4176MEu) Enum.valueOf(EnumC4176MEu.class, str);
    }

    public static EnumC4176MEu[] values() {
        return (EnumC4176MEu[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
