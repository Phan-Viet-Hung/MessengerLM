package com.facebook.rsys.devxagent.gen;

import X.001;
import X.002;
import X.18o;
import X.4HW;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class DevXAgentTextAiParams {
    public static 656 CONVERTER = C5556Mro.A00(4);
    public static long sMcfTypeId;
    public final String agentCommandId;
    public final int commandType;
    public final String conversationId;
    public final String messageText;
    public final boolean streamResponse;

    public DevXAgentTextAiParams(String str, int i, String str2, String str3, boolean z) {
        str.getClass();
        this.agentCommandId = str;
        this.commandType = i;
        this.conversationId = str2;
        this.messageText = str3;
        this.streamResponse = z;
    }

    public static native DevXAgentTextAiParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DevXAgentTextAiParams) {
                DevXAgentTextAiParams devXAgentTextAiParams = (DevXAgentTextAiParams) obj;
                if (this.agentCommandId.equals(devXAgentTextAiParams.agentCommandId) && this.commandType == devXAgentTextAiParams.commandType) {
                    String str = this.conversationId;
                    String str2 = devXAgentTextAiParams.conversationId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.messageText;
                        String str4 = devXAgentTextAiParams.messageText;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        if (this.streamResponse == devXAgentTextAiParams.streamResponse) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((ANT.A08(this.agentCommandId) + this.commandType) * 31) + 18o.A03(this.conversationId)) * 31) + 4HW.A07(this.messageText)) * 31) + (this.streamResponse ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("DevXAgentTextAiParams{agentCommandId=");
        sbA0v.append(this.agentCommandId);
        sbA0v.append(",commandType=");
        sbA0v.append(this.commandType);
        sbA0v.append(",conversationId=");
        sbA0v.append(this.conversationId);
        sbA0v.append(",messageText=");
        sbA0v.append(this.messageText);
        sbA0v.append(",streamResponse=");
        sbA0v.append(this.streamResponse);
        return 002.A0Q(sbA0v);
    }
}
