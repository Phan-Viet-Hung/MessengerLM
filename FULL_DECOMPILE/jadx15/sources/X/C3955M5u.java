package X;

import com.meta.metaai.imagine.model.MediaEditParams;

/* JADX INFO: renamed from: X.M5u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3955M5u extends AbstractC4272MIv {
    public final MediaEditParams A00;
    public final boolean A01;

    public C3955M5u(MediaEditParams mediaEditParams, boolean z) {
        this.A00 = mediaEditParams;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3955M5u) {
                C3955M5u c3955M5u = (C3955M5u) obj;
                if (!csz.areEqual(this.A00, c3955M5u.A00) || this.A01 != c3955M5u.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 002.A04(this.A00) * 31);
    }

    public String toString() {
        MediaEditParams mediaEditParams = this.A00;
        return 7Bt.A0w(", primaryActionIsSave=", 001.A0t(mediaEditParams, "Edit(mediaEditParams="), this.A01);
    }

    public C3955M5u() {
        this(null, false);
    }
}
