package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A04' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4150MDt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4150MDt[] A01;
    public static final EnumC4150MDt A02;
    public static final EnumC4150MDt A03;
    public static final EnumC4150MDt A04;
    public static final EnumC4150MDt A05;
    public static final EnumC4150MDt A06;
    public static final EnumC4150MDt A07;
    public static final EnumC4150MDt A08;
    public static final EnumC4150MDt A09;
    public final 1js disabledIconColor;
    public final 1js iconColor;

    static {
        1js r2 = 1js.A1e;
        1js r3 = 1js.A0f;
        EnumC4150MDt enumC4150MDt = new EnumC4150MDt(r2, r3, "PRIMARY", 0);
        A04 = enumC4150MDt;
        EnumC4150MDt enumC4150MDt2 = new EnumC4150MDt(1js.A29, r3, "SECONDARY", 1);
        A07 = enumC4150MDt2;
        1js r4 = 1js.A1g;
        1js r5 = 1js.A0h;
        EnumC4150MDt enumC4150MDt3 = new EnumC4150MDt(r4, r5, "PRIMARY_ON_MEDIA", 2);
        A06 = enumC4150MDt3;
        EnumC4150MDt enumC4150MDt4 = new EnumC4150MDt(1js.A2B, r5, "SECONDARY_ON_MEDIA", 3);
        A09 = enumC4150MDt4;
        1js r6 = 1js.A1f;
        1js r7 = 1js.A0g;
        EnumC4150MDt enumC4150MDt5 = new EnumC4150MDt(r6, r7, "PRIMARY_ON_COLOR", 4);
        A05 = enumC4150MDt5;
        EnumC4150MDt enumC4150MDt6 = new EnumC4150MDt(1js.A2A, r7, "SECONDARY_ON_COLOR", 5);
        A08 = enumC4150MDt6;
        EnumC4150MDt enumC4150MDt7 = new EnumC4150MDt(1js.A01, r3, "HIGHLIGHTED", 6);
        A02 = enumC4150MDt7;
        EnumC4150MDt enumC4150MDt8 = new EnumC4150MDt(1js.A2f, r3, "HIGHLIGHTED_TOGGLE", 7);
        A03 = enumC4150MDt8;
        EnumC4150MDt[] enumC4150MDtArr = {enumC4150MDt, enumC4150MDt2, enumC4150MDt3, enumC4150MDt4, enumC4150MDt5, enumC4150MDt6, enumC4150MDt7, enumC4150MDt8};
        A01 = enumC4150MDtArr;
        A00 = 39G.A00(enumC4150MDtArr);
    }

    public EnumC4150MDt(1js r1, 1js r2, String str, int i) {
        super(str, i);
        this.iconColor = r1;
        this.disabledIconColor = r2;
    }

    public static EnumC4150MDt valueOf(String str) {
        return (EnumC4150MDt) Enum.valueOf(EnumC4150MDt.class, str);
    }

    public static EnumC4150MDt[] values() {
        return (EnumC4150MDt[]) A01.clone();
    }
}
