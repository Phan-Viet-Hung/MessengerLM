package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LcI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2451LcI extends DataClassSuper {
    public C2518LdT A00;
    public Long A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2451LcI) {
                C2451LcI c2451LcI = (C2451LcI) obj;
                if (!csz.areEqual(this.A02, c2451LcI.A02) || !csz.areEqual(this.A00, c2451LcI.A00) || !csz.areEqual(this.A01, c2451LcI.A01) || this.A03 != c2451LcI.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (002.A05(this.A00, 18k.A0A(this.A02)) + 002.A04(this.A01)) * 31);
    }

    public String toString() {
        String str = this.A02;
        C2518LdT c2518LdT = this.A00;
        Long l = this.A01;
        boolean z = this.A03;
        StringBuilder sbA0w = 001.A0w("StatusCarouselItemUiModel(statusId=", str);
        sbA0w.append(", statusBubbleUiModel=");
        sbA0w.append(c2518LdT);
        sbA0w.append(", creationTimeMs=");
        sbA0w.append(l);
        return 7Bt.A0w(", isCloseFriendsStatus=", sbA0w, z);
    }
}
