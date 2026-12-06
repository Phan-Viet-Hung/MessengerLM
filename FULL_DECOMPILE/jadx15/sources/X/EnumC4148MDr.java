package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A06' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4148MDr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4148MDr[] A01;
    public static final EnumC4148MDr A02;
    public static final EnumC4148MDr A03;
    public static final EnumC4148MDr A04;
    public static final EnumC4148MDr A05;
    public static final EnumC4148MDr A06;
    public final EnumC4248MHx iconSize;
    public final float pressedStateSize;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4148MDr EF6;

    static {
        EnumC4148MDr enumC4148MDr = new EnumC4148MDr(EnumC4248MHx.SIZE_16, "INLINE", 44.0f, 0);
        A03 = enumC4148MDr;
        EnumC4148MDr enumC4148MDr2 = new EnumC4148MDr(EnumC4248MHx.SIZE_20, "EXTRA_SMALL", 44.0f, 1);
        EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_24;
        EnumC4148MDr enumC4148MDr3 = new EnumC4148MDr(enumC4248MHx, "SMALL", 44.0f, 2);
        A06 = enumC4148MDr3;
        EnumC4148MDr enumC4148MDr4 = new EnumC4148MDr(enumC4248MHx, "FEED", 36.0f, 3);
        A02 = enumC4148MDr4;
        EnumC4248MHx enumC4248MHx2 = EnumC4248MHx.SIZE_32;
        EnumC4148MDr enumC4148MDr5 = new EnumC4148MDr(enumC4248MHx2, "NAVIGATION", 40.0f, 4);
        A05 = enumC4148MDr5;
        EnumC4148MDr enumC4148MDr6 = new EnumC4148MDr(enumC4248MHx2, "LARGE", 48.0f, 5);
        A04 = enumC4148MDr6;
        EnumC4148MDr[] enumC4148MDrArr = {enumC4148MDr, enumC4148MDr2, enumC4148MDr3, enumC4148MDr4, enumC4148MDr5, enumC4148MDr6};
        A01 = enumC4148MDrArr;
        A00 = 39G.A00(enumC4148MDrArr);
    }

    public EnumC4148MDr(EnumC4248MHx enumC4248MHx, String str, float f, int i) {
        super(str, i);
        this.iconSize = enumC4248MHx;
        this.pressedStateSize = f;
    }

    public static EnumC4148MDr valueOf(String str) {
        return (EnumC4148MDr) Enum.valueOf(EnumC4148MDr.class, str);
    }

    public static EnumC4148MDr[] values() {
        return (EnumC4148MDr[]) A01.clone();
    }
}
