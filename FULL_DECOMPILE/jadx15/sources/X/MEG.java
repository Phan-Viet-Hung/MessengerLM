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
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MEG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MEG[] A01;
    public static final MEG A02;
    public static final MEG A03;
    public final Integer darkFeedbackReplyHint;
    public final int fill;
    public final int foreground;
    public final int introBody;
    public final Integer replyHint;
    public final int secondaryText;
    public final int sendGlyph;

    static {
        MEG meg = new MEG(-1711276033, null, "STANDARD", 0, 2132345465, 2132345466, 2132345466, 2132345469);
        A03 = meg;
        Integer numA0u = AbstractC1600L6t.A0u();
        MEG meg2 = new MEG(numA0u, numA0u, "DARK_V2", 1, 2132344936, 2132345129, 2132344936, 2132345131);
        A02 = meg2;
        MEG[] megArr = {meg, meg2};
        A01 = megArr;
        A00 = 39G.A00(megArr);
    }

    public MEG(Integer num, Integer num2, String str, int i, int i2, int i3, int i4, int i5) {
        super(str, i);
        this.fill = 2132345128;
        this.foreground = i2;
        this.secondaryText = i3;
        this.introBody = i4;
        this.sendGlyph = i5;
        this.darkFeedbackReplyHint = num;
        this.replyHint = num2;
    }

    public static MEG valueOf(String str) {
        return (MEG) Enum.valueOf(MEG.class, str);
    }

    public static MEG[] values() {
        return (MEG[]) A01.clone();
    }
}
