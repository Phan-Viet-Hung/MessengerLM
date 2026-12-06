package com.facebook.rsys.metaaivoicestate.gen;

import X.002;
import X.0SF;
import X.4HW;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class MetaAiCaption {
    public static 656 CONVERTER = C5556Mro.A00(18);
    public static long sMcfTypeId;
    public final String captionTimestamps;
    public final String language;
    public final String text;

    public MetaAiCaption(String str, String str2, String str3) {
        ANS.A1G(str, str2, str3);
        this.text = str;
        this.language = str2;
        this.captionTimestamps = str3;
    }

    public static native MetaAiCaption createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiCaption) {
                MetaAiCaption metaAiCaption = (MetaAiCaption) obj;
                if (!this.text.equals(metaAiCaption.text) || !this.language.equals(metaAiCaption.language) || !this.captionTimestamps.equals(metaAiCaption.captionTimestamps)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.captionTimestamps, 002.A06(this.language, ANT.A08(this.text)));
    }

    public String toString() {
        return 0SF.A1E("MetaAiCaption{text=", this.text, ",language=", this.language, ",captionTimestamps=", this.captionTimestamps, "}");
    }
}
