package com.meta.metaai.shared.modelselection.data;

import X.002;
import X.18l;
import X.2n6;
import X.4HW;
import X.4HX;
import X.7Bt;
import X.csz;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Serializable
public final class CachedMetaAIMode {
    public static final Companion Companion = new Companion();
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CachedMetaAIMode) {
                CachedMetaAIMode cachedMetaAIMode = (CachedMetaAIMode) obj;
                if (this.A00 != cachedMetaAIMode.A00 || !csz.areEqual(this.A03, cachedMetaAIMode.A03) || this.A04 != cachedMetaAIMode.A04 || !csz.areEqual(this.A02, cachedMetaAIMode.A02) || !csz.areEqual(this.A01, cachedMetaAIMode.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A02, 2n6.A03(this.A04, 002.A06(this.A03, 7Bt.A04(this.A00)))));
    }

    public String toString() {
        long j = this.A00;
        String str = this.A03;
        boolean z = this.A04;
        String str2 = this.A02;
        String str3 = this.A01;
        StringBuilder sbA0t = 18l.A0t("CachedMetaAIMode(modeId=", j);
        sbA0t.append(", type=");
        sbA0t.append(str);
        sbA0t.append(", isExperimental=");
        sbA0t.append(z);
        sbA0t.append(", title=");
        sbA0t.append(str2);
        return 4HX.A0l(", subtitle=", str3, sbA0t);
    }
}
