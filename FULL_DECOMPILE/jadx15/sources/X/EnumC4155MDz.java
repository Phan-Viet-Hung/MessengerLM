package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF70' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:370)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4155MDz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4155MDz[] A01;
    public static final EnumC4155MDz A02;
    public static final EnumC4155MDz A03;
    public static final EnumC4155MDz A04;
    public final boolean contentProtection;
    public 1js outline;
    public 1js progress;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4155MDz EF3;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4155MDz EF70;

    static {
        EnumC4155MDz enumC4155MDz = new EnumC4155MDz(1js.A1p, 1js.A1o, "NEUTRAL", 0, false);
        A03 = enumC4155MDz;
        EnumC4155MDz enumC4155MDz2 = new EnumC4155MDz(1js.A1t, 1js.A1s, "ON_MEDIA", 1, true);
        A04 = enumC4155MDz2;
        EnumC4155MDz enumC4155MDz3 = new EnumC4155MDz(1js.A1l, 1js.A1k, "BLUE", 2, false);
        A02 = enumC4155MDz3;
        EnumC4155MDz enumC4155MDz4 = new EnumC4155MDz(1js.A1n, 1js.A1m, "DISABLED", 3, false);
        1js r9 = 1js.A1v;
        1js r10 = 1js.A1u;
        EnumC4155MDz[] enumC4155MDzArr = {enumC4155MDz, enumC4155MDz2, enumC4155MDz3, enumC4155MDz4, new EnumC4155MDz(r9, r10, "WARNING", 4, false), new EnumC4155MDz(r9, r10, "WARNING_ON_MEDIA", 5, true), new EnumC4155MDz(1js.A1r, 1js.A1q, "ON_COLOR", 6, false)};
        A01 = enumC4155MDzArr;
        A00 = 39G.A00(enumC4155MDzArr);
    }

    public EnumC4155MDz(1js r1, 1js r2, String str, int i, boolean z) {
        super(str, i);
        this.progress = r1;
        this.outline = r2;
        this.contentProtection = z;
    }

    public static EnumC4155MDz valueOf(String str) {
        return (EnumC4155MDz) Enum.valueOf(EnumC4155MDz.class, str);
    }

    public static EnumC4155MDz[] values() {
        return (EnumC4155MDz[]) A01.clone();
    }
}
