package X;

import java.util.List;

/* JADX INFO: renamed from: X.MOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4413MOo {
    public String A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4413MOo) {
                C4413MOo c4413MOo = (C4413MOo) obj;
                if (!csz.areEqual(this.A02, c4413MOo.A02) || !csz.areEqual(this.A03, c4413MOo.A03) || !csz.areEqual(this.A00, c4413MOo.A00) || !csz.areEqual(this.A01, c4413MOo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A00, 002.A05(this.A03, 18k.A0A(this.A02))));
    }

    public String toString() {
        String str = this.A02;
        List list = this.A03;
        String str2 = this.A00;
        String str3 = this.A01;
        StringBuilder sbA0w = 001.A0w("UserLoginCredential(userId=", str);
        sbA0w.append(", credentials=");
        sbA0w.append(list);
        sbA0w.append(", displayName=");
        sbA0w.append(str2);
        return 4HX.A0l(", profilePictureUrl=", str3, sbA0w);
    }
}
