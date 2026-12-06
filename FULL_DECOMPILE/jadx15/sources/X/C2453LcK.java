package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LcK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2453LcK extends DataClassSuper {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2453LcK) {
                C2453LcK c2453LcK = (C2453LcK) obj;
                if (!csz.areEqual(this.A03, c2453LcK.A03) || !csz.areEqual(this.A01, c2453LcK.A01) || !csz.areEqual(this.A06, c2453LcK.A06) || !csz.areEqual(this.A07, c2453LcK.A07) || !csz.areEqual(this.A04, c2453LcK.A04) || !csz.areEqual(this.A05, c2453LcK.A05) || this.A09 != c2453LcK.A09 || this.A00 != c2453LcK.A00 || !csz.areEqual(this.A02, c2453LcK.A02) || !csz.areEqual(this.A08, c2453LcK.A08) || this.A0A != c2453LcK.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0A, (((Dhl.A03(this.A00, 2n6.A03(this.A09, (((((002.A06(this.A06, (18k.A0A(this.A03) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A05)) * 31)) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A08)) * 31);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A01;
        String str3 = this.A06;
        String str4 = this.A07;
        String str5 = this.A04;
        String str6 = this.A05;
        boolean z = this.A09;
        long j = this.A00;
        String str7 = this.A02;
        String str8 = this.A08;
        boolean z2 = this.A0A;
        StringBuilder sbA0w = 001.A0w("WatchPartyTeam(id=", str);
        sbA0w.append(", code=");
        AbstractC1604L6x.A1C(str2, str3, sbA0w);
        sbA0w.append(", primaryColor=");
        sbA0w.append(str4);
        sbA0w.append(", logo=");
        sbA0w.append(str5);
        sbA0w.append(", logoDark=");
        sbA0w.append(str6);
        sbA0w.append(", isPlayingNow=");
        sbA0w.append(z);
        sbA0w.append(", nextGameStartTime=");
        sbA0w.append(j);
        sbA0w.append(", fullName=");
        sbA0w.append(str7);
        sbA0w.append(", tournamentKgid=");
        sbA0w.append(str8);
        return 7Bt.A0w(", isSubscribed=", sbA0w, z2);
    }
}
