package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;

/* JADX INFO: renamed from: X.LbR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2404LbR extends DataClassSuper {
    public int A00;
    public RankingLoggingItem A01;
    public 7da A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2404LbR) {
                C2404LbR c2404LbR = (C2404LbR) obj;
                if (!csz.areEqual(this.A02, c2404LbR.A02) || !csz.areEqual(this.A01, c2404LbR.A01) || this.A00 != c2404LbR.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A07(this.A02)) + this.A00;
    }
}
