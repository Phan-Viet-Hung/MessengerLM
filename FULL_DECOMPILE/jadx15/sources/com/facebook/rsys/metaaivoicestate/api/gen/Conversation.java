package com.facebook.rsys.metaaivoicestate.api.gen;

import X.001;
import X.002;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class Conversation {
    public static 656 CONVERTER = C5556Mro.A00(6);
    public static long sMcfTypeId;
    public final String conversationId;
    public final String conversationName;
    public final String conversationProfilePicUrls;
    public final boolean isE2ee;
    public final boolean isSelfConversation;
    public final ArrayList messages;

    public Conversation(String str, String str2, String str3, ArrayList arrayList, boolean z, boolean z2) {
        ANS.A1G(str, str2, str3);
        arrayList.getClass();
        this.conversationName = str;
        this.conversationId = str2;
        this.conversationProfilePicUrls = str3;
        this.messages = arrayList;
        this.isSelfConversation = z;
        this.isE2ee = z2;
    }

    public static native Conversation createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Conversation) {
                Conversation conversation = (Conversation) obj;
                if (!this.conversationName.equals(conversation.conversationName) || !this.conversationId.equals(conversation.conversationId) || !this.conversationProfilePicUrls.equals(conversation.conversationProfilePicUrls) || !this.messages.equals(conversation.messages) || this.isSelfConversation != conversation.isSelfConversation || this.isE2ee != conversation.isE2ee) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.messages, 002.A06(this.conversationProfilePicUrls, 002.A06(this.conversationId, ANT.A08(this.conversationName)))) + (this.isSelfConversation ? 1 : 0)) * 31) + (this.isE2ee ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("Conversation{conversationName=");
        sbA0v.append(this.conversationName);
        sbA0v.append(",conversationId=");
        sbA0v.append(this.conversationId);
        sbA0v.append(",conversationProfilePicUrls=");
        sbA0v.append(this.conversationProfilePicUrls);
        sbA0v.append(",messages=");
        sbA0v.append(this.messages);
        sbA0v.append(",isSelfConversation=");
        sbA0v.append(this.isSelfConversation);
        sbA0v.append(",isE2ee=");
        sbA0v.append(this.isE2ee);
        return 002.A0Q(sbA0v);
    }
}
