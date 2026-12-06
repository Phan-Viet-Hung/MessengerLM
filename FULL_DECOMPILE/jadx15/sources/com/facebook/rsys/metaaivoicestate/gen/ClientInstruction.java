package com.facebook.rsys.metaaivoicestate.gen;

import X.0SF;
import X.18o;
import X.4HW;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class ClientInstruction {
    public static 656 CONVERTER = C5556Mro.A00(13);
    public static long sMcfTypeId;
    public final int instructionType;
    public final String requestId;
    public final String turnId;

    public ClientInstruction(String str, String str2, int i) {
        this.turnId = str;
        this.requestId = str2;
        this.instructionType = i;
    }

    public static native ClientInstruction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClientInstruction) {
                ClientInstruction clientInstruction = (ClientInstruction) obj;
                String str = this.turnId;
                String str2 = clientInstruction.turnId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.requestId;
                    String str4 = clientInstruction.requestId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.instructionType == clientInstruction.instructionType) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((ANT.A01(18o.A03(this.turnId)) + 4HW.A07(this.requestId)) * 31) + this.instructionType;
    }

    public String toString() {
        return 0SF.A1C("ClientInstruction{turnId=", this.turnId, ",requestId=", this.requestId, ",instructionType=", "}", this.instructionType);
    }
}
