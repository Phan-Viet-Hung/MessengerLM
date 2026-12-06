package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v19 X.MDb[], still in use, count: 1, list:
  (r0v19 X.MDb[]) from 0x012d: INVOKE (r0v19 X.MDb[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4132MDb {
    IMAGINE("imagine"),
    RESPONSE_CARD("response_card"),
    WRITE_WITH_AI("write_with_ai"),
    WRITE_WITH_AI_MMLLM("write_with_ai_mmllm"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE_EDIT("imagine_edit"),
    IMAGINE_EDIT_BACKDROP("imagine_edit_backdrop"),
    WRITE_WITH_AI_E2EE("write_with_ai_e2ee"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_STORIES_AI_CREATIVE_TOOLS("ig_stories_ai_creative_tools"),
    MUSIC_ASSISTANT("music_assistant"),
    VOICE("voice"),
    /* JADX INFO: Fake field, exist only in values array */
    FAB_VOICE("fab_voice"),
    BIZ_VOICE_AGENT("biz_voice_agent"),
    CONTEXTUAL_VOICE("contextual_voice"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_STORIES_LIPSYNC("ig_stories_lipsync"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_STORIES_AI_TRANSITIONS("ig_stories_ai_transitions"),
    /* JADX INFO: Fake field, exist only in values array */
    AIR_1444("air_1444"),
    CANONICAL_THREAD("canonical_thread"),
    /* JADX INFO: Fake field, exist only in values array */
    SONG_GEN("song_gen"),
    /* JADX INFO: Fake field, exist only in values array */
    PUBLISHING_AGENT("publishing_agent");

    public static final /* synthetic */ EnumEntries A00;
    public final String value;

    static {
        A00 = 39G.A00(enumC4132MDbArr);
    }

    public EnumC4132MDb(String str) {
        super(str, i);
        this.value = str;
    }

    public static EnumC4132MDb valueOf(String str) {
        return (EnumC4132MDb) Enum.valueOf(EnumC4132MDb.class, str);
    }

    public static EnumC4132MDb[] values() {
        return (EnumC4132MDb[]) A01.clone();
    }
}
