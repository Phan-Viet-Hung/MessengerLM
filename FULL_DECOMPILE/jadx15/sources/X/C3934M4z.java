package X;

import java.util.List;

/* JADX INFO: renamed from: X.M4z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3934M4z extends AbstractC4266MIp {
    public final EnumC4081MBb A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List A04;

    public C3934M4z(EnumC4081MBb enumC4081MBb, String str, String str2, String str3, List list) {
        csz.A0o(enumC4081MBb);
        csz.A0h(str3);
        this.A01 = str;
        this.A00 = enumC4081MBb;
        this.A02 = str2;
        this.A04 = list;
        this.A03 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3934M4z) {
                C3934M4z c3934M4z = (C3934M4z) obj;
                if (!csz.areEqual(this.A01, c3934M4z.A01) || this.A00 != c3934M4z.A00 || !csz.areEqual(this.A02, c3934M4z.A02) || !csz.areEqual(this.A04, c3934M4z.A04) || !csz.areEqual(this.A03, c3934M4z.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A03, 002.A05(this.A04, (002.A05(this.A00, 18o.A03(this.A01) * 31) + 4HW.A07(this.A02)) * 31));
    }

    public String toString() {
        String str = this.A01;
        EnumC4081MBb enumC4081MBb = this.A00;
        String str2 = this.A02;
        List list = this.A04;
        String str3 = this.A03;
        StringBuilder sbA0w = 001.A0w("CanvasCreate(prompt=", str);
        sbA0w.append(", memuProfileStatus=");
        sbA0w.append(enumC4081MBb);
        sbA0w.append(", pttAudioFilePath=");
        sbA0w.append(str2);
        sbA0w.append(", spotlightPrompts=");
        sbA0w.append(list);
        return 4HX.A0l(", trigger=", str3, sbA0w);
    }
}
