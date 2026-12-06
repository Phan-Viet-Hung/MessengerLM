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
/* JADX INFO: renamed from: X.MDj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4140MDj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4140MDj[] A01;
    public static final EnumC4140MDj A02;
    public static final EnumC4140MDj A03;
    public final EnumC4090MBk fdsHierarchyLevel;
    public final EnumC4055MAa iconSize;

    static {
        EnumC4055MAa enumC4055MAa = EnumC4055MAa.SIZE_112;
        EnumC4090MBk enumC4090MBk = EnumC4090MBk.LEVEL_2;
        EnumC4140MDj enumC4140MDj = new EnumC4140MDj(enumC4090MBk, enumC4055MAa, "FULLSCREEN", 0);
        A02 = enumC4140MDj;
        EnumC4140MDj enumC4140MDj2 = new EnumC4140MDj(enumC4090MBk, EnumC4055MAa.SIZE_72, "IN_UNIT", 1);
        A03 = enumC4140MDj2;
        EnumC4140MDj[] enumC4140MDjArr = {enumC4140MDj, enumC4140MDj2};
        A01 = enumC4140MDjArr;
        A00 = 39G.A00(enumC4140MDjArr);
    }

    public EnumC4140MDj(EnumC4090MBk enumC4090MBk, EnumC4055MAa enumC4055MAa, String str, int i) {
        super(str, i);
        this.iconSize = enumC4055MAa;
        this.fdsHierarchyLevel = enumC4090MBk;
    }

    public static EnumC4140MDj valueOf(String str) {
        return (EnumC4140MDj) Enum.valueOf(EnumC4140MDj.class, str);
    }

    public static EnumC4140MDj[] values() {
        return (EnumC4140MDj[]) A01.clone();
    }
}
