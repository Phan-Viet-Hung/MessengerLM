package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MDM[], still in use, count: 1, list:
  (r0v5 X.MDM[]) from 0x0032: INVOKE (r0v5 X.MDM[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDM {
    THREAD_ROW(MGB.THREAD_ROW.toString()),
    TRAY_POG(MGB.TRAY_POG.toString()),
    UNKNOWN("");

    public static final java.util.Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public final String rawValue;

    static {
        A01 = 39G.A00(new MDM[]{r6, r4, r0});
        MDM[] mdmArrValues = values();
        ArrayList arrayListA0z = 001.A0z();
        for (MDM mdm : mdmArrValues) {
            if (mdm != UNKNOWN) {
                arrayListA0z.add(mdm);
            }
        }
        LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(arrayListA0z));
        for (Object obj : arrayListA0z) {
            linkedHashMapA0m.put(((MDM) obj).rawValue, obj);
        }
        A00 = linkedHashMapA0m;
    }

    public MDM(String str) {
        super(str, i);
        this.rawValue = str;
    }

    public static MDM valueOf(String str) {
        return (MDM) Enum.valueOf(MDM.class, str);
    }

    public static MDM[] values() {
        return (MDM[]) A02.clone();
    }
}
