package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2511LdM extends DataClassSuper {
    public final int A00;
    public final int A01;
    public final NQU A02;
    public final String A03;
    public final Yod A04;
    public final boolean A05;
    public final boolean A06;

    public C2511LdM(NQU nqu, String str, Yod yod, int i, int i2, boolean z, boolean z2) {
        this.A02 = nqu;
        this.A04 = yod;
        this.A00 = i;
        this.A05 = z;
        this.A03 = str;
        this.A01 = i2;
        this.A06 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2511LdM) {
                C2511LdM c2511LdM = (C2511LdM) obj;
                if (!csz.areEqual(this.A02, c2511LdM.A02) || !csz.areEqual(this.A04, c2511LdM.A04) || this.A00 != c2511LdM.A00 || this.A05 != c2511LdM.A05 || !csz.areEqual(this.A03, c2511LdM.A03) || this.A01 != c2511LdM.A01 || this.A06 != c2511LdM.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, (((2n6.A03(this.A05, (002.A05(this.A04, 18k.A07(this.A02)) + this.A00) * 31) + 18o.A03(this.A03)) * 31) + this.A01) * 31);
    }

    public C2511LdM() {
        this(C5755Mv1.A00, null, huj.A01, 0, 0, false, false);
    }
}
