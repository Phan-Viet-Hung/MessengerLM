package X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: X.MHq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4241MHq implements 07b {
    public static final /* synthetic */ EnumC4241MHq[] A00;
    public static final EnumC4241MHq A01;
    public final String mValue;

    static {
        EnumC4241MHq enumC4241MHqA00 = A00("ADD_TO_PROFILE_PROMPT", 0);
        EnumC4241MHq enumC4241MHqA01 = A00("CANDIDATE_PERCEPTION_SURVEY", 1);
        EnumC4241MHq enumC4241MHqA02 = A00("DATING_ASSISTANT", 2);
        EnumC4241MHq enumC4241MHqA03 = A00("DATING_HOME", 3);
        A01 = enumC4241MHqA03;
        EnumC4241MHq enumC4241MHqA04 = A00("DATING_NON_PROFILING", 4);
        EnumC4241MHq enumC4241MHqA05 = A00("DELETE_SURVEY", 5);
        EnumC4241MHq enumC4241MHqA06 = A00("DIGEST_SURFACE", 6);
        EnumC4241MHq enumC4241MHqA07 = A00("DWS_RESTORE", 7);
        EnumC4241MHq enumC4241MHqA08 = A00("EVENTS_TAB", 8);
        EnumC4241MHq enumC4241MHqA09 = A00("EXPLORE_TAB", 9);
        EnumC4241MHq enumC4241MHqA010 = A00("FEED_INTERESTS_TAB", 10);
        EnumC4241MHq enumC4241MHqA011 = A00("FRIENDING_NON_PROFILING", 11);
        EnumC4241MHq enumC4241MHqA012 = A00("FRIENDING_TAB", 12);
        EnumC4241MHq enumC4241MHqA013 = A00("GROUPS_MALL", 13);
        EnumC4241MHq enumC4241MHqA014 = A00("GROUPS_PROFILE", 14);
        EnumC4241MHq enumC4241MHqA015 = A00("GROUPS_TAB", 15);
        EnumC4241MHq enumC4241MHqA016 = A00("HOT_TAKES_TAB", 16);
        EnumC4241MHq enumC4241MHqA017 = A00("IG_MEDIA_TAB", 17);
        EnumC4241MHq enumC4241MHqA018 = A00("INTERACTION_NUDGE", 18);
        EnumC4241MHq enumC4241MHqA019 = A00("INTERESTED_TAB", 19);
        EnumC4241MHq enumC4241MHqA020 = A00("LIFE_EVENT_QP", 20);
        EnumC4241MHq enumC4241MHqA021 = A00("MATCHES_TAB", 21);
        EnumC4241MHq enumC4241MHqA022 = A00("MATCHMAKER_TAB", 22);
        EnumC4241MHq enumC4241MHqA023 = A00("MEMORY_PAGE", 23);
        EnumC4241MHq enumC4241MHqA024 = A00("MESSAGE_TAB", 24);
        EnumC4241MHq enumC4241MHqA025 = A00("MESSAGE_THREAD_VIEW", 25);
        EnumC4241MHq enumC4241MHqA026 = A00("MUSIC_REORDER", 26);
        EnumC4241MHq[] enumC4241MHqArr = new EnumC4241MHq[51];
        System.arraycopy(new EnumC4241MHq[]{A00("NON_SELF_PROFILE", 27), A00("NOTIFICATION", 28), A00("ONBOARDING", 29), A00("PROFILE_OVERFLOW_MENU", 30), A00("PROFILE_WIZARD", 31), A00("PYMD_FEED", 32), A00("PYMD_NT", 33), A00("PYSC_FEED", 34), A00("QP_IMMERSIVE_VIDEO", 35), A00("REWARD_TAB", 36), A00("ROM_COM_CENTER", 37), A00("SEARCH_NULLSTATE_PYMD", 38), A00("SECOND_LOOK", 39), A00("SECRET_CRUSH", 40), A00("SELF_PROFILE", 41), A00("SELF_PROFILE_EDIT", 42), A00("SETTINGS_TAB", 43), A00("SMART_QUEUE", 44), A00("SPOTLIGHT_TAB", 45), A00("STORIES_TRAY", 46), A00("STORY_VIEWER", 47), A00("USF_SETTINGS_PAGE", 48), A00("VIBE_CHECK_SURFACE", 49), A00("WAITLIST_SURFACE", 50)}, 18m.A1P(new EnumC4241MHq[]{enumC4241MHqA00, enumC4241MHqA01, enumC4241MHqA02, enumC4241MHqA03, enumC4241MHqA04, enumC4241MHqA05, enumC4241MHqA06, enumC4241MHqA07, enumC4241MHqA08, enumC4241MHqA09, enumC4241MHqA010, enumC4241MHqA011, enumC4241MHqA012, enumC4241MHqA013, enumC4241MHqA014, enumC4241MHqA015, enumC4241MHqA016, enumC4241MHqA017, enumC4241MHqA018, enumC4241MHqA019, enumC4241MHqA020, enumC4241MHqA021, enumC4241MHqA022, enumC4241MHqA023, enumC4241MHqA024, enumC4241MHqA025, enumC4241MHqA026}, enumC4241MHqArr) ? 1 : 0, enumC4241MHqArr, 27, 24);
        A00 = enumC4241MHqArr;
    }

    public EnumC4241MHq(String str, int i, String str2) {
        super(str, i);
        this.mValue = str2;
    }

    public static EnumC4241MHq A00(String str, int i) {
        return new EnumC4241MHq(str, i, str);
    }

    public static EnumC4241MHq valueOf(String str) {
        return (EnumC4241MHq) Enum.valueOf(EnumC4241MHq.class, str);
    }

    public static EnumC4241MHq[] values() {
        return (EnumC4241MHq[]) A00.clone();
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
