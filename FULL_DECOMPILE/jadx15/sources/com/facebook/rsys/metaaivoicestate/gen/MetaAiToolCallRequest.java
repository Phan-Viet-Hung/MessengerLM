package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.002;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class MetaAiToolCallRequest {
    public static 656 CONVERTER = C5556Mro.A00(22);
    public static long sMcfTypeId;
    public final String argumentsJson;
    public final Integer timeoutMs;
    public final String toolCallId;
    public final String toolName;

    public MetaAiToolCallRequest(String str, String str2, String str3, Integer num) {
        ANS.A1G(str, str2, str3);
        this.toolCallId = str;
        this.toolName = str2;
        this.argumentsJson = str3;
        this.timeoutMs = num;
    }

    public static native MetaAiToolCallRequest createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiToolCallRequest) {
                MetaAiToolCallRequest metaAiToolCallRequest = (MetaAiToolCallRequest) obj;
                if (this.toolCallId.equals(metaAiToolCallRequest.toolCallId) && this.toolName.equals(metaAiToolCallRequest.toolName) && this.argumentsJson.equals(metaAiToolCallRequest.argumentsJson)) {
                    Integer num = this.timeoutMs;
                    Integer num2 = metaAiToolCallRequest.timeoutMs;
                    if (num != null ? !num.equals(num2) : num2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.argumentsJson, 002.A06(this.toolName, ANT.A08(this.toolCallId))) + 002.A04(this.timeoutMs);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("MetaAiToolCallRequest{toolCallId=");
        sbA0v.append(this.toolCallId);
        sbA0v.append(",toolName=");
        sbA0v.append(this.toolName);
        sbA0v.append(",argumentsJson=");
        sbA0v.append(this.argumentsJson);
        sbA0v.append(",timeoutMs=");
        return ANT.A0j(this.timeoutMs, sbA0v);
    }
}
