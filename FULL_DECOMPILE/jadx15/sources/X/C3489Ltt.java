package X;

import android.text.TextUtils;

/* JADX INFO: renamed from: X.Ltt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3489Ltt extends 1NX {
    public final int A00;
    public final int A01;
    public final int A02;
    public final TextUtils.TruncateAt A03;
    public final 5dD A04;
    public final 1Rt A05;
    public final 1QN A06;
    public final 4Yc A07;
    public final 1RT A08;
    public final MGY A09;
    public final MGV A0A;
    public final Gsw A0B;
    public final CharSequence A0C;
    public final CharSequence A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final String A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;

    public C3489Ltt(TextUtils.TruncateAt truncateAt, 5dD r3, 1Rt r4, 1QN r5, 4Yc r6, 1RT r7, MGY mgy, MGV mgv, Gsw gsw, CharSequence charSequence, CharSequence charSequence2, Integer num, Integer num2, Integer num3, String str, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) {
        18m.A1A(charSequence, mgv, mgy);
        csz.A0j(r5);
        this.A0D = charSequence;
        this.A0A = mgv;
        this.A09 = mgy;
        this.A00 = i;
        this.A01 = i2;
        this.A06 = r5;
        this.A08 = r7;
        this.A0C = charSequence2;
        this.A03 = truncateAt;
        this.A0E = num;
        this.A0B = gsw;
        this.A05 = r4;
        this.A0J = z;
        this.A0L = z2;
        this.A07 = r6;
        this.A0H = str;
        this.A0I = z3;
        this.A0K = z4;
        this.A0F = num2;
        this.A02 = i3;
        this.A0G = num3;
        this.A04 = r3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r36) throws 0Up {
        AbstractC4258MIh m3b;
        csz.A0n(r36);
        1Pz r19 = (1Pz) AbstractC1601L6u.A0y(r36, AbstractC4583MVi.A00);
        CharSequence charSequence = this.A0D;
        int i = this.A02;
        MGV mgv = this.A0A;
        C6046Mzu c6046Mzu = new C6046Mzu(this.A09, mgv, this.A0G, this.A0H, this.A0J, this.A0I);
        int i2 = this.A00;
        int i3 = this.A01;
        1QN r7 = this.A06;
        1RT r6 = this.A08;
        Gsw gsw = this.A0B;
        if (gsw instanceof C4035M9g) {
            C4035M9g c4035M9g = (C4035M9g) gsw;
            m3b = new M3b(c4035M9g.A01, c4035M9g.A00);
        } else {
            if (!(gsw instanceof GqK)) {
                throw 18k.A1A();
            }
            m3b = C3893M3c.A00;
        }
        TextUtils.TruncateAt truncateAt = this.A03;
        CharSequence charSequenceA0I = this.A0C;
        if (charSequenceA0I == null) {
            charSequenceA0I = 2ZT.A0I(r36, 2132029872);
        }
        Integer num = this.A0E;
        boolean z = this.A0L;
        1Rt r3 = this.A05;
        4Yc r2 = this.A07;
        boolean z2 = this.A0K;
        return new C3487Ltr(truncateAt, this.A04, r19, r3, r7, r2, r6, c6046Mzu, m3b, charSequence, charSequenceA0I, num, this.A0F, i2, i3, i, z, z2);
    }
}
