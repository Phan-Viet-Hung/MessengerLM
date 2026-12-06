package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MAI[], still in use, count: 1, list:
  (r0v6 X.MAI[]) from 0x0037: INVOKE (r0v6 X.MAI[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MAI {
    /* JADX INFO: Fake field, exist only in values array */
    AI_BACKDROP,
    /* JADX INFO: Fake field, exist only in values array */
    PHOTO_MOD_EDIT,
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE_ANIMATE,
    /* JADX INFO: Fake field, exist only in values array */
    FACE_SWAP,
    /* JADX INFO: Fake field, exist only in values array */
    ADD_ME,
    /* JADX INFO: Fake field, exist only in values array */
    WARDROBE;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(maiArr);
    }

    public MAI() {
        super(str, i);
    }

    public static MAI valueOf(String str) {
        return (MAI) Enum.valueOf(MAI.class, str);
    }

    public static MAI[] values() {
        return (MAI[]) A01.clone();
    }
}
