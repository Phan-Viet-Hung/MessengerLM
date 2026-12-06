package com.meta.foa.performancelogging.aibot.promptlogger;

import X.39G;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptAnnotationConstants[], still in use, count: 1, list:
  (r0v7 com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptAnnotationConstants[]) from 0x0061: INVOKE (r0v7 com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptAnnotationConstants[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class FOAMessagingAiVoicePromptAnnotationConstants {
    LOCAL_CALL_ID("local_call_id"),
    TURN_ID("turn_id"),
    LAST_CONTEXT_TOKEN("last_context_token"),
    CONTEXT_TOKEN_LIST("context_token_list"),
    IS_PROACTIVE_PROMPT("is_proactive_prompt"),
    END_REASON("end_reason"),
    IS_FIRST_USER_PROMPT("is_first_user_prompt");

    public static final /* synthetic */ EnumEntries $ENTRIES;
    public final String annotation;

    static {
        $ENTRIES = 39G.A00(fOAMessagingAiVoicePromptAnnotationConstantsArr);
    }

    public FOAMessagingAiVoicePromptAnnotationConstants(String str) {
        super(str, i);
        this.annotation = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FOAMessagingAiVoicePromptAnnotationConstants valueOf(String str) {
        return (FOAMessagingAiVoicePromptAnnotationConstants) Enum.valueOf(FOAMessagingAiVoicePromptAnnotationConstants.class, str);
    }

    public static FOAMessagingAiVoicePromptAnnotationConstants[] values() {
        return (FOAMessagingAiVoicePromptAnnotationConstants[]) $VALUES.clone();
    }

    public final String getAnnotation() {
        return this.annotation;
    }
}
