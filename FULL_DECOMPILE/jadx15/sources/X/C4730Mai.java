package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4730Mai {
    public List A00 = QJa.A00;

    public C4730Mai() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4730Mai) {
                C4730Mai c4730Mai = (C4730Mai) obj;
                if (!csz.A11() || !this.A00.equals(c4730Mai.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A03(300L, (18k.A07(this.A00) + ((int) (0 >>> 32))) * 31);
    }

    public String toString() {
        List list = this.A00;
        StringBuilder sbA0w = 001.A0w("CaptionWordFade(resetKey=", (String) null);
        sbA0w.append(", paintedAtMs=");
        sbA0w.append(list);
        sbA0w.append(", nextPaintAtMs=");
        sbA0w.append(0L);
        sbA0w.append(", fadeMs=");
        sbA0w.append(300L);
        return 002.A0P(sbA0w);
    }
}
