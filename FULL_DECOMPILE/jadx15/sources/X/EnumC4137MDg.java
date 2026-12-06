package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF7' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4137MDg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4137MDg[] A01;
    public static final EnumC4137MDg A02;
    public MEC active;
    public MEC inactive;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4137MDg EF7;

    static {
        MEC mec = MEC.A02;
        MEC mec2 = MEC.A06;
        EnumC4137MDg enumC4137MDg = new EnumC4137MDg(mec, mec2, "PRIMARY", 0);
        EnumC4137MDg enumC4137MDg2 = new EnumC4137MDg(MEC.A03, mec2, "PRIMARY_DEEMPHASIZED", 1);
        A02 = enumC4137MDg2;
        EnumC4137MDg[] enumC4137MDgArr = {enumC4137MDg, enumC4137MDg2, new EnumC4137MDg(MEC.A05, MEC.A08, "PRIMARY_ON_MEDIA", 2), new EnumC4137MDg(MEC.A04, MEC.A07, "PRIMARY_ON_COLOR", 3)};
        A01 = enumC4137MDgArr;
        A00 = 39G.A00(enumC4137MDgArr);
    }

    public EnumC4137MDg(MEC mec, MEC mec2, String str, int i) {
        super(str, i);
        this.active = mec;
        this.inactive = mec2;
    }

    public static EnumC4137MDg valueOf(String str) {
        return (EnumC4137MDg) Enum.valueOf(EnumC4137MDg.class, str);
    }

    public static EnumC4137MDg[] values() {
        return (EnumC4137MDg[]) A01.clone();
    }
}
