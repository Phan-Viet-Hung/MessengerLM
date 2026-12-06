package X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A08' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MI0 implements NQI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI0[] A01;

    @Deprecated(message = "Use SECONDARY instead. DEFAULT encoded parent content type in the name.", replaceWith = @ReplaceWith(expression = "SECONDARY", imports = {}))
    public static final MI0 A02;

    @Deprecated(message = "Use PRIMARY_DEEMPHASIZED instead. HIGHLIGHTED encoded parent content type in the name.", replaceWith = @ReplaceWith(expression = "PRIMARY_DEEMPHASIZED", imports = {}))
    public static final MI0 A03;

    @Deprecated(message = "Use SECONDARY_ON_MEDIA instead. MEDIA_OVERLAY encoded parent content type in the name.", replaceWith = @ReplaceWith(expression = "SECONDARY_ON_MEDIA", imports = {}))
    public static final MI0 A04;
    public static final MI0 A05;
    public static final MI0 A06;
    public static final MI0 A07;
    public static final MI0 A08;
    public static final MI0 A09;
    public static final MI0 A0A;
    public static final MI0 A0B;
    public static final MI0 A0C;
    public static final MI0 A0D;
    public static final MI0 A0E;
    public static final MI0 A0F;
    public static final MI0 A0G;
    public static final MI0 A0H;
    public final 1js containerColor;
    public final 1js disabledContainerColor;
    public final 1js disabledIconColor;
    public final 1js disabledLabelColor;
    public final 1js iconColor;
    public final 1js labelColor;
    public final 5LO outerBorder;

    static {
        1js r13 = 1js.A1U;
        1js r14 = 1js.A1R;
        1js r15 = 1js.A1h;
        1js r16 = 1js.A0e;
        1js r17 = 1js.A0f;
        1js r18 = 1js.A0i;
        MI0 mi0 = new MI0(r13, r14, r15, r16, r17, r18, null, "PRIMARY", 0);
        A08 = mi0;
        1js r21 = 1js.A1W;
        1js r22 = 1js.A1T;
        1js r23 = 1js.A1j;
        1js r25 = 1js.A0h;
        1js r26 = 1js.A0k;
        MI0 mi1 = new MI0(r21, r22, r23, r16, r25, r26, 5LO.A0E, "PRIMARY_ON_MEDIA", 1);
        A0D = mi1;
        1js r28 = 1js.A1V;
        1js r29 = 1js.A1S;
        1js r30 = 1js.A1i;
        1js r32 = 1js.A0g;
        1js r33 = 1js.A0j;
        MI0 mi2 = new MI0(r28, r29, r30, r16, r32, r33, null, "PRIMARY_ON_COLOR", 2);
        A0C = mi2;
        MI0 mi3 = new MI0(1js.A1c, 1js.A1b, r15, r16, r17, r18, null, "PRIMARY_DEEMPHASIZED", 3);
        A09 = mi3;
        1js r24 = 1js.A24;
        1js r27 = 1js.A20;
        MI0 mi4 = new MI0(r24, r27, r23, r16, r25, r26, null, "PRIMARY_DEEMPHASIZED_ON_MEDIA", 4);
        A0B = mi4;
        1js r210 = 1js.A23;
        1js r211 = 1js.A1z;
        MI0 mi5 = new MI0(r210, r211, r30, r16, r32, r33, null, "PRIMARY_DEEMPHASIZED_ON_COLOR", 5);
        A0A = mi5;
        1js r35 = 1js.A1e;
        1js r36 = 1js.A1y;
        MI0 mi6 = new MI0(r35, r36, r15, r16, r17, r18, null, "SECONDARY", 6);
        A0E = mi6;
        1js r38 = 1js.A1g;
        MI0 mi7 = new MI0(r38, r27, r23, r16, r25, r26, null, "SECONDARY_ON_MEDIA", 7);
        A0G = mi7;
        1js r40 = 1js.A1f;
        MI0 mi8 = new MI0(r40, r211, r30, r16, r32, r33, null, "SECONDARY_ON_COLOR", 8);
        A0F = mi8;
        MI0 mi9 = new MI0(1js.A22, 1js.A21, r15, r16, r17, r18, null, "SECONDARY_OPAQUE", 9);
        A0H = mi9;
        1js r43 = 1js.A08;
        MI0 mi10 = new MI0(r35, r43, r15, r43, r17, r18, null, "NO_BACKGROUND", 10);
        A05 = mi10;
        MI0 mi11 = new MI0(r38, r43, r23, r43, r25, r26, null, "NO_BACKGROUND_ON_MEDIA", 11);
        A07 = mi11;
        MI0 mi12 = new MI0(r40, r43, r30, r43, r32, r33, null, "NO_BACKGROUND_ON_COLOR", 12);
        A06 = mi12;
        MI0 mi13 = new MI0(r35, r36, r15, r16, r17, r18, null, "DEFAULT", 13);
        A02 = mi13;
        1js r212 = 1js.A2f;
        MI0 mi14 = new MI0(r212, 1js.A2e, r212, r16, r17, r18, null, "HIGHLIGHTED", 14);
        A03 = mi14;
        MI0 mi15 = new MI0(r38, r27, r23, r16, r25, r26, null, "MEDIA_OVERLAY", 15);
        A04 = mi15;
        MI0[] mi0Arr = {mi0, mi1, mi2, mi3, mi4, mi5, mi6, mi7, mi8, mi9, mi10, mi11, mi12, mi13, mi14, mi15};
        A01 = mi0Arr;
        A00 = 39G.A00(mi0Arr);
    }

    public MI0(1js r1, 1js r2, 1js r3, 1js r4, 1js r5, 1js r6, 5LO r7, String str, int i) {
        super(str, i);
        this.iconColor = r1;
        this.containerColor = r2;
        this.labelColor = r3;
        this.disabledContainerColor = r4;
        this.disabledIconColor = r5;
        this.disabledLabelColor = r6;
        this.outerBorder = r7;
    }

    public static MI0 valueOf(String str) {
        return (MI0) Enum.valueOf(MI0.class, str);
    }

    public static MI0[] values() {
        return (MI0[]) A01.clone();
    }
}
