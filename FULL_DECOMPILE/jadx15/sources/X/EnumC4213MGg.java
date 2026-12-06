package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: X.MGg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4213MGg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC4213MGg[] A01;
    public static final EnumC4213MGg A02;
    public final String serverValue;

    static {
        EnumC4213MGg enumC4213MGgA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A02 = enumC4213MGgA00;
        EnumC4213MGg enumC4213MGgA01 = A00("ANALYZE_FOR_ME", 1);
        EnumC4213MGg enumC4213MGgA02 = A00("BOOST_MY_LIFE", 2);
        EnumC4213MGg enumC4213MGgA03 = A00("CONTINUE_CONVERSATION", 3);
        EnumC4213MGg enumC4213MGgA04 = A00("EDIT_IMAGE", 4);
        EnumC4213MGg enumC4213MGgA05 = A00("EVERGREEN", 5);
        EnumC4213MGg enumC4213MGgA06 = A00("FOR_YOU", 6);
        EnumC4213MGg enumC4213MGgA07 = A00("GAMES", 7);
        EnumC4213MGg enumC4213MGgA08 = A00("GENERATED_RANKED", 8);
        EnumC4213MGg enumC4213MGgA09 = A00("GENERATED_RANKED_LEARN", 9);
        EnumC4213MGg enumC4213MGgA010 = A00("GENERATED_RANKED_LEARN_AND_TRENDS", 10);
        EnumC4213MGg enumC4213MGgA011 = A00("GENERATED_RANKED_LEARN_V2", 11);
        EnumC4213MGg enumC4213MGgA012 = A00("GENERATED_RANKED_LOCATION", 12);
        EnumC4213MGg enumC4213MGgA013 = A00("GENERATED_RANKED_SUPPORT", 13);
        EnumC4213MGg enumC4213MGgA014 = A00("GENERATED_RANKED_TENDS", 14);
        EnumC4213MGg enumC4213MGgA015 = A00("GENERATED_RANKED_TOP", 15);
        EnumC4213MGg enumC4213MGgA016 = A00("GENERATED_RANKED_V2", 16);
        EnumC4213MGg enumC4213MGgA017 = A00("HEALTH_AND_WELLNESS", 17);
        EnumC4213MGg enumC4213MGgA018 = A00("HOMEWORK_HELP", 18);
        EnumC4213MGg enumC4213MGgA019 = A00("HUMOR", 19);
        EnumC4213MGg enumC4213MGgA020 = A00("HUMOR_AND_ROLEPLAY", 20);
        EnumC4213MGg enumC4213MGgA021 = A00("IMAGINE", 21);
        EnumC4213MGg enumC4213MGgA022 = A00("INFO_GATHERING", 22);
        EnumC4213MGg enumC4213MGgA023 = A00("INJECTED_PROMPTS", 23);
        EnumC4213MGg enumC4213MGgA024 = A00("LATEST_NEWS", 24);
        EnumC4213MGg enumC4213MGgA025 = A00("LEARN", 25);
        EnumC4213MGg enumC4213MGgA026 = A00("MEDIA_GRID", 26);
        EnumC4213MGg[] enumC4213MGgArr = new EnumC4213MGg[42];
        System.arraycopy(new EnumC4213MGg[]{A00("PLAN", 27), A00("RECOMMENDATIONS", 28), A00("ROLEPLAY", 29), A00("SHOPPING", 30), A00("STATIC_AND_GENERATED_MIXED", 31), A00("STAY_UPDATED", 32), A00("SUPPORT_AND_ADVICE", 33), A00("SYSTEM_PROMPT_MODES", 34), A00("TEST", 35), A00("UNKNOWN", 36), A00("VIDEO_REMIX", 37), A00("VOICE", 38), A00("WA_AI_HOME_CAPABILITY", 39), A00("WA_AI_TAB_CAPABILITY", 40), A00("WRITE_FOR_ME", 41)}, 18m.A1P(new EnumC4213MGg[]{enumC4213MGgA00, enumC4213MGgA01, enumC4213MGgA02, enumC4213MGgA03, enumC4213MGgA04, enumC4213MGgA05, enumC4213MGgA06, enumC4213MGgA07, enumC4213MGgA08, enumC4213MGgA09, enumC4213MGgA010, enumC4213MGgA011, enumC4213MGgA012, enumC4213MGgA013, enumC4213MGgA014, enumC4213MGgA015, enumC4213MGgA016, enumC4213MGgA017, enumC4213MGgA018, enumC4213MGgA019, enumC4213MGgA020, enumC4213MGgA021, enumC4213MGgA022, enumC4213MGgA023, enumC4213MGgA024, enumC4213MGgA025, enumC4213MGgA026}, enumC4213MGgArr) ? 1 : 0, enumC4213MGgArr, 27, 15);
        A01 = enumC4213MGgArr;
        A00 = 39G.A00(enumC4213MGgArr);
    }

    public EnumC4213MGg(String str, int i, String str2) {
        super(str, i);
        this.serverValue = str2;
    }

    public static EnumC4213MGg A00(String str, int i) {
        return new EnumC4213MGg(str, i, str);
    }

    public static EnumC4213MGg valueOf(String str) {
        return (EnumC4213MGg) Enum.valueOf(EnumC4213MGg.class, str);
    }

    public static EnumC4213MGg[] values() {
        return (EnumC4213MGg[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
