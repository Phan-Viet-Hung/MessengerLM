package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A04' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MEH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MEH[] A01;
    public static final MEH A02;
    public static final MEH A03;
    public static final MEH A04;
    public static final MEH A05;
    public final float colorAlphaMultiplierDark;
    public final float colorAlphaMultiplierLight;
    public final float cornerRadiusDp;
    public final boolean hasFoaStroke;
    public final int shadowColorDark;
    public final int shadowColorLight;
    public final 3IL shadowColorToken;
    public final float shadowSizeDp;
    public final int verticalOffsetDp;

    static {
        3IL r1 = 3IL.A0V;
        A04 = new MEH(r1, "PRIMARY", 0.1f, 0.1f, 0, 0, true);
        A05 = new MEH(r1, "PRIMARY_FALLBACK", 0.05f, 0.2f, 1, 0, false);
        A02 = new MEH(3IL.A0J, "ELEVATED", 0.2f, 1.0f, 2, 5, false);
        MEH meh = new MEH(3IL.A0N, "PERSISTENT", 0.05f, 0.6f, 3, 5, false);
        A03 = meh;
        MEH[] mehArr = {A04, A05, A02, meh};
        A01 = mehArr;
        A00 = 39G.A00(mehArr);
    }

    public MEH(3IL r3, String str, float f, float f2, int i, int i2, boolean z) {
        super(str, i);
        this.cornerRadiusDp = 4.0f;
        this.shadowSizeDp = 12.0f;
        this.colorAlphaMultiplierLight = f;
        this.colorAlphaMultiplierDark = f2;
        this.shadowColorToken = r3;
        this.hasFoaStroke = z;
        this.verticalOffsetDp = i2;
        this.shadowColorLight = 1ez.A06(r3).A01;
        this.shadowColorDark = 1ez.A06(r3).A00;
    }

    public static MEH valueOf(String str) {
        return (MEH) Enum.valueOf(MEH.class, str);
    }

    public static MEH[] values() {
        return (MEH[]) A01.clone();
    }
}
