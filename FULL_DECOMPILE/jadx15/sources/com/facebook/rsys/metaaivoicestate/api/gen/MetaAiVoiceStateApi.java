package com.facebook.rsys.metaaivoicestate.api.gen;

import X.656;
import X.C5556Mro;
import X.hKZ;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MetaAiVoiceStateApi {
    public static 656 CONVERTER = C5556Mro.A00(7);

    public final class CProxy extends MetaAiVoiceStateApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            hKZ.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native MetaAiVoiceStateApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof MetaAiVoiceStateApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendAppLoadSessionConfig(String str);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendAttachments(ArrayList arrayList);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendBotStateMessage(String str);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendContextTokens(ArrayList arrayList, ArrayList arrayList2, int i);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendContextTokensWithSpeculation(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendCreatorBotClientReadyMessage(String str);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendDeepDiveMicPushToTalk(String str, long j, long j2, String str2, long j3);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendDeepDiveMiniPlayerClosed();

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendDeepDiveMiniPlayerClosedInVoiceSession(String str, String str2);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendDeepDiveSelectDiscussedSubject(String str);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendDeepDiveSelectFeedPost(String str);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendDeepDiveSelectFeedPostInVoiceSession(String str, boolean z, String str2);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendDeepDiveSelectFeedPostWithNux(String str, boolean z);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendDeepDiveSelectTopic(String str, String str2);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendEvent(int i);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendEventWithAttachment(int i, String str);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendLocationData(LocationData locationData);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendMessage(String str, ChatHistory chatHistory);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendPrompt(String str, String str2, boolean z);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendPsiToolResponse(PsiToolData psiToolData);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendReadAloudData(ReadAloudData readAloudData);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendReadyForGreeting();

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendSummarizeUnreadToolResponse(SummarizeUnreadToolData summarizeUnreadToolData);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendTap(double d, double d2, long j);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendToolCallResult(MetaAiToolCallResult metaAiToolCallResult);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendTtsSpeedUpdate(double d);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendUserContextUpdate(String str, int i);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendUserMicrophoneUnmuted();

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendVoiceCommandExecutionResult(VoiceCommandExecutionResult voiceCommandExecutionResult);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void switchUgcBot(int i, long j);
    }

    public abstract void sendAppLoadSessionConfig(String str);

    public abstract void sendAttachments(ArrayList arrayList);

    public abstract void sendBotStateMessage(String str);

    public abstract void sendContextTokens(ArrayList arrayList, ArrayList arrayList2, int i);

    public abstract void sendContextTokensWithSpeculation(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i);

    public abstract void sendCreatorBotClientReadyMessage(String str);

    public abstract void sendDeepDiveMicPushToTalk(String str, long j, long j2, String str2, long j3);

    public abstract void sendDeepDiveMiniPlayerClosed();

    public abstract void sendDeepDiveMiniPlayerClosedInVoiceSession(String str, String str2);

    public abstract void sendDeepDiveSelectDiscussedSubject(String str);

    public abstract void sendDeepDiveSelectFeedPost(String str);

    public abstract void sendDeepDiveSelectFeedPostInVoiceSession(String str, boolean z, String str2);

    public abstract void sendDeepDiveSelectFeedPostWithNux(String str, boolean z);

    public abstract void sendDeepDiveSelectTopic(String str, String str2);

    public abstract void sendEvent(int i);

    public abstract void sendEventWithAttachment(int i, String str);

    public abstract void sendLocationData(LocationData locationData);

    public abstract void sendMessage(String str, ChatHistory chatHistory);

    public abstract void sendPrompt(String str, String str2, boolean z);

    public abstract void sendPsiToolResponse(PsiToolData psiToolData);

    public abstract void sendReadAloudData(ReadAloudData readAloudData);

    public abstract void sendReadyForGreeting();

    public abstract void sendSummarizeUnreadToolResponse(SummarizeUnreadToolData summarizeUnreadToolData);

    public abstract void sendTap(double d, double d2, long j);

    public abstract void sendToolCallResult(MetaAiToolCallResult metaAiToolCallResult);

    public abstract void sendTtsSpeedUpdate(double d);

    public abstract void sendUserContextUpdate(String str, int i);

    public abstract void sendUserMicrophoneUnmuted();

    public abstract void sendVoiceCommandExecutionResult(VoiceCommandExecutionResult voiceCommandExecutionResult);

    public abstract void switchUgcBot(int i, long j);
}
