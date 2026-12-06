package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v11 X.MDa[], still in use, count: 1, list:
  (r0v11 X.MDa[]) from 0x0098: INVOKE (r0v11 X.MDa[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4131MDa {
    MENTIONS("notes_nux_mentions"),
    MOOD("notes_nux_moods"),
    LIGHTWEIGHT_REACTIONS("notes_nux_lightweight_reactions"),
    GIF_NOTES("notes_nux_gifs"),
    LYRICS("notes_nux_lyrics"),
    NOTE_EXPIRATION("notes_nux_custom_expiration"),
    COPY_PASTE("notes_nux_copy_paste"),
    PROMPTS("notes_nux_prompts"),
    PUBLIC_AUDIENCE("notes_nux_public_audience"),
    STATUS_COMPOSER_CLOSE_FRIENDS_PRIVACY_PICKER("notes_nux_status_composer_close_friends_privacy_picker"),
    STATUS_COMPOSER_FIRST_OPEN("notes_nux_status_composer_first_open");

    public static final /* synthetic */ EnumEntries A00;
    public final String value;

    static {
        A00 = 39G.A00(enumC4131MDaArr);
    }

    public EnumC4131MDa(String str) {
        super(str, i);
        this.value = str;
    }

    public static EnumC4131MDa valueOf(String str) {
        return (EnumC4131MDa) Enum.valueOf(EnumC4131MDa.class, str);
    }

    public static EnumC4131MDa[] values() {
        return (EnumC4131MDa[]) A01.clone();
    }
}
