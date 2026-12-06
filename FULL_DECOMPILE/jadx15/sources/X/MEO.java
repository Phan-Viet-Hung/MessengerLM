package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v27 X.MEO[], still in use, count: 1, list:
  (r0v27 X.MEO[]) from 0x013f: INVOKE (r0v27 X.MEO[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MEO {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BODY1("BODY1"),
    /* JADX INFO: Fake field, exist only in values array */
    BODY1_LINK("BODY1_LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    BODY2("BODY2"),
    /* JADX INFO: Fake field, exist only in values array */
    BODY2_LINK("BODY2_LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    BODY3("BODY3"),
    /* JADX INFO: Fake field, exist only in values array */
    BODY3_LINK("BODY3_LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    BODY4("BODY4"),
    /* JADX INFO: Fake field, exist only in values array */
    BODY4_LINK("BODY4_LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    BUTTON1("BUTTON1"),
    /* JADX INFO: Fake field, exist only in values array */
    BUTTON2("BUTTON2"),
    /* JADX INFO: Fake field, exist only in values array */
    BUTTON3("BUTTON3"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE0("HEADLINE0"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE1("HEADLINE1"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE2("HEADLINE2"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE3("HEADLINE3"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE3_DEEMPHASIZED("HEADLINE3_DEEMPHASIZED"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE3_EMPHASIZED("HEADLINE3_EMPHASIZED"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE4("HEADLINE4"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE4_DEEMPHASIZED("HEADLINE4_DEEMPHASIZED"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADLINE4_EMPHASIZED("HEADLINE4_EMPHASIZED"),
    /* JADX INFO: Fake field, exist only in values array */
    META1("META1"),
    /* JADX INFO: Fake field, exist only in values array */
    META2("META2"),
    /* JADX INFO: Fake field, exist only in values array */
    META3("META3"),
    /* JADX INFO: Fake field, exist only in values array */
    META3_LINK("META3_LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    META4("META4"),
    /* JADX INFO: Fake field, exist only in values array */
    META4_LINK("META4_LINK");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(meoArr);
    }

    public MEO(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MEO valueOf(String str) {
        return (MEO) Enum.valueOf(MEO.class, str);
    }

    public static MEO[] values() {
        return (MEO[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
