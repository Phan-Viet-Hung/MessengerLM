package com.facebook.rsys.metaaivoicestate.gen;

import X.0SF;
import X.656;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class S2sConnectionState {
    public static 656 CONVERTER = C5556Mro.A00(29);
    public static long sMcfTypeId;
    public final int reason;
    public final int state;

    public S2sConnectionState(int i, int i2) {
        this.state = i;
        this.reason = i2;
    }

    public static native S2sConnectionState createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof S2sConnectionState) {
                S2sConnectionState s2sConnectionState = (S2sConnectionState) obj;
                if (this.state != s2sConnectionState.state || this.reason != s2sConnectionState.reason) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + this.state) * 31) + this.reason;
    }

    public String toString() {
        return 0SF.A0q("S2sConnectionState{state=", ",reason=", "}", this.state, this.reason);
    }
}
