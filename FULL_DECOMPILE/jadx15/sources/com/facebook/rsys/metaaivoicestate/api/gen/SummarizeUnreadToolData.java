package com.facebook.rsys.metaaivoicestate.api.gen;

import X.001;
import X.18k;
import X.18o;
import X.4HW;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class SummarizeUnreadToolData {
    public static 656 CONVERTER = C5556Mro.A00(11);
    public static long sMcfTypeId;
    public final ArrayList messages;
    public final String requestId;
    public final String turnId;

    public SummarizeUnreadToolData(String str, String str2, ArrayList arrayList) {
        arrayList.getClass();
        this.turnId = str;
        this.requestId = str2;
        this.messages = arrayList;
    }

    public static native SummarizeUnreadToolData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SummarizeUnreadToolData) {
                SummarizeUnreadToolData summarizeUnreadToolData = (SummarizeUnreadToolData) obj;
                String str = this.turnId;
                String str2 = summarizeUnreadToolData.turnId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.requestId;
                    String str4 = summarizeUnreadToolData.requestId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.messages.equals(summarizeUnreadToolData.messages)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.messages, (ANT.A01(18o.A03(this.turnId)) + 4HW.A07(this.requestId)) * 31);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("SummarizeUnreadToolData{turnId=");
        sbA0v.append(this.turnId);
        sbA0v.append(",requestId=");
        sbA0v.append(this.requestId);
        sbA0v.append(",messages=");
        return ANT.A0j(this.messages, sbA0v);
    }
}
