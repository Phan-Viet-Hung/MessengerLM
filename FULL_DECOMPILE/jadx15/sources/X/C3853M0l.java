package X;

import com.facebook.presence.status.data.model.StatusElementModel;

/* JADX INFO: renamed from: X.M0l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3853M0l extends MIQ {
    public StatusElementModel A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3853M0l) {
                C3853M0l c3853M0l = (C3853M0l) obj;
                if (this.A01 != c3853M0l.A01 || !csz.areEqual(this.A00, c3853M0l.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A0A(this.A01) + 002.A04(this.A00);
    }
}
