package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4829McL {
    public Boolean A00 = null;
    public String A08 = null;
    public String A04 = null;
    public String A05 = null;
    public String A07 = null;
    public String A06 = null;
    public Integer A03 = null;
    public Integer A02 = null;
    public Boolean A01 = null;

    public C4829McL() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4829McL) {
                C4829McL c4829McL = (C4829McL) obj;
                if (!csz.areEqual(this.A00, c4829McL.A00) || !csz.areEqual(this.A08, c4829McL.A08) || !csz.areEqual(this.A04, c4829McL.A04) || !csz.areEqual(this.A05, c4829McL.A05) || !csz.areEqual(this.A07, c4829McL.A07) || !csz.areEqual(this.A06, c4829McL.A06) || !csz.areEqual(this.A03, c4829McL.A03) || !csz.areEqual(this.A02, c4829McL.A02) || !csz.areEqual(this.A01, c4829McL.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((002.A04(this.A00) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A02)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        Boolean bool = this.A00;
        String str = this.A08;
        String str2 = this.A04;
        String str3 = this.A05;
        String str4 = this.A07;
        String str5 = this.A06;
        Integer num = this.A03;
        Integer num2 = this.A02;
        Boolean bool2 = this.A01;
        StringBuilder sbA0t = 001.A0t(bool, "UnifiedResponseVideoMusicClipInfo(hasMusic=");
        sbA0t.append(4HV.A00(418));
        sbA0t.append(str);
        sbA0t.append(fv3.A00(108));
        sbA0t.append(str2);
        sbA0t.append(4HV.A00(853));
        sbA0t.append(str3);
        sbA0t.append(", progressiveUri=");
        sbA0t.append(str4);
        sbA0t.append(", coverImageUri=");
        sbA0t.append(str5);
        sbA0t.append(", audioStartTimeMs=");
        sbA0t.append(num);
        sbA0t.append(", audioEndTimeMs=");
        sbA0t.append(num2);
        return 18n.A0U(bool2, ", isLipsync=", sbA0t);
    }
}
