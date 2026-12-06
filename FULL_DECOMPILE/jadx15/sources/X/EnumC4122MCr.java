package X;

import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MCr[], still in use, count: 1, list:
  (r0v5 X.MCr[]) from 0x002f: INVOKE (r1v5 X.39G) = (r0v5 X.MCr[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G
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
/* JADX INFO: renamed from: X.MCr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4122MCr {
    /* JADX INFO: Fake field, exist only in values array */
    EVERYONE("EVERYONE"),
    /* JADX INFO: Fake field, exist only in values array */
    FOLLOWING("FOLLOWING"),
    /* JADX INFO: Fake field, exist only in values array */
    MENTIONED("MENTIONED"),
    /* JADX INFO: Fake field, exist only in values array */
    NOBODY("NOBODY"),
    /* JADX INFO: Fake field, exist only in values array */
    VERIFIED("VERIFIED");

    public static final java.util.Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public final String graphqlValue;

    static {
        39G r1 = 39G.A00(enumC4122MCrArr);
        A01 = r1;
        LinkedHashMap linkedHashMapA0m = Dhg.A0m(39C.A00(r1.size()));
        for (Object obj : r1) {
            linkedHashMapA0m.put(((EnumC4122MCr) obj).graphqlValue, obj);
        }
        A00 = linkedHashMapA0m;
    }

    public EnumC4122MCr(String str) {
        super(str, i);
        this.graphqlValue = str;
    }

    public static EnumC4122MCr valueOf(String str) {
        return (EnumC4122MCr) Enum.valueOf(EnumC4122MCr.class, str);
    }

    public static EnumC4122MCr[] values() {
        return (EnumC4122MCr[]) A02.clone();
    }
}
