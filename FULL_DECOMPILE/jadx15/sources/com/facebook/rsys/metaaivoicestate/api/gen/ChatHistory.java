package com.facebook.rsys.metaaivoicestate.api.gen;

import X.001;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class ChatHistory {
    public static 656 CONVERTER = C5556Mro.A00(5);
    public static long sMcfTypeId;
    public final ArrayList messages;

    public ChatHistory(ArrayList arrayList) {
        arrayList.getClass();
        this.messages = arrayList;
    }

    public static native ChatHistory createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChatHistory) {
            return this.messages.equals(((ChatHistory) obj).messages);
        }
        return false;
    }

    public int hashCode() {
        return 527 + this.messages.hashCode();
    }

    public String toString() {
        return ANT.A0j(this.messages, 001.A0v("ChatHistory{messages="));
    }
}
