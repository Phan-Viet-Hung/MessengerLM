package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 X.MEn[], still in use, count: 1, list:
  (r0v9 X.MEn[]) from 0x0053: INVOKE (r0v9 X.MEn[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MEn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4169MEn {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CAMERA_MEDIA("CAMERA_MEDIA"),
    /* JADX INFO: Fake field, exist only in values array */
    FILE_PICKER("FILE_PICKER"),
    /* JADX INFO: Fake field, exist only in values array */
    LIBRARY_PICKER("LIBRARY_PICKER"),
    /* JADX INFO: Fake field, exist only in values array */
    MEDIA_PICKER("MEDIA_PICKER"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    SUBJECT_EFFECTS("SUBJECT_EFFECTS"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_PRESET("VIDEO_PRESET"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_REMIX("VIDEO_REMIX");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4169MEnArr);
    }

    public EnumC4169MEn(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4169MEn valueOf(String str) {
        return (EnumC4169MEn) Enum.valueOf(EnumC4169MEn.class, str);
    }

    public static EnumC4169MEn[] values() {
        return (EnumC4169MEn[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
