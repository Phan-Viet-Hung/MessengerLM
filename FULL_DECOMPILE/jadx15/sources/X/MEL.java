package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v27 X.MEL[], still in use, count: 1, list:
  (r0v27 X.MEL[]) from 0x0175: INVOKE (r0v27 X.MEL[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MEL {
    HEADLINE0,
    HEADLINE1,
    HEADLINE2,
    HEADLINE3_EMPHASIZED,
    HEADLINE4_EMPHASIZED,
    HEADLINE3,
    HEADLINE4,
    HEADLINE3_DEEMPHASIZED,
    HEADLINE4_DEEMPHASIZED,
    HEADLINE0_DEEMPHASIZED,
    BODY1,
    BODY1_LINK,
    BODY2,
    BODY2_LINK,
    BODY3,
    BODY3_LINK,
    BODY4,
    BODY4_LINK,
    BUTTON1,
    BUTTON2,
    BUTTON3,
    META1,
    META2,
    META3,
    META4,
    META3_LINK,
    META4_LINK;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(melArr);
    }

    public MEL() {
        super(str, i);
    }

    public static MEL valueOf(String str) {
        return (MEL) Enum.valueOf(MEL.class, str);
    }

    public static MEL[] values() {
        return (MEL[]) A01.clone();
    }

    public final int A00(1PS r2) {
        return Math.round(6jp.A01(4MF.A02(r2), this));
    }
}
