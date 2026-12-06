package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.002;
import X.4HW;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class MetaAiUserContent {
    public static 656 CONVERTER = C5556Mro.A00(23);
    public static long sMcfTypeId;
    public final MetaAiCaption caption;
    public final String otid;

    public MetaAiUserContent(MetaAiCaption metaAiCaption, String str) {
        this.caption = metaAiCaption;
        this.otid = str;
    }

    public static native MetaAiUserContent createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiUserContent) {
                MetaAiUserContent metaAiUserContent = (MetaAiUserContent) obj;
                MetaAiCaption metaAiCaption = this.caption;
                MetaAiCaption metaAiCaption2 = metaAiUserContent.caption;
                if (metaAiCaption != null ? metaAiCaption.equals(metaAiCaption2) : metaAiCaption2 == null) {
                    String str = this.otid;
                    String str2 = metaAiUserContent.otid;
                    if (str == null) {
                        if (str2 != null) {
                            return false;
                        }
                    } else if (str.equals(str2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ANT.A01(002.A04(this.caption)) + 4HW.A07(this.otid);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("MetaAiUserContent{caption=");
        sbA0v.append(this.caption);
        sbA0v.append(",otid=");
        return ANS.A0s(this.otid, sbA0v);
    }
}
