package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mb5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4753Mb5 {
    public C5120MhK A00;
    public List A01;

    public C4753Mb5() {
        QJa qJa = QJa.A00;
        this.A00 = null;
        this.A01 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4753Mb5) {
                C4753Mb5 c4753Mb5 = (C4753Mb5) obj;
                if (!csz.areEqual(this.A00, c4753Mb5.A00) || !csz.areEqual(this.A01, c4753Mb5.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 002.A04(this.A00) * 31);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", userUploadedImagePoseDataList=", 001.A0t(this.A00, "AllPosesData(centerPoseData="));
    }
}
