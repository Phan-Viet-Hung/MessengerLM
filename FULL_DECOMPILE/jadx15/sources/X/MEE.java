package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MEE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MEE[] A01;
    public static final MEE A02;
    public final 4MH cornerRadiusToken;
    public final int heightDip;
    public final int horizontalPaddingDip;
    public final EnumC4248MHx iconSize;
    public final 5vf minWidthToken;
    public final int verticalPaddingDip;

    /* JADX INFO: Fake field, exist only in values array */
    MEE EF0;

    static {
        4MH r2 = 4MH.A0M;
        5vf r3 = 5vf.A0g;
        EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_12;
        MEE mee = new MEE(enumC4248MHx, r2, r3, "SMALL", 0, 4, 2, 16);
        MEE mee2 = new MEE(enumC4248MHx, 4MH.A0L, 5vf.A0f, "MEDIUM", 1, 4, 4, 20);
        MEE mee3 = new MEE(EnumC4248MHx.SIZE_16, 4MH.A0K, 5vf.A0e, "LARGE", 2, 8, 4, 24);
        A02 = mee3;
        MEE[] meeArr = {mee, mee2, mee3};
        A01 = meeArr;
        A00 = 39G.A00(meeArr);
    }

    public MEE(EnumC4248MHx enumC4248MHx, 4MH r2, 5vf r3, String str, int i, int i2, int i3, int i4) {
        super(str, i);
        this.horizontalPaddingDip = i2;
        this.verticalPaddingDip = i3;
        this.cornerRadiusToken = r2;
        this.heightDip = i4;
        this.minWidthToken = r3;
        this.iconSize = enumC4248MHx;
    }

    public static MEE valueOf(String str) {
        return (MEE) Enum.valueOf(MEE.class, str);
    }

    public static MEE[] values() {
        return (MEE[]) A01.clone();
    }
}
