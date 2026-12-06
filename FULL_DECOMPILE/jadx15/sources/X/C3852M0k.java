package X;

import com.facebook.presence.status.data.model.StatusElementModel;

/* JADX INFO: renamed from: X.M0k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3852M0k extends MIQ {
    public StatusElementModel A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3852M0k) {
                C3852M0k c3852M0k = (C3852M0k) obj;
                if (!csz.areEqual(this.A00, c3852M0k.A00) || !csz.areEqual(this.A01, c3852M0k.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A07(this.A00));
    }
}
