package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A03' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4145MDo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4145MDo[] A01;
    public static final EnumC4145MDo A02;
    public static final EnumC4145MDo A03;
    public static final EnumC4145MDo A04;
    public static final EnumC4145MDo A05;
    public final 1js backgroundColor;
    public final 1js textColor;

    static {
        1js r2 = 1js.A2N;
        1js r4 = 1js.A2C;
        EnumC4145MDo enumC4145MDo = new EnumC4145MDo(r2, r4, "DEFAULT", 0);
        A03 = enumC4145MDo;
        EnumC4145MDo enumC4145MDo2 = new EnumC4145MDo(1js.A2j, 1js.A1h, "WASH", 1);
        A05 = enumC4145MDo2;
        EnumC4145MDo enumC4145MDo3 = new EnumC4145MDo(1js.A0K, r4, "DEEMPHASIZED", 2);
        A02 = enumC4145MDo3;
        EnumC4145MDo enumC4145MDo4 = new EnumC4145MDo(1js.A0c, 1js.A1i, "ON_DEVICE_BACKGROUND", 3);
        A04 = enumC4145MDo4;
        EnumC4145MDo[] enumC4145MDoArr = {enumC4145MDo, enumC4145MDo2, enumC4145MDo3, enumC4145MDo4};
        A01 = enumC4145MDoArr;
        A00 = 39G.A00(enumC4145MDoArr);
    }

    public EnumC4145MDo(1js r1, 1js r2, String str, int i) {
        super(str, i);
        this.backgroundColor = r1;
        this.textColor = r2;
    }

    public static EnumC4145MDo valueOf(String str) {
        return (EnumC4145MDo) Enum.valueOf(EnumC4145MDo.class, str);
    }

    public static EnumC4145MDo[] values() {
        return (EnumC4145MDo[]) A01.clone();
    }
}
