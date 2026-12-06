package com.facebook.rsys.metaaivoicestate.api.gen;

import X.001;
import X.002;
import X.4HW;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class PsiToolData {
    public static 656 CONVERTER = C5556Mro.A00(8);
    public static long sMcfTypeId;
    public final ChatHistory chatHistory;
    public final ArrayList conversations;
    public final String originalPrompt;
    public final String queryType;
    public final String requestId;
    public final String turnId;

    public PsiToolData(String str, String str2, String str3, ArrayList arrayList, ChatHistory chatHistory, String str4) {
        ANS.A1G(str, str2, str3);
        ANS.A1G(arrayList, chatHistory, str4);
        this.turnId = str;
        this.requestId = str2;
        this.originalPrompt = str3;
        this.conversations = arrayList;
        this.chatHistory = chatHistory;
        this.queryType = str4;
    }

    public static native PsiToolData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PsiToolData) {
                PsiToolData psiToolData = (PsiToolData) obj;
                if (!this.turnId.equals(psiToolData.turnId) || !this.requestId.equals(psiToolData.requestId) || !this.originalPrompt.equals(psiToolData.originalPrompt) || !this.conversations.equals(psiToolData.conversations) || !this.chatHistory.equals(psiToolData.chatHistory) || !this.queryType.equals(psiToolData.queryType)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.queryType, 002.A05(this.chatHistory, 002.A05(this.conversations, 002.A06(this.originalPrompt, 002.A06(this.requestId, ANT.A08(this.turnId))))));
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("PsiToolData{turnId=");
        sbA0v.append(this.turnId);
        sbA0v.append(",requestId=");
        sbA0v.append(this.requestId);
        sbA0v.append(",originalPrompt=");
        sbA0v.append(this.originalPrompt);
        sbA0v.append(",conversations=");
        sbA0v.append(this.conversations);
        sbA0v.append(",chatHistory=");
        sbA0v.append(this.chatHistory);
        sbA0v.append(",queryType=");
        return ANS.A0s(this.queryType, sbA0v);
    }
}
