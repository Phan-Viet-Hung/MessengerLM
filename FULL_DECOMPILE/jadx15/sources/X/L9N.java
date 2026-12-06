package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v13 X.L9N[], still in use, count: 1, list:
  (r0v13 X.L9N[]) from 0x008d: INVOKE (r0v13 X.L9N[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class L9N {
    TEXT,
    NUMBER,
    EMAIL,
    PHONE,
    PASSWORD,
    PASSCODE,
    AMOUNT,
    DATE,
    CAP_WORDS,
    CAP_SENTENCES,
    CAP_LETTERS,
    TEXT_NO_SUGGESTIONS,
    URL;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(l9nArr);
    }

    public L9N() {
        super(str, i);
    }

    public static L9N valueOf(String str) {
        return (L9N) Enum.valueOf(L9N.class, str);
    }

    public static L9N[] values() {
        return (L9N[]) A01.clone();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final int A00() throws 0Up {
        switch (ordinal()) {
            case 0:
                return 131073;
            case TonePalette.NEUTRAL /* 1 */:
                return 2;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 33;
            case 3:
                return 3;
            case 4:
                return 129;
            case 5:
                return 18;
            case 6:
                return 12290;
            case 7:
                return 20;
            case 8:
                return 139265;
            case 9:
                return 180225;
            case 10:
                return 135169;
            case 11:
                return 655361;
            case 12:
                return 17;
            default:
                throw 18k.A1A();
        }
    }
}
