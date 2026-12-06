package com.facebook.rsys.metaaivoicestate.gen;

import X.0SF;
import X.4HW;
import X.656;
import X.7Bq;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class StandardizedResponseItem {
    public static 656 CONVERTER = C5556Mro.A00(30);
    public static long sMcfTypeId;
    public final String payload;
    public final int type;

    public StandardizedResponseItem(int i, String str) {
        str.getClass();
        this.type = i;
        this.payload = str;
    }

    public static native StandardizedResponseItem createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StandardizedResponseItem) {
                StandardizedResponseItem standardizedResponseItem = (StandardizedResponseItem) obj;
                if (this.type != standardizedResponseItem.type || !this.payload.equals(standardizedResponseItem.payload)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.payload, (527 + this.type) * 31);
    }

    public String toString() {
        return 0SF.A0I(this.type, "StandardizedResponseItem{type=", 7Bq.A00(309), this.payload, "}");
    }
}
