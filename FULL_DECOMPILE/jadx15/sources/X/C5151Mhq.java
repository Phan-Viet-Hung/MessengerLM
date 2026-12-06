package X;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mhq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5151Mhq {
    public Bitmap A00;
    public String A01;
    public String A02;
    public List A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public C5151Mhq() {
        ArrayList arrayListA10 = 001.A10(23);
        int i = 0;
        do {
            arrayListA10.add(ANR.A0i());
            i++;
        } while (i < 23);
        this.A00 = null;
        this.A01 = null;
        this.A02 = null;
        this.A06 = true;
        this.A07 = false;
        this.A05 = false;
        this.A03 = arrayListA10;
        this.A04 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C5151Mhq A00(Bitmap bitmap, String str, String str2, List list, boolean z, boolean z2, boolean z3, boolean z4) {
        csz.A0j(list);
        C5151Mhq c5151Mhq = new C5151Mhq();
        c5151Mhq.A00 = bitmap;
        c5151Mhq.A01 = str;
        c5151Mhq.A02 = str2;
        c5151Mhq.A06 = z;
        c5151Mhq.A07 = z2;
        c5151Mhq.A05 = z3;
        c5151Mhq.A03 = list;
        c5151Mhq.A04 = z4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5151Mhq;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5151Mhq) {
                C5151Mhq c5151Mhq = (C5151Mhq) obj;
                if (!csz.areEqual(this.A00, c5151Mhq.A00) || !csz.areEqual(this.A01, c5151Mhq.A01) || !csz.areEqual(this.A02, c5151Mhq.A02) || this.A06 != c5151Mhq.A06 || this.A07 != c5151Mhq.A07 || this.A05 != c5151Mhq.A05 || !csz.areEqual(this.A03, c5151Mhq.A03) || this.A04 != c5151Mhq.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, 002.A05(this.A03, 2n6.A03(this.A05, 2n6.A03(this.A07, 2n6.A03(this.A06, ((((002.A04(this.A00) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02)) * 31)))));
    }

    public String toString() {
        Bitmap bitmap = this.A00;
        String str = this.A01;
        String str2 = this.A02;
        boolean z = this.A06;
        boolean z2 = this.A07;
        boolean z3 = this.A05;
        List list = this.A03;
        boolean z4 = this.A04;
        StringBuilder sbA0t = 001.A0t(bitmap, "VoiceCloneUiState(selfieBmp=");
        sbA0t.append(", selfieUri=");
        sbA0t.append(str);
        sbA0t.append(", textToSpeak=");
        sbA0t.append(str2);
        sbA0t.append(", showNullState=");
        sbA0t.append(z);
        sbA0t.append(", showStopButton=");
        sbA0t.append(z2);
        sbA0t.append(", showLoading=");
        sbA0t.append(z3);
        sbA0t.append(", amplitudeLevels=");
        sbA0t.append(list);
        return 7Bt.A0w(", isStopButtonEnabled=", sbA0t, z4);
    }
}
