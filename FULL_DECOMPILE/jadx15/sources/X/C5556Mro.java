package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.ai.gen.ModelOverrides;
import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioDevice;
import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTask;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerTaskRunner;
import com.facebook.rsys.devxagent.gen.DevXAgentTextAiParams;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.Conversation;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import com.facebook.rsys.metaaivoicestate.api.gen.ReadAloudData;
import com.facebook.rsys.metaaivoicestate.api.gen.RelevantMessage;
import com.facebook.rsys.metaaivoicestate.api.gen.SummarizeUnreadToolData;
import com.facebook.rsys.metaaivoicestate.api.gen.UnreadMessage;
import com.facebook.rsys.metaaivoicestate.gen.ClientInstruction;
import com.facebook.rsys.metaaivoicestate.gen.DeepDiveState;
import com.facebook.rsys.metaaivoicestate.gen.GenAiBizAgentViewModel;
import com.facebook.rsys.metaaivoicestate.gen.GenAiTextPromptViewModel;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiCaption;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiSessionInfo;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiState;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiToolCallCancel;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiToolCallRequest;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceCommand;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.metaaivoicestate.gen.PromptData;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolRequest;
import com.facebook.rsys.metaaivoicestate.gen.S2sConnectionState;
import com.facebook.rsys.metaaivoicestate.gen.StandardizedResponseItem;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.facebook.rsys.metaaivoicestate.gen.UgcBotChangeResult;

/* JADX INFO: renamed from: X.Mro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5556Mro implements 656 {
    public final int $t;

    public C5556Mro(int i) {
        this.$t = i;
    }

    public static C5556Mro A00(int i) {
        return new C5556Mro(i);
    }

    public /* bridge */ /* synthetic */ Object AaO(McfReference mcfReference) {
        switch (this.$t) {
            case 0:
                hKO.A00();
                return ModelOverrides.createFromMcfType(mcfReference);
            case TonePalette.NEUTRAL /* 1 */:
                return AppDrivenAudioDevice.CProxy.createFromMcfType(mcfReference);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return AppDrivenAudioTask.CProxy.createFromMcfType(mcfReference);
            case 3:
                return AudioStateManagerTaskRunner.CProxy.createFromMcfType(mcfReference);
            case 4:
                return DevXAgentTextAiParams.createFromMcfType(mcfReference);
            case 5:
                hKZ.A00();
                return ChatHistory.createFromMcfType(mcfReference);
            case 6:
                hKZ.A00();
                return Conversation.createFromMcfType(mcfReference);
            case 7:
                return MetaAiVoiceStateApi.CProxy.createFromMcfType(mcfReference);
            case 8:
                hKZ.A00();
                return PsiToolData.createFromMcfType(mcfReference);
            case 9:
                hKZ.A00();
                return ReadAloudData.createFromMcfType(mcfReference);
            case 10:
                hKZ.A00();
                return RelevantMessage.createFromMcfType(mcfReference);
            case 11:
                hKZ.A00();
                return SummarizeUnreadToolData.createFromMcfType(mcfReference);
            case 12:
                hKZ.A00();
                return UnreadMessage.createFromMcfType(mcfReference);
            case 13:
                hKa.A00();
                return ClientInstruction.createFromMcfType(mcfReference);
            case 14:
                hKa.A00();
                return DeepDiveState.createFromMcfType(mcfReference);
            case 15:
                hKa.A00();
                return GenAiBizAgentViewModel.createFromMcfType(mcfReference);
            case 16:
                hKa.A00();
                return GenAiTextPromptViewModel.createFromMcfType(mcfReference);
            case 17:
                hKa.A00();
                return MetaAiBotContent.createFromMcfType(mcfReference);
            case 18:
                hKa.A00();
                return MetaAiCaption.createFromMcfType(mcfReference);
            case 19:
                hKa.A00();
                return MetaAiSessionInfo.createFromMcfType(mcfReference);
            case 20:
                hKa.A00();
                return MetaAiState.createFromMcfType(mcfReference);
            case 21:
                hKa.A00();
                return MetaAiToolCallCancel.createFromMcfType(mcfReference);
            case 22:
                hKa.A00();
                return MetaAiToolCallRequest.createFromMcfType(mcfReference);
            case 23:
                hKa.A00();
                return MetaAiUserContent.createFromMcfType(mcfReference);
            case 24:
                hKa.A00();
                return MetaAiVoiceCommand.createFromMcfType(mcfReference);
            case 25:
                return MetaAiVoiceStateProxy.CProxy.createFromMcfType(mcfReference);
            case 26:
                hKa.A00();
                return PromptData.createFromMcfType(mcfReference);
            case 27:
                hKa.A00();
                return PsiToolQueryPlan.createFromMcfType(mcfReference);
            case 28:
                hKa.A00();
                return PsiToolRequest.createFromMcfType(mcfReference);
            case 29:
                hKa.A00();
                return S2sConnectionState.createFromMcfType(mcfReference);
            case 30:
                hKa.A00();
                return StandardizedResponseItem.createFromMcfType(mcfReference);
            case 31:
                hKa.A00();
                return TurnMetaData.createFromMcfType(mcfReference);
            case 32:
                hKa.A00();
                return UgcBotChangeResult.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    public Class CIy() {
        switch (this.$t) {
            case 0:
                return ModelOverrides.class;
            case TonePalette.NEUTRAL /* 1 */:
                return AppDrivenAudioDevice.class;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return AppDrivenAudioTask.class;
            case 3:
                return AudioStateManagerTaskRunner.class;
            case 4:
                return DevXAgentTextAiParams.class;
            case 5:
                return ChatHistory.class;
            case 6:
                return Conversation.class;
            case 7:
                return MetaAiVoiceStateApi.class;
            case 8:
                return PsiToolData.class;
            case 9:
                return ReadAloudData.class;
            case 10:
                return RelevantMessage.class;
            case 11:
                return SummarizeUnreadToolData.class;
            case 12:
                return UnreadMessage.class;
            case 13:
                return ClientInstruction.class;
            case 14:
                return DeepDiveState.class;
            case 15:
                return GenAiBizAgentViewModel.class;
            case 16:
                return GenAiTextPromptViewModel.class;
            case 17:
                return MetaAiBotContent.class;
            case 18:
                return MetaAiCaption.class;
            case 19:
                return MetaAiSessionInfo.class;
            case 20:
                return MetaAiState.class;
            case 21:
                return MetaAiToolCallCancel.class;
            case 22:
                return MetaAiToolCallRequest.class;
            case 23:
                return MetaAiUserContent.class;
            case 24:
                return MetaAiVoiceCommand.class;
            case 25:
                return MetaAiVoiceStateProxy.class;
            case 26:
                return PromptData.class;
            case 27:
                return PsiToolQueryPlan.class;
            case 28:
                return PsiToolRequest.class;
            case 29:
                return S2sConnectionState.class;
            case 30:
                return StandardizedResponseItem.class;
            case 31:
                return TurnMetaData.class;
            case 32:
                return UgcBotChangeResult.class;
            default:
                return null;
        }
    }

    public long DMz() {
        switch (this.$t) {
            case 0:
                hKO.A00();
                long j = ModelOverrides.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = ModelOverrides.nativeGetMcfTypeId();
                ModelOverrides.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case TonePalette.NEUTRAL /* 1 */:
                long j2 = AppDrivenAudioDevice.CProxy.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = AppDrivenAudioDevice.CProxy.nativeGetMcfTypeId();
                AppDrivenAudioDevice.CProxy.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                long j3 = AppDrivenAudioTask.CProxy.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = AppDrivenAudioTask.CProxy.nativeGetMcfTypeId();
                AppDrivenAudioTask.CProxy.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            case 3:
                long j4 = AudioStateManagerTaskRunner.CProxy.sMcfTypeId;
                if (j4 != 0) {
                    return j4;
                }
                long jNativeGetMcfTypeId4 = AudioStateManagerTaskRunner.CProxy.nativeGetMcfTypeId();
                AudioStateManagerTaskRunner.CProxy.sMcfTypeId = jNativeGetMcfTypeId4;
                return jNativeGetMcfTypeId4;
            case 4:
                long j5 = DevXAgentTextAiParams.sMcfTypeId;
                if (j5 != 0) {
                    return j5;
                }
                long jNativeGetMcfTypeId5 = DevXAgentTextAiParams.nativeGetMcfTypeId();
                DevXAgentTextAiParams.sMcfTypeId = jNativeGetMcfTypeId5;
                return jNativeGetMcfTypeId5;
            case 5:
                hKZ.A00();
                long j6 = ChatHistory.sMcfTypeId;
                if (j6 != 0) {
                    return j6;
                }
                long jNativeGetMcfTypeId6 = ChatHistory.nativeGetMcfTypeId();
                ChatHistory.sMcfTypeId = jNativeGetMcfTypeId6;
                return jNativeGetMcfTypeId6;
            case 6:
                hKZ.A00();
                long j7 = Conversation.sMcfTypeId;
                if (j7 != 0) {
                    return j7;
                }
                long jNativeGetMcfTypeId7 = Conversation.nativeGetMcfTypeId();
                Conversation.sMcfTypeId = jNativeGetMcfTypeId7;
                return jNativeGetMcfTypeId7;
            case 7:
                long j8 = MetaAiVoiceStateApi.CProxy.sMcfTypeId;
                if (j8 != 0) {
                    return j8;
                }
                long jNativeGetMcfTypeId8 = MetaAiVoiceStateApi.CProxy.nativeGetMcfTypeId();
                MetaAiVoiceStateApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId8;
                return jNativeGetMcfTypeId8;
            case 8:
                hKZ.A00();
                long j9 = PsiToolData.sMcfTypeId;
                if (j9 != 0) {
                    return j9;
                }
                long jNativeGetMcfTypeId9 = PsiToolData.nativeGetMcfTypeId();
                PsiToolData.sMcfTypeId = jNativeGetMcfTypeId9;
                return jNativeGetMcfTypeId9;
            case 9:
                hKZ.A00();
                long j10 = ReadAloudData.sMcfTypeId;
                if (j10 != 0) {
                    return j10;
                }
                long jNativeGetMcfTypeId10 = ReadAloudData.nativeGetMcfTypeId();
                ReadAloudData.sMcfTypeId = jNativeGetMcfTypeId10;
                return jNativeGetMcfTypeId10;
            case 10:
                hKZ.A00();
                long j11 = RelevantMessage.sMcfTypeId;
                if (j11 != 0) {
                    return j11;
                }
                long jNativeGetMcfTypeId11 = RelevantMessage.nativeGetMcfTypeId();
                RelevantMessage.sMcfTypeId = jNativeGetMcfTypeId11;
                return jNativeGetMcfTypeId11;
            case 11:
                hKZ.A00();
                long j12 = SummarizeUnreadToolData.sMcfTypeId;
                if (j12 != 0) {
                    return j12;
                }
                long jNativeGetMcfTypeId12 = SummarizeUnreadToolData.nativeGetMcfTypeId();
                SummarizeUnreadToolData.sMcfTypeId = jNativeGetMcfTypeId12;
                return jNativeGetMcfTypeId12;
            case 12:
                hKZ.A00();
                long j13 = UnreadMessage.sMcfTypeId;
                if (j13 != 0) {
                    return j13;
                }
                long jNativeGetMcfTypeId13 = UnreadMessage.nativeGetMcfTypeId();
                UnreadMessage.sMcfTypeId = jNativeGetMcfTypeId13;
                return jNativeGetMcfTypeId13;
            case 13:
                hKa.A00();
                long j14 = ClientInstruction.sMcfTypeId;
                if (j14 != 0) {
                    return j14;
                }
                long jNativeGetMcfTypeId14 = ClientInstruction.nativeGetMcfTypeId();
                ClientInstruction.sMcfTypeId = jNativeGetMcfTypeId14;
                return jNativeGetMcfTypeId14;
            case 14:
                hKa.A00();
                long j15 = DeepDiveState.sMcfTypeId;
                if (j15 != 0) {
                    return j15;
                }
                long jNativeGetMcfTypeId15 = DeepDiveState.nativeGetMcfTypeId();
                DeepDiveState.sMcfTypeId = jNativeGetMcfTypeId15;
                return jNativeGetMcfTypeId15;
            case 15:
                hKa.A00();
                long j16 = GenAiBizAgentViewModel.sMcfTypeId;
                if (j16 != 0) {
                    return j16;
                }
                long jNativeGetMcfTypeId16 = GenAiBizAgentViewModel.nativeGetMcfTypeId();
                GenAiBizAgentViewModel.sMcfTypeId = jNativeGetMcfTypeId16;
                return jNativeGetMcfTypeId16;
            case 16:
                hKa.A00();
                long j17 = GenAiTextPromptViewModel.sMcfTypeId;
                if (j17 != 0) {
                    return j17;
                }
                long jNativeGetMcfTypeId17 = GenAiTextPromptViewModel.nativeGetMcfTypeId();
                GenAiTextPromptViewModel.sMcfTypeId = jNativeGetMcfTypeId17;
                return jNativeGetMcfTypeId17;
            case 17:
                hKa.A00();
                long j18 = MetaAiBotContent.sMcfTypeId;
                if (j18 != 0) {
                    return j18;
                }
                long jNativeGetMcfTypeId18 = MetaAiBotContent.nativeGetMcfTypeId();
                MetaAiBotContent.sMcfTypeId = jNativeGetMcfTypeId18;
                return jNativeGetMcfTypeId18;
            case 18:
                hKa.A00();
                long j19 = MetaAiCaption.sMcfTypeId;
                if (j19 != 0) {
                    return j19;
                }
                long jNativeGetMcfTypeId19 = MetaAiCaption.nativeGetMcfTypeId();
                MetaAiCaption.sMcfTypeId = jNativeGetMcfTypeId19;
                return jNativeGetMcfTypeId19;
            case 19:
                hKa.A00();
                long j20 = MetaAiSessionInfo.sMcfTypeId;
                if (j20 != 0) {
                    return j20;
                }
                long jNativeGetMcfTypeId20 = MetaAiSessionInfo.nativeGetMcfTypeId();
                MetaAiSessionInfo.sMcfTypeId = jNativeGetMcfTypeId20;
                return jNativeGetMcfTypeId20;
            case 20:
                hKa.A00();
                long j21 = MetaAiState.sMcfTypeId;
                if (j21 != 0) {
                    return j21;
                }
                long jNativeGetMcfTypeId21 = MetaAiState.nativeGetMcfTypeId();
                MetaAiState.sMcfTypeId = jNativeGetMcfTypeId21;
                return jNativeGetMcfTypeId21;
            case 21:
                hKa.A00();
                long j22 = MetaAiToolCallCancel.sMcfTypeId;
                if (j22 != 0) {
                    return j22;
                }
                long jNativeGetMcfTypeId22 = MetaAiToolCallCancel.nativeGetMcfTypeId();
                MetaAiToolCallCancel.sMcfTypeId = jNativeGetMcfTypeId22;
                return jNativeGetMcfTypeId22;
            case 22:
                hKa.A00();
                long j23 = MetaAiToolCallRequest.sMcfTypeId;
                if (j23 != 0) {
                    return j23;
                }
                long jNativeGetMcfTypeId23 = MetaAiToolCallRequest.nativeGetMcfTypeId();
                MetaAiToolCallRequest.sMcfTypeId = jNativeGetMcfTypeId23;
                return jNativeGetMcfTypeId23;
            case 23:
                hKa.A00();
                long j24 = MetaAiUserContent.sMcfTypeId;
                if (j24 != 0) {
                    return j24;
                }
                long jNativeGetMcfTypeId24 = MetaAiUserContent.nativeGetMcfTypeId();
                MetaAiUserContent.sMcfTypeId = jNativeGetMcfTypeId24;
                return jNativeGetMcfTypeId24;
            case 24:
                hKa.A00();
                long j25 = MetaAiVoiceCommand.sMcfTypeId;
                if (j25 != 0) {
                    return j25;
                }
                long jNativeGetMcfTypeId25 = MetaAiVoiceCommand.nativeGetMcfTypeId();
                MetaAiVoiceCommand.sMcfTypeId = jNativeGetMcfTypeId25;
                return jNativeGetMcfTypeId25;
            case 25:
                long j26 = MetaAiVoiceStateProxy.CProxy.sMcfTypeId;
                if (j26 != 0) {
                    return j26;
                }
                long jNativeGetMcfTypeId26 = MetaAiVoiceStateProxy.CProxy.nativeGetMcfTypeId();
                MetaAiVoiceStateProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId26;
                return jNativeGetMcfTypeId26;
            case 26:
                hKa.A00();
                long j27 = PromptData.sMcfTypeId;
                if (j27 != 0) {
                    return j27;
                }
                long jNativeGetMcfTypeId27 = PromptData.nativeGetMcfTypeId();
                PromptData.sMcfTypeId = jNativeGetMcfTypeId27;
                return jNativeGetMcfTypeId27;
            case 27:
                hKa.A00();
                long j28 = PsiToolQueryPlan.sMcfTypeId;
                if (j28 != 0) {
                    return j28;
                }
                long jNativeGetMcfTypeId28 = PsiToolQueryPlan.nativeGetMcfTypeId();
                PsiToolQueryPlan.sMcfTypeId = jNativeGetMcfTypeId28;
                return jNativeGetMcfTypeId28;
            case 28:
                hKa.A00();
                long j29 = PsiToolRequest.sMcfTypeId;
                if (j29 != 0) {
                    return j29;
                }
                long jNativeGetMcfTypeId29 = PsiToolRequest.nativeGetMcfTypeId();
                PsiToolRequest.sMcfTypeId = jNativeGetMcfTypeId29;
                return jNativeGetMcfTypeId29;
            case 29:
                hKa.A00();
                long j30 = S2sConnectionState.sMcfTypeId;
                if (j30 != 0) {
                    return j30;
                }
                long jNativeGetMcfTypeId30 = S2sConnectionState.nativeGetMcfTypeId();
                S2sConnectionState.sMcfTypeId = jNativeGetMcfTypeId30;
                return jNativeGetMcfTypeId30;
            case 30:
                hKa.A00();
                long j31 = StandardizedResponseItem.sMcfTypeId;
                if (j31 != 0) {
                    return j31;
                }
                long jNativeGetMcfTypeId31 = StandardizedResponseItem.nativeGetMcfTypeId();
                StandardizedResponseItem.sMcfTypeId = jNativeGetMcfTypeId31;
                return jNativeGetMcfTypeId31;
            case 31:
                hKa.A00();
                long j32 = TurnMetaData.sMcfTypeId;
                if (j32 != 0) {
                    return j32;
                }
                long jNativeGetMcfTypeId32 = TurnMetaData.nativeGetMcfTypeId();
                TurnMetaData.sMcfTypeId = jNativeGetMcfTypeId32;
                return jNativeGetMcfTypeId32;
            case 32:
                hKa.A00();
                long j33 = UgcBotChangeResult.sMcfTypeId;
                if (j33 != 0) {
                    return j33;
                }
                long jNativeGetMcfTypeId33 = UgcBotChangeResult.nativeGetMcfTypeId();
                UgcBotChangeResult.sMcfTypeId = jNativeGetMcfTypeId33;
                return jNativeGetMcfTypeId33;
            default:
                return 0L;
        }
    }
}
