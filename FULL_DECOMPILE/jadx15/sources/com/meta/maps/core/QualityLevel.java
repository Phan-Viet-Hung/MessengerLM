package com.meta.maps.core;

import X.39G;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.meta.maps.core.QualityLevel[], still in use, count: 1, list:
  (r0v4 com.meta.maps.core.QualityLevel[]) from 0x002e: INVOKE (r0v4 com.meta.maps.core.QualityLevel[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class QualityLevel {
    UNKNOWN(0),
    HIGH(1),
    MEDIUM(2),
    LOW(3);

    public static final /* synthetic */ EnumEntries $ENTRIES;
    public final int value;

    static {
        $ENTRIES = 39G.A00(qualityLevelArr);
    }

    public QualityLevel(int i) {
        super(str, i);
        this.value = i;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static QualityLevel valueOf(String str) {
        return (QualityLevel) Enum.valueOf(QualityLevel.class, str);
    }

    public static QualityLevel[] values() {
        return (QualityLevel[]) $VALUES.clone();
    }
}
