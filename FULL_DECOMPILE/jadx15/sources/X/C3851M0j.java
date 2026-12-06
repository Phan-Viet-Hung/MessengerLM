package X;

import com.facebook.presence.status.data.model.StatusElementModel;

/* JADX INFO: renamed from: X.M0j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3851M0j extends MIQ {
    public StatusElementModel A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3851M0j) {
                C3851M0j c3851M0j = (C3851M0j) obj;
                if (!csz.areEqual(this.A00, c3851M0j.A00) || this.A01 != c3851M0j.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 002.A04(this.A00) * 31);
    }
}
