package X;

import android.net.Uri;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ5 {
    public Uri A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ5) {
                MQ5 mq5 = (MQ5) obj;
                if (!csz.areEqual(this.A05, mq5.A05) || !csz.areEqual(this.A06, mq5.A06) || !csz.areEqual(this.A07, mq5.A07) || !csz.areEqual(this.A04, mq5.A04) || !csz.areEqual(this.A03, mq5.A03) || !csz.areEqual(this.A00, mq5.A00) || this.A08 != mq5.A08 || this.A09 != mq5.A09 || !csz.areEqual(this.A02, mq5.A02) || !csz.areEqual(this.A01, mq5.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A09, 2n6.A03(this.A08, (002.A06(this.A03, (((002.A06(this.A06, 18k.A0A(this.A05)) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A04)) * 31) + 002.A04(this.A00)) * 31)) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A06;
        String str3 = this.A07;
        String str4 = this.A04;
        String str5 = this.A03;
        Uri uri = this.A00;
        boolean z = this.A08;
        boolean z2 = this.A09;
        String str6 = this.A02;
        String str7 = this.A01;
        StringBuilder sbA0w = 001.A0w("SelectableTextItem(id=", str);
        AbstractC1604L6x.A1M(sbA0w, str2);
        sbA0w.append(", secondaryLabel=");
        sbA0w.append(str3);
        sbA0w.append(", contentLabel=");
        sbA0w.append(str4);
        sbA0w.append(", content=");
        sbA0w.append(str5);
        sbA0w.append(", image=");
        sbA0w.append(uri);
        sbA0w.append(", canCopy=");
        sbA0w.append(z);
        sbA0w.append(", canSend=");
        sbA0w.append(z2);
        sbA0w.append(", collabFinderSendAssetId=");
        sbA0w.append(str6);
        return 4HX.A0l(", collabFinderPlatform=", str7, sbA0w);
    }
}
