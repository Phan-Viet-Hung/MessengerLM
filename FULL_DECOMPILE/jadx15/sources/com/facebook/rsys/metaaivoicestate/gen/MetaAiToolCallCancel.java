package com.facebook.rsys.metaaivoicestate.gen;

import X.0SF;
import X.18o;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class MetaAiToolCallCancel {
    public static 656 CONVERTER = C5556Mro.A00(21);
    public static long sMcfTypeId;
    public final String reason;
    public final String toolCallId;

    public MetaAiToolCallCancel(String str, String str2) {
        str.getClass();
        this.toolCallId = str;
        this.reason = str2;
    }

    public static native MetaAiToolCallCancel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiToolCallCancel) {
                MetaAiToolCallCancel metaAiToolCallCancel = (MetaAiToolCallCancel) obj;
                if (this.toolCallId.equals(metaAiToolCallCancel.toolCallId)) {
                    String str = this.reason;
                    String str2 = metaAiToolCallCancel.reason;
                    if (str != null ? !str.equals(str2) : str2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ANT.A08(this.toolCallId) + 18o.A03(this.reason);
    }

    public String toString() {
        return 0SF.A15("MetaAiToolCallCancel{toolCallId=", this.toolCallId, ",reason=", this.reason, "}");
    }
}
