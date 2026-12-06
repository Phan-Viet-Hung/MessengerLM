package com.facebook.rsys.metaaivoicestate.api.gen;

import X.001;
import X.002;
import X.18j;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import X.Dhl;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class UnreadMessage {
    public static 656 CONVERTER = C5556Mro.A00(12);
    public static long sMcfTypeId;
    public final String messageText;
    public final String senderName;
    public final String threadName;
    public final long timestampMs;

    public UnreadMessage(String str, String str2, String str3, long j) {
        ANS.A1G(str, str2, str3);
        this.threadName = str;
        this.senderName = str2;
        this.messageText = str3;
        this.timestampMs = j;
    }

    public static native UnreadMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UnreadMessage) {
                UnreadMessage unreadMessage = (UnreadMessage) obj;
                if (!this.threadName.equals(unreadMessage.threadName) || !this.senderName.equals(unreadMessage.senderName) || !this.messageText.equals(unreadMessage.messageText) || this.timestampMs != unreadMessage.timestampMs) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.timestampMs, 002.A06(this.messageText, 002.A06(this.senderName, ANT.A08(this.threadName))));
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("UnreadMessage{threadName=");
        sbA0v.append(this.threadName);
        sbA0v.append(",senderName=");
        sbA0v.append(this.senderName);
        sbA0v.append(",messageText=");
        sbA0v.append(this.messageText);
        sbA0v.append(18j.A00(1145));
        sbA0v.append(this.timestampMs);
        return 002.A0Q(sbA0v);
    }
}
