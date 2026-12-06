package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MGR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGR[] A01;
    public static final MGR A02;
    public static final MGR A03;
    public static final MGR A04;
    public static final MGR A05;
    public static final MGR A06;
    public static final MGR A07;
    public static final MGR A08;
    public static final MGR A09;
    public static final MGR A0A;
    public static final MGR A0B;
    public static final MGR A0C;
    public static final MGR A0D;
    public static final MGR A0E;
    public static final MGR A0F;

    static {
        MGR mgrA00 = A00("JUMBO", 0);
        MGR mgrA01 = A00("JUMBO_REGULAR", 1);
        MGR mgrA02 = A00("TITLE_1", 2);
        A0B = mgrA02;
        MGR mgrA03 = A00("TITLE_2", 3);
        A0C = mgrA03;
        MGR mgrA04 = A00("TITLE_3", 4);
        A0D = mgrA04;
        MGR mgrA05 = A00("TITLE_3_MEDIUM", 5);
        A0E = mgrA05;
        MGR mgrA06 = A00("TITLE_4", 6);
        A0F = mgrA06;
        MGR mgrA07 = A00("TITLE_4_SEMIBOLD", 7);
        MGR mgrA08 = A00("TITLE_4_MEDIUM", 8);
        MGR mgrA09 = A00("BODY_1", 9);
        A02 = mgrA09;
        MGR mgrA010 = A00("BODY_1_MEDIUM", 10);
        MGR mgrA011 = A00("BODY_1_BOLD", 11);
        A03 = mgrA011;
        MGR mgrA012 = A00("BODY_2", 12);
        A04 = mgrA012;
        MGR mgrA013 = A00("BODY_2_MEDIUM", 13);
        A06 = mgrA013;
        MGR mgrA014 = A00("BODY_2_BOLD", 14);
        A05 = mgrA014;
        MGR mgrA015 = A00("BODY_2_EXTRA_BOLD", 15);
        MGR mgrA016 = A00("META_0", 16);
        MGR mgrA017 = A00("META_0_MEDIUM", 17);
        MGR mgrA018 = A00("META_0_BOLD", 18);
        MGR mgrA019 = A00("META_1", 19);
        A07 = mgrA019;
        MGR mgrA020 = A00("META_1_BOLD", 20);
        A08 = mgrA020;
        MGR mgrA021 = A00("META_2", 21);
        A09 = mgrA021;
        MGR mgrA022 = A00("META_2_BOLD", 22);
        A0A = mgrA022;
        MGR mgrA023 = A00("DISPLAY_JUMBO", 23);
        MGR mgrA024 = A00("DISPLAY_WALLET", 24);
        MGR mgrA025 = A00("DISPLAY_REP", 25);
        MGR mgrA026 = A00("DISPLAY_REP_UNRATED", 26);
        MGR[] mgrArr = new MGR[37];
        System.arraycopy(new MGR[]{A00("DISPLAY_SCORE", 27), A00("INPUT_TEXT", 28), A00("INPUT_PLACEHOLDER", 29), A00("BUTTON_LABEL", 30), A00("BUTTON_MEDIUM_LABEL", 31), A00("BUTTON_SMALL_LABEL", 32), A00("CHIP_LABEL", 33), A00("DISPLAY_WELCOME", 34), A00("DISPLAY_WELCOME_COMPACT", 35), A00("BODY_WELCOME", 36)}, 18m.A1P(new MGR[]{mgrA00, mgrA01, mgrA02, mgrA03, mgrA04, mgrA05, mgrA06, mgrA07, mgrA08, mgrA09, mgrA010, mgrA011, mgrA012, mgrA013, mgrA014, mgrA015, mgrA016, mgrA017, mgrA018, mgrA019, mgrA020, mgrA021, mgrA022, mgrA023, mgrA024, mgrA025, mgrA026}, mgrArr) ? 1 : 0, mgrArr, 27, 10);
        A01 = mgrArr;
        A00 = 39G.A00(mgrArr);
    }

    public MGR(String str, int i) {
        super(str, i);
    }

    public static MGR A00(String str, int i) {
        return new MGR(str, i);
    }

    public static MGR valueOf(String str) {
        return (MGR) Enum.valueOf(MGR.class, str);
    }

    public static MGR[] values() {
        return (MGR[]) A01.clone();
    }
}
