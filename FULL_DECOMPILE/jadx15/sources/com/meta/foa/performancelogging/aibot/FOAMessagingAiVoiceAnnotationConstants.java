package com.meta.foa.performancelogging.aibot;

import X.39G;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v19 com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceAnnotationConstants[], still in use, count: 1, list:
  (r0v19 com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceAnnotationConstants[]) from 0x0138: INVOKE (r0v19 com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceAnnotationConstants[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class FOAMessagingAiVoiceAnnotationConstants {
    APP_SESSION_ID("app_session_id"),
    FAB_APP_SESSION_ID("fab_app_session_id"),
    LOCAL_CALL_ID("local_call_id"),
    IS_CONSENT_FLOW("is_consent_flow"),
    ENTRY_POINT("entry_point"),
    START_SESSION_RESULT("start_session_result"),
    IS_PERMISSION_GRANTED("is_permission_granted"),
    HAS_MIC_PERMISSION_FLOW_TRIGGERED("has_mic_permission_flow_triggered"),
    IS_CONNECTION_DROPPED("is_connection_dropped"),
    IS_MIC_PERMISSION_GRANTED("is_mic_permission_granted"),
    CONNECTION_STATE_END_REASON("connection_state_end_reason"),
    CONNECTION_STATE_END_SUBREASON("connection_state_end_subreason"),
    END_CALL_FROM_BANNER("end_call_from_banner"),
    IS_PROACTIVE_PROMPT("is_proactive_prompt"),
    SHARED_CALL_ID("shared_call_id"),
    IS_INTERNAL_DEBUG_ACTIVE("is_internal_debug_active"),
    IS_AUTO_CONNECT("is_auto_connect"),
    HAS_PREFETCHED_SESSION_CONFIG("has_prefetched_session_config"),
    AUTO_CONNECT_USER_ENGAGED("auto_connect_user_engaged");

    public static final /* synthetic */ EnumEntries $ENTRIES;
    public final String annotation;

    static {
        $ENTRIES = 39G.A00(fOAMessagingAiVoiceAnnotationConstantsArr);
    }

    public FOAMessagingAiVoiceAnnotationConstants(String str) {
        super(str, i);
        this.annotation = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FOAMessagingAiVoiceAnnotationConstants valueOf(String str) {
        return (FOAMessagingAiVoiceAnnotationConstants) Enum.valueOf(FOAMessagingAiVoiceAnnotationConstants.class, str);
    }

    public static FOAMessagingAiVoiceAnnotationConstants[] values() {
        return (FOAMessagingAiVoiceAnnotationConstants[]) $VALUES.clone();
    }

    public final String getAnnotation() {
        return this.annotation;
    }
}
