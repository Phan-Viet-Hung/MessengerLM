package X;

/* JADX INFO: renamed from: X.Lsw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3430Lsw extends 1NX {
    public final int A00;
    public final long A01;
    public final long A02;
    public final 3IL A03;
    public final 1Rt A04;
    public final 1QN A05;
    public final CharSequence A06;
    public final Integer A07;
    public final boolean A08;

    public C3430Lsw(3IL r1, 1Rt r2, 1QN r3, CharSequence charSequence, Integer num, int i, long j, long j2, boolean z) {
        csz.A0n(charSequence);
        csz.A0o(num);
        this.A06 = charSequence;
        this.A07 = num;
        this.A03 = r1;
        this.A00 = i;
        this.A05 = r3;
        this.A02 = j;
        this.A01 = j2;
        this.A04 = r2;
        this.A08 = z;
    }

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        CharSequence charSequence = this.A06;
        C6045Mzt c6045Mzt = new C6045Mzt(this.A03, this.A07);
        int i = this.A00;
        1QN r5 = this.A05;
        AbstractC4258MIh m3b = this.A08 ? C3893M3c.A00 : new M3b(this.A02, this.A01);
        20X r4 = this.A04;
        if (r4 == null) {
            r4 = 1Rt.A02;
        }
        return new C3487Ltr(null, null, null, r4, r5, null, 1RT.A03, c6045Mzt, m3b, charSequence, null, null, null, i, 0, 0, false, false);
    }
}
