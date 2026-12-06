package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.KYe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0280KYe implements Comparable {
    public static final Kd3 A0B = new Kd3();
    public final long A00;
    public final ThreadKey A01;
    public final 2hV A02;
    public final User A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C0280KYe(ThreadKey threadKey, 2hV r2, User user, Integer num, String str, String str2, String str3, long j, boolean z, boolean z2, boolean z3) {
        csz.A0f(r2);
        csz.A0g(threadKey);
        this.A03 = user;
        this.A05 = str;
        this.A02 = r2;
        this.A01 = threadKey;
        this.A04 = num;
        this.A06 = str2;
        this.A00 = j;
        this.A09 = z;
        this.A08 = z2;
        this.A07 = str3;
        this.A0A = z3;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C0280KYe c0280KYe = (C0280KYe) obj;
        csz.A0n(c0280KYe);
        Kd3 kd3 = A0B;
        User user = this.A03;
        User user2 = c0280KYe.A03;
        return kd3.A00.compare(HqD.A0r(user), HqD.A0r(user2));
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0280KYe)) {
            return false;
        }
        C0280KYe c0280KYe = (C0280KYe) obj;
        return this.A03.equals(c0280KYe.A03) && csz.areEqual(this.A05, c0280KYe.A05) && this.A02 == c0280KYe.A02 && this.A04 == c0280KYe.A04 && csz.areEqual(this.A06, c0280KYe.A06) && this.A00 == c0280KYe.A00 && this.A01.equals(c0280KYe.A01) && this.A09 == c0280KYe.A09 && this.A08 == c0280KYe.A08;
    }

    public int hashCode() {
        return 0AA.A02(this.A03, this.A05, this.A02, this.A01);
    }
}
