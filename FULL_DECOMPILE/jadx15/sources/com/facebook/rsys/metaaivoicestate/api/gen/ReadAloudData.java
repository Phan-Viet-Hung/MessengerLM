package com.facebook.rsys.metaaivoicestate.api.gen;

import X.001;
import X.18l;
import X.18o;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class ReadAloudData {
    public static 656 CONVERTER = C5556Mro.A00(9);
    public static long sMcfTypeId;
    public final String conversationId;
    public final String messageId;
    public final Boolean pause;

    public ReadAloudData(String str, String str2, Boolean bool) {
        this.conversationId = str;
        this.messageId = str2;
        this.pause = bool;
    }

    public static native ReadAloudData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReadAloudData) {
                ReadAloudData readAloudData = (ReadAloudData) obj;
                String str = this.conversationId;
                String str2 = readAloudData.conversationId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.messageId;
                    String str4 = readAloudData.messageId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    Boolean bool = this.pause;
                    Boolean bool2 = readAloudData.pause;
                    if (bool == null) {
                        if (bool2 != null) {
                            return false;
                        }
                    } else if (bool.equals(bool2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((ANT.A01(18o.A03(this.conversationId)) + 18o.A03(this.messageId)) * 31) + 18l.A04(this.pause);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("ReadAloudData{conversationId=");
        sbA0v.append(this.conversationId);
        sbA0v.append(",messageId=");
        sbA0v.append(this.messageId);
        sbA0v.append(",pause=");
        return ANT.A0j(this.pause, sbA0v);
    }
}
