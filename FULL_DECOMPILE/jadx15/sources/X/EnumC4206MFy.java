package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 X.MFy[], still in use, count: 1, list:
  (r0v9 X.MFy[]) from 0x0054: INVOKE (r0v9 X.MFy[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MFy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4206MFy {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CSAM_MATCH_FACE_REJECTED("CSAM_MATCH_FACE_REJECTED"),
    /* JADX INFO: Fake field, exist only in values array */
    FACE_NO_MATCH("FACE_NO_MATCH"),
    /* JADX INFO: Fake field, exist only in values array */
    FACE_SIZE_TOO_SMALL("FACE_SIZE_TOO_SMALL"),
    /* JADX INFO: Fake field, exist only in values array */
    MORE_THAN_ONE_FACE_DETECTED("MORE_THAN_ONE_FACE_DETECTED"),
    /* JADX INFO: Fake field, exist only in values array */
    NO_FACE_DETECTED("NO_FACE_DETECTED"),
    /* JADX INFO: Fake field, exist only in values array */
    SUCCESS("SUCCESS"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN("UNKNOWN"),
    VERIFIED("VERIFIED");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4206MFyArr);
    }

    public EnumC4206MFy(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4206MFy valueOf(String str) {
        return (EnumC4206MFy) Enum.valueOf(EnumC4206MFy.class, str);
    }

    public static EnumC4206MFy[] values() {
        return (EnumC4206MFy[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
