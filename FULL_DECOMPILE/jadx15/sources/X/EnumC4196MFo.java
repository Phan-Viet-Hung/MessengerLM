package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v12 X.MFo[], still in use, count: 1, list:
  (r0v12 X.MFo[]) from 0x006c: INVOKE (r0v12 X.MFo[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MFo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4196MFo {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    APPLE_HEALTH("APPLE_HEALTH"),
    /* JADX INFO: Fake field, exist only in values array */
    GMAIL("GMAIL"),
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_CALENDAR("GOOGLE_CALENDAR"),
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_CONTACTS("GOOGLE_CONTACTS"),
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_DRIVE("GOOGLE_DRIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_HEALTH_CONNECT("GOOGLE_HEALTH_CONNECT"),
    /* JADX INFO: Fake field, exist only in values array */
    OPENTABLE("OPENTABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    OUTLOOK_CALENDAR("OUTLOOK_CALENDAR"),
    /* JADX INFO: Fake field, exist only in values array */
    OUTLOOK_CONTACTS("OUTLOOK_CONTACTS"),
    /* JADX INFO: Fake field, exist only in values array */
    OUTLOOK_MAIL("OUTLOOK_MAIL"),
    /* JADX INFO: Fake field, exist only in values array */
    TICKETMASTER("TICKETMASTER");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4196MFoArr);
    }

    public EnumC4196MFo(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4196MFo valueOf(String str) {
        return (EnumC4196MFo) Enum.valueOf(EnumC4196MFo.class, str);
    }

    public static EnumC4196MFo[] values() {
        return (EnumC4196MFo[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
