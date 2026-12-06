package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A02' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4151MDu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4151MDu[] A01;
    public static final EnumC4151MDu A02;
    public static final EnumC4151MDu A03;
    public static final EnumC4151MDu A04;
    public static final EnumC4151MDu A05;
    public static final EnumC4151MDu A06;
    public static final EnumC4151MDu A07;
    public static final EnumC4151MDu A08;
    public static final EnumC4151MDu A09;
    public final EnumC4248MHx iconSize;
    public final 5vf sizeToken;

    static {
        EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_12;
        EnumC4151MDu enumC4151MDu = new EnumC4151MDu(enumC4248MHx, 5vf.A0W, "EXTRA_EXTRA_EXTRA_SMALL", 0);
        A02 = enumC4151MDu;
        EnumC4151MDu enumC4151MDu2 = new EnumC4151MDu(enumC4248MHx, 5vf.A0V, "EXTRA_EXTRA_SMALL", 1);
        A03 = enumC4151MDu2;
        EnumC4151MDu enumC4151MDu3 = new EnumC4151MDu(EnumC4248MHx.SIZE_16, 5vf.A0U, "EXTRA_SMALL", 2);
        A05 = enumC4151MDu3;
        EnumC4248MHx enumC4248MHx2 = EnumC4248MHx.SIZE_20;
        5vf r4 = 5vf.A0S;
        EnumC4151MDu enumC4151MDu4 = new EnumC4151MDu(enumC4248MHx2, r4, "SMALL", 3);
        A09 = enumC4151MDu4;
        EnumC4151MDu enumC4151MDu5 = new EnumC4151MDu(enumC4248MHx2, 5vf.A0R, "MEDIUM", 4);
        A07 = enumC4151MDu5;
        EnumC4248MHx enumC4248MHx3 = EnumC4248MHx.SIZE_24;
        EnumC4151MDu enumC4151MDu6 = new EnumC4151MDu(enumC4248MHx3, 5vf.A0Q, "LARGE", 5);
        A06 = enumC4151MDu6;
        EnumC4151MDu enumC4151MDu7 = new EnumC4151MDu(enumC4248MHx3, 5vf.A0T, "EXTRA_LARGE", 6);
        A04 = enumC4151MDu7;
        EnumC4151MDu enumC4151MDu8 = new EnumC4151MDu(enumC4248MHx3, r4, "NAVIGATION", 7);
        A08 = enumC4151MDu8;
        EnumC4151MDu[] enumC4151MDuArr = {enumC4151MDu, enumC4151MDu2, enumC4151MDu3, enumC4151MDu4, enumC4151MDu5, enumC4151MDu6, enumC4151MDu7, enumC4151MDu8};
        A01 = enumC4151MDuArr;
        A00 = 39G.A00(enumC4151MDuArr);
    }

    public EnumC4151MDu(EnumC4248MHx enumC4248MHx, 5vf r2, String str, int i) {
        super(str, i);
        this.iconSize = enumC4248MHx;
        this.sizeToken = r2;
    }

    public static EnumC4151MDu valueOf(String str) {
        return (EnumC4151MDu) Enum.valueOf(EnumC4151MDu.class, str);
    }

    public static EnumC4151MDu[] values() {
        return (EnumC4151MDu[]) A01.clone();
    }
}
