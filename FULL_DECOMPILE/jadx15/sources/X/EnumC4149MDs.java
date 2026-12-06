package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A07' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4149MDs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4149MDs[] A01;
    public static final EnumC4149MDs A02;
    public static final EnumC4149MDs A03;
    public static final EnumC4149MDs A04;
    public static final EnumC4149MDs A05;
    public static final EnumC4149MDs A06;
    public static final EnumC4149MDs A07;
    public final EnumC4248MHx iconSize;
    public final float pressedStateSize;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4149MDs EF5;

    static {
        EnumC4149MDs enumC4149MDs = new EnumC4149MDs(EnumC4248MHx.SIZE_12, "INLINE_SMALL", 44.0f, 0);
        EnumC4149MDs enumC4149MDs2 = new EnumC4149MDs(EnumC4248MHx.SIZE_16, "INLINE", 44.0f, 1);
        A04 = enumC4149MDs2;
        EnumC4149MDs enumC4149MDs3 = new EnumC4149MDs(EnumC4248MHx.SIZE_20, "EXTRA_SMALL", 44.0f, 2);
        A02 = enumC4149MDs3;
        EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_24;
        EnumC4149MDs enumC4149MDs4 = new EnumC4149MDs(enumC4248MHx, "SMALL", 44.0f, 3);
        A07 = enumC4149MDs4;
        EnumC4149MDs enumC4149MDs5 = new EnumC4149MDs(enumC4248MHx, "FEED", 36.0f, 4);
        A03 = enumC4149MDs5;
        EnumC4149MDs enumC4149MDs6 = new EnumC4149MDs(enumC4248MHx, "NAVIGATION", 40.0f, 5);
        A06 = enumC4149MDs6;
        EnumC4149MDs enumC4149MDs7 = new EnumC4149MDs(enumC4248MHx, "LARGE", 48.0f, 6);
        A05 = enumC4149MDs7;
        EnumC4149MDs[] enumC4149MDsArr = {enumC4149MDs, enumC4149MDs2, enumC4149MDs3, enumC4149MDs4, enumC4149MDs5, enumC4149MDs6, enumC4149MDs7};
        A01 = enumC4149MDsArr;
        A00 = 39G.A00(enumC4149MDsArr);
    }

    public EnumC4149MDs(EnumC4248MHx enumC4248MHx, String str, float f, int i) {
        super(str, i);
        this.iconSize = enumC4248MHx;
        this.pressedStateSize = f;
    }

    public static EnumC4149MDs valueOf(String str) {
        return (EnumC4149MDs) Enum.valueOf(EnumC4149MDs.class, str);
    }

    public static EnumC4149MDs[] values() {
        return (EnumC4149MDs[]) A01.clone();
    }
}
