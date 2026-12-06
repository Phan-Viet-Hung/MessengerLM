package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ld3 extends DataClassSuper {
    public final MontageBucketPreview A00;
    public final C2518LdT A01;
    public final User A02;
    public final Long A03;
    public final boolean A04;

    public Ld3(MontageBucketPreview montageBucketPreview, C2518LdT c2518LdT, User user, Long l, boolean z) {
        csz.A0n(user);
        csz.A0f(c2518LdT);
        this.A02 = user;
        this.A03 = l;
        this.A01 = c2518LdT;
        this.A00 = montageBucketPreview;
        this.A04 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Ld3) {
                Ld3 ld3 = (Ld3) obj;
                if (!csz.areEqual(this.A02, ld3.A02) || !csz.areEqual(this.A03, ld3.A03) || !csz.areEqual(this.A01, ld3.A01) || !csz.areEqual(this.A00, ld3.A00) || this.A04 != ld3.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, (002.A05(this.A01, (18k.A07(this.A02) + 002.A04(this.A03)) * 31) + 18l.A04(this.A00)) * 31);
    }

    public String toString() {
        User user = this.A02;
        Long l = this.A03;
        C2518LdT c2518LdT = this.A01;
        MontageBucketPreview montageBucketPreview = this.A00;
        boolean z = this.A04;
        StringBuilder sbA0t = 001.A0t(user, "StatusViewerContentUiModel(user=");
        sbA0t.append(", creationTimeMs=");
        sbA0t.append(l);
        sbA0t.append(", statusBubbleUiModel=");
        sbA0t.append(c2518LdT);
        sbA0t.append(", montageThreadInfo=");
        sbA0t.append(montageBucketPreview);
        return 7Bt.A0w(", isCloseFriendsStatus=", sbA0t, z);
    }
}
