package X;

import com.facebook.presence.status.data.model.StatusElementModel;

/* JADX INFO: renamed from: X.M0p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3857M0p extends MIQ {
    public int A00;
    public int A01;
    public StatusElementModel A02;
    public CharSequence A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3857M0p) {
                C3857M0p c3857M0p = (C3857M0p) obj;
                if (!csz.areEqual(this.A02, c3857M0p.A02) || this.A01 != c3857M0p.A01 || this.A00 != c3857M0p.A00 || !csz.areEqual(this.A03, c3857M0p.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A07(this.A02) + this.A01) * 31) + this.A00) * 31) + 002.A04(this.A03);
    }
}
