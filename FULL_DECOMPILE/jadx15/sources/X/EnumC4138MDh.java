package X;

import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MDh[], still in use, count: 1, list:
  (r0v5 X.MDh[]) from 0x003d: INVOKE (r1v5 X.39G) = (r0v5 X.MDh[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G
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
/* JADX INFO: renamed from: X.MDh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4138MDh {
    /* JADX INFO: Fake field, exist only in values array */
    CERTAIN("🎯", "CERTAIN"),
    /* JADX INFO: Fake field, exist only in values array */
    CONFIDENT("😎", "CONFIDENT"),
    /* JADX INFO: Fake field, exist only in values array */
    FIFTY_FIFTY("⚖️", "FIFTY_FIFTY"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSURE("🤞", "UNSURE"),
    /* JADX INFO: Fake field, exist only in values array */
    GUESSING("🔮", "GUESSING");

    public static final java.util.Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public final String emoji;
    public final String graphqlValue;

    static {
        39G r1 = 39G.A00(enumC4138MDhArr);
        A01 = r1;
        LinkedHashMap linkedHashMapA0m = Dhg.A0m(39C.A00(r1.size()));
        for (Object obj : r1) {
            linkedHashMapA0m.put(((EnumC4138MDh) obj).graphqlValue, obj);
        }
        A00 = linkedHashMapA0m;
    }

    public EnumC4138MDh(String str, String str2) {
        super(str, i);
        this.emoji = str;
        this.graphqlValue = str2;
    }

    public static EnumC4138MDh valueOf(String str) {
        return (EnumC4138MDh) Enum.valueOf(EnumC4138MDh.class, str);
    }

    public static EnumC4138MDh[] values() {
        return (EnumC4138MDh[]) A02.clone();
    }
}
