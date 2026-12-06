package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v18 X.MC4[], still in use, count: 1, list:
  (r0v18 X.MC4[]) from 0x00d5: INVOKE (r0v18 X.MC4[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MC4 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE,
    /* JADX INFO: Fake field, exist only in values array */
    ANIMATE,
    /* JADX INFO: Fake field, exist only in values array */
    BACKDROP,
    EDIT,
    /* JADX INFO: Fake field, exist only in values array */
    EDIT_FLASH,
    /* JADX INFO: Fake field, exist only in values array */
    FEELS,
    /* JADX INFO: Fake field, exist only in values array */
    FLASH,
    /* JADX INFO: Fake field, exist only in values array */
    FLASH_TO_BASE,
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE,
    MEMU,
    /* JADX INFO: Fake field, exist only in values array */
    REIMAGINE,
    /* JADX INFO: Fake field, exist only in values array */
    RESTYLE,
    /* JADX INFO: Fake field, exist only in values array */
    SAM,
    /* JADX INFO: Fake field, exist only in values array */
    STICKERS,
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO,
    /* JADX INFO: Fake field, exist only in values array */
    MEMU_AND_IMAGINE,
    MEMU_STICKERS,
    IMAGINE_USER_UPLOADED_IMAGE;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(mc4Arr);
    }

    public MC4() {
        super(str, i);
    }

    public static MC4 valueOf(String str) {
        return (MC4) Enum.valueOf(MC4.class, str);
    }

    public static MC4[] values() {
        return (MC4[]) A01.clone();
    }
}
