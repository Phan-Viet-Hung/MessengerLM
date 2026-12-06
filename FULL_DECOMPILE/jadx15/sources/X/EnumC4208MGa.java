package X;

import java.util.Iterator;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 X.MGa[], still in use, count: 1, list:
  (r0v9 X.MGa[]) from 0x006f: INVOKE (r0v9 X.MGa[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MGa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4208MGa {
    STYLES("styles"),
    /* JADX INFO: Fake field, exist only in values array */
    IDEAS("ideas"),
    /* JADX INFO: Fake field, exist only in values array */
    FEATURED("featured"),
    /* JADX INFO: Fake field, exist only in values array */
    MOODS("moods"),
    /* JADX INFO: Fake field, exist only in values array */
    LIGHTING("lighting"),
    /* JADX INFO: Fake field, exist only in values array */
    COLORS("colors"),
    /* JADX INFO: Fake field, exist only in values array */
    BACKDROPS("backdrop_suggestions"),
    /* JADX INFO: Fake field, exist only in values array */
    WARDROBE("wardrobe"),
    UNKNOWN("unknown");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverName;

    static {
        A00 = 39G.A00(enumC4208MGaArr);
    }

    public EnumC4208MGa(String str) {
        super(str, i);
        this.serverName = str;
    }

    public static final EnumC4208MGa A00(String str) {
        Object next;
        Iterator it = A00.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!3C9.A0M(((EnumC4208MGa) next).serverName, str, true));
        EnumC4208MGa enumC4208MGa = (EnumC4208MGa) next;
        return enumC4208MGa == null ? UNKNOWN : enumC4208MGa;
    }

    public static EnumC4208MGa valueOf(String str) {
        return (EnumC4208MGa) Enum.valueOf(EnumC4208MGa.class, str);
    }

    public static EnumC4208MGa[] values() {
        return (EnumC4208MGa[]) A01.clone();
    }
}
