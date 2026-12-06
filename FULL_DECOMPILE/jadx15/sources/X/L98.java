package X;

import android.animation.TimeInterpolator;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF40' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:370)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L98 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ L98[] A01;
    public static final L98 A02;
    public final long activeDurationMs;
    public final TimeInterpolator interpolator;
    public final int orderedElementCount;
    public final long pauseDurationMs;
    public final long staggerIntervalMs;
    public final long totalDurationMs;
    public final String value;

    /* JADX INFO: Fake field, exist only in values array */
    L98 EF40;

    static {
        L98 l98 = new L98(C1656L8x.A08, "CURRENT", "current", 0, 10, 2000L, 0L, 200L);
        A02 = l98;
        TimeInterpolator timeInterpolator = C1656L8x.A09;
        L98[] l98Arr = {l98, new L98(timeInterpolator, "PULSE_SLOW", "pulse_slow", 1, 20, 2000L, 200L, 75L), new L98(timeInterpolator, "PULSE_FAST", "pulse_fast", 2, 20, 1500L, 200L, 50L)};
        A01 = l98Arr;
        A00 = 39G.A00(l98Arr);
    }

    public L98(TimeInterpolator timeInterpolator, String str, String str2, int i, int i2, long j, long j2, long j3) {
        super(str, i);
        this.value = str2;
        this.activeDurationMs = j;
        this.pauseDurationMs = j2;
        this.staggerIntervalMs = j3;
        this.orderedElementCount = i2;
        this.interpolator = timeInterpolator;
        this.totalDurationMs = j + j2;
    }

    public static L98 valueOf(String str) {
        return (L98) Enum.valueOf(L98.class, str);
    }

    public static L98[] values() {
        return (L98[]) A01.clone();
    }
}
