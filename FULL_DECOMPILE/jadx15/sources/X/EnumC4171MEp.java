package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 X.MEp[], still in use, count: 1, list:
  (r0v8 X.MEp[]) from 0x0048: INVOKE (r0v8 X.MEp[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MEp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4171MEp {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CULTURAL_TRENDS_AND_NEWS("CULTURAL_TRENDS_AND_NEWS"),
    /* JADX INFO: Fake field, exist only in values array */
    LEARN_GENERAL_KNOWLEDGE("LEARN_GENERAL_KNOWLEDGE"),
    /* JADX INFO: Fake field, exist only in values array */
    STATIC_IMAGINE("STATIC_IMAGINE"),
    /* JADX INFO: Fake field, exist only in values array */
    STATIC_PHOTO("STATIC_PHOTO"),
    /* JADX INFO: Fake field, exist only in values array */
    STATIC_TEXT("STATIC_TEXT"),
    /* JADX INFO: Fake field, exist only in values array */
    STATIC_VOICE("STATIC_VOICE"),
    /* JADX INFO: Fake field, exist only in values array */
    SUPPORT_AND_ADVICE("SUPPORT_AND_ADVICE");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4171MEpArr);
    }

    public EnumC4171MEp(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4171MEp valueOf(String str) {
        return (EnumC4171MEp) Enum.valueOf(EnumC4171MEp.class, str);
    }

    public static EnumC4171MEp[] values() {
        return (EnumC4171MEp[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
