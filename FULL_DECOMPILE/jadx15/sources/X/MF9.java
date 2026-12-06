package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v22 X.MF9[], still in use, count: 1, list:
  (r0v22 X.MF9[]) from 0x0102: INVOKE (r0v22 X.MF9[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MF9 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EDITS_VIDEO_GEN_QUOTA_BANNER("EDITS_VIDEO_GEN_QUOTA_BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    HATCH_CHAT_CHANNEL_OUT_OF_QUOTA_ADMIN_MESSAGE("HATCH_CHAT_CHANNEL_OUT_OF_QUOTA_ADMIN_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    HATCH_CHAT_CHANNEL_QUOTA_DEPLETED_MESSAGE("HATCH_CHAT_CHANNEL_QUOTA_DEPLETED_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    HATCH_CHAT_CHANNEL_QUOTA_LOW_MESSAGE("HATCH_CHAT_CHANNEL_QUOTA_LOW_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    HATCH_CHAT_NEAR_QUOTA_LIMIT_ADMIN_MESSAGE("HATCH_CHAT_NEAR_QUOTA_LIMIT_ADMIN_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    HATCH_CHAT_OUT_OF_QUOTA_ADMIN_MESSAGE("HATCH_CHAT_OUT_OF_QUOTA_ADMIN_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    HATCH_CHAT_QUOTA_DEPLETED_MESSAGE("HATCH_CHAT_QUOTA_DEPLETED_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    HATCH_CHAT_QUOTA_LOW_MESSAGE("HATCH_CHAT_QUOTA_LOW_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    HATCH_CREDITS_PAGE_SECTION_FOOTER_TEXT("HATCH_CREDITS_PAGE_SECTION_FOOTER_TEXT"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_DIRECT_IMAGE_GEN_QUOTA_BANNER("IG_DIRECT_IMAGE_GEN_QUOTA_BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_FEED_IMAGE_GEN_QUOTA_BANNER("IG_FEED_IMAGE_GEN_QUOTA_BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_STORY_IMAGE_GEN_QUOTA_BANNER("IG_STORY_IMAGE_GEN_QUOTA_BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_STORY_VIDEO_GEN_QUOTA_BANNER("IG_STORY_VIDEO_GEN_QUOTA_BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE_INTENTS_QUOTA_BANNER("IMAGINE_INTENTS_QUOTA_BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE_INTENTS_QUOTA_TOAST("IMAGINE_INTENTS_QUOTA_TOAST"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE_VIDEO_QUOTA_BANNER("IMAGINE_VIDEO_QUOTA_BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE_VIDEO_QUOTA_TOAST("IMAGINE_VIDEO_QUOTA_TOAST"),
    /* JADX INFO: Fake field, exist only in values array */
    TEST_1("TEST_1"),
    /* JADX INFO: Fake field, exist only in values array */
    TEST_2("TEST_2"),
    /* JADX INFO: Fake field, exist only in values array */
    THINK_HARD_QUOTA_BANNER("THINK_HARD_QUOTA_BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    THINK_HARD_QUOTA_TOAST("THINK_HARD_QUOTA_TOAST");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mf9Arr);
    }

    public MF9(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MF9 valueOf(String str) {
        return (MF9) Enum.valueOf(MF9.class, str);
    }

    public static MF9[] values() {
        return (MF9[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
