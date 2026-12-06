package com.facebook.rsys.metaaivoicestate.gen;

import X.0SF;
import X.656;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class PromptData {
    public static 656 CONVERTER = C5556Mro.A00(26);
    public static long sMcfTypeId;
    public final String text;

    public PromptData(String str) {
        str.getClass();
        this.text = str;
    }

    public static native PromptData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromptData) {
            return this.text.equals(((PromptData) obj).text);
        }
        return false;
    }

    public int hashCode() {
        return 527 + this.text.hashCode();
    }

    public String toString() {
        return 0SF.A0o("PromptData{text=", this.text, "}");
    }
}
