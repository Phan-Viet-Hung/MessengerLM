package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.LcY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2464LcY extends DataClassSuper {
    public final hyk A00;
    public final ThreadKey A01;
    public final String A02;

    public C2464LcY(hyk hykVar, ThreadKey threadKey, String str) {
        csz.A0n(str);
        this.A02 = str;
        this.A01 = threadKey;
        this.A00 = hykVar;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2464LcY) {
                C2464LcY c2464LcY = (C2464LcY) obj;
                if (!csz.areEqual(this.A02, c2464LcY.A02) || !csz.areEqual(this.A01, c2464LcY.A01) || !csz.areEqual(this.A00, c2464LcY.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A0A(this.A02)) + 002.A04(this.A00);
    }
}
