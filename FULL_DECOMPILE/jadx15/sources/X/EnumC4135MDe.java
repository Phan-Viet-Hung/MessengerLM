package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v26 X.MDe[], still in use, count: 1, list:
  (r0v26 X.MDe[]) from 0x01c0: INVOKE (r0v26 X.MDe[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4135MDe {
    BottomSheetSessionId("bottom_sheet_session_id"),
    ClientButtonClickId("client_button_click_id"),
    ConnectionQuality("connection_quality"),
    DeeplinkEntrypoint("deeplinkEntrypoint"),
    ExternalConversationId("external_conversation_id"),
    GeneratedVideoId("generated_video_id"),
    IsLaunchedInMetaAiThread("is_launched_in_meta_ai_thread"),
    ItemsCountInHistoryList("items_count_in_history_list"),
    NavChain("nav_chain"),
    Prompt("prompt"),
    PromptPieceId("promptPieceId"),
    Referrer("referrer"),
    SceneId("scene_id"),
    Screen("screen"),
    StatusCode("status_code"),
    SurfaceSessionId("surface_session_id"),
    UploadEndTime("upload_end_time"),
    UploadStartTime("upload_start_time"),
    UploadResponse("upload_response"),
    UploadDomain("upload_domain"),
    UploadSize("upload_size"),
    UploadId("upload_id"),
    UploadSuccessfulResult("upload_successful_result"),
    UploadExceptionMessage("upload_exception_message"),
    UserPrompt("user_prompt"),
    /* JADX INFO: Fake field, exist only in values array */
    NuxSessionId("nux_session_id");

    public static final /* synthetic */ EnumEntries A00;
    public final String value;

    static {
        A00 = 39G.A00(enumC4135MDeArr);
    }

    public EnumC4135MDe(String str) {
        super(str, i);
        this.value = str;
    }

    public static EnumC4135MDe valueOf(String str) {
        return (EnumC4135MDe) Enum.valueOf(EnumC4135MDe.class, str);
    }

    public static EnumC4135MDe[] values() {
        return (EnumC4135MDe[]) A01.clone();
    }
}
