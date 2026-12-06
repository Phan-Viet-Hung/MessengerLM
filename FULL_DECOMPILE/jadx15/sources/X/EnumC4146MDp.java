package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF5' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4146MDp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4146MDp[] A01;
    public static final EnumC4146MDp A02;
    public static final EnumC4146MDp A03;
    public static final EnumC4146MDp A04;
    public static final EnumC4146MDp A05;
    public final MBJ horizontal;
    public final MBJ vertical;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4146MDp EF5;

    static {
        MBJ mbj = MBJ.START;
        EnumC4146MDp enumC4146MDp = new EnumC4146MDp(mbj, mbj, "TOP_LEFT", 0);
        MBJ mbj2 = MBJ.CENTER;
        EnumC4146MDp enumC4146MDp2 = new EnumC4146MDp(mbj, mbj2, "TOP_CENTER", 1);
        A05 = enumC4146MDp2;
        MBJ mbj3 = MBJ.END;
        EnumC4146MDp enumC4146MDp3 = new EnumC4146MDp(mbj, mbj3, "TOP_RIGHT", 2);
        EnumC4146MDp enumC4146MDp4 = new EnumC4146MDp(mbj3, mbj, "BOTTOM_LEFT", 3);
        A03 = enumC4146MDp4;
        EnumC4146MDp enumC4146MDp5 = new EnumC4146MDp(mbj3, mbj2, "BOTTOM_CENTER", 4);
        A02 = enumC4146MDp5;
        EnumC4146MDp enumC4146MDp6 = new EnumC4146MDp(mbj3, mbj3, "BOTTOM_RIGHT", 5);
        A04 = enumC4146MDp6;
        EnumC4146MDp[] enumC4146MDpArr = {enumC4146MDp, enumC4146MDp2, enumC4146MDp3, enumC4146MDp4, enumC4146MDp5, enumC4146MDp6};
        A01 = enumC4146MDpArr;
        A00 = 39G.A00(enumC4146MDpArr);
    }

    public EnumC4146MDp(MBJ mbj, MBJ mbj2, String str, int i) {
        super(str, i);
        this.vertical = mbj;
        this.horizontal = mbj2;
    }

    public static EnumC4146MDp valueOf(String str) {
        return (EnumC4146MDp) Enum.valueOf(EnumC4146MDp.class, str);
    }

    public static EnumC4146MDp[] values() {
        return (EnumC4146MDp[]) A01.clone();
    }
}
