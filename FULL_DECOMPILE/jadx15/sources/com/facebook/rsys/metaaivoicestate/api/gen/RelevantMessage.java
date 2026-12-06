package com.facebook.rsys.metaaivoicestate.api.gen;

import X.001;
import X.002;
import X.656;
import X.ANS;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class RelevantMessage {
    public static 656 CONVERTER = C5556Mro.A00(10);
    public static long sMcfTypeId;
    public final double distance;
    public final boolean isE2ee;
    public final boolean isSenderCurrentUser;
    public final String messageId;
    public final int messageType;
    public final String profilePicUrl;
    public final String senderId;
    public final String senderName;
    public final String text;
    public final long timestampSeconds;
    public final int timezoneOffsetHour;

    public RelevantMessage(int i, String str, String str2, boolean z, long j, int i2, String str3, double d, String str4, String str5, boolean z2) {
        ANS.A1G(str, str2, str3);
        str4.getClass();
        str5.getClass();
        this.messageType = i;
        this.text = str;
        this.senderName = str2;
        this.isSenderCurrentUser = z;
        this.timestampSeconds = j;
        this.timezoneOffsetHour = i2;
        this.profilePicUrl = str3;
        this.distance = d;
        this.messageId = str4;
        this.senderId = str5;
        this.isE2ee = z2;
    }

    public static native RelevantMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RelevantMessage) {
                RelevantMessage relevantMessage = (RelevantMessage) obj;
                if (this.messageType != relevantMessage.messageType || !this.text.equals(relevantMessage.text) || !this.senderName.equals(relevantMessage.senderName) || this.isSenderCurrentUser != relevantMessage.isSenderCurrentUser || this.timestampSeconds != relevantMessage.timestampSeconds || this.timezoneOffsetHour != relevantMessage.timezoneOffsetHour || !this.profilePicUrl.equals(relevantMessage.profilePicUrl) || this.distance != relevantMessage.distance || !this.messageId.equals(relevantMessage.messageId) || !this.senderId.equals(relevantMessage.senderId) || this.isE2ee != relevantMessage.isE2ee) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.senderId, 002.A06(this.messageId, 002.A02(Double.doubleToLongBits(this.distance), 002.A06(this.profilePicUrl, (002.A02(this.timestampSeconds, (002.A06(this.senderName, 002.A06(this.text, (527 + this.messageType) * 31)) + (this.isSenderCurrentUser ? 1 : 0)) * 31) + this.timezoneOffsetHour) * 31)))) + (this.isE2ee ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("RelevantMessage{messageType=");
        sbA0v.append(this.messageType);
        sbA0v.append(",text=");
        sbA0v.append(this.text);
        sbA0v.append(",senderName=");
        sbA0v.append(this.senderName);
        sbA0v.append(",isSenderCurrentUser=");
        sbA0v.append(this.isSenderCurrentUser);
        sbA0v.append(",timestampSeconds=");
        sbA0v.append(this.timestampSeconds);
        sbA0v.append(",timezoneOffsetHour=");
        sbA0v.append(this.timezoneOffsetHour);
        sbA0v.append(",profilePicUrl=");
        sbA0v.append(this.profilePicUrl);
        sbA0v.append(",distance=");
        sbA0v.append(this.distance);
        sbA0v.append(",messageId=");
        sbA0v.append(this.messageId);
        sbA0v.append(",senderId=");
        sbA0v.append(this.senderId);
        sbA0v.append(",isE2ee=");
        sbA0v.append(this.isE2ee);
        return 002.A0Q(sbA0v);
    }
}
