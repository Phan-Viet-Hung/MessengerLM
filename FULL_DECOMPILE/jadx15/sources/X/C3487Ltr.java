package X;

import android.text.TextUtils;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3487Ltr extends 1NX {
    public final int A00;
    public final int A01;
    public final int A02;
    public final TextUtils.TruncateAt A03;
    public final 5dD A04;
    public final 1Rt A05;
    public final 1QN A06;
    public final 4Yc A07;
    public final 1RT A08;
    public final AbstractC4258MIh A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final 1Pz A0G;
    public final InterfaceC7000NbT A0H;

    public C3487Ltr(TextUtils.TruncateAt truncateAt, 5dD r3, 1Pz r4, 1Rt r5, 1QN r6, 4Yc r7, 1RT r8, InterfaceC7000NbT interfaceC7000NbT, AbstractC4258MIh abstractC4258MIh, CharSequence charSequence, CharSequence charSequence2, Integer num, Integer num2, int i, int i2, int i3, boolean z, boolean z2) {
        18m.A1A(charSequence, interfaceC7000NbT, abstractC4258MIh);
        csz.A0i(r6);
        csz.A0j(r8);
        this.A0B = charSequence;
        this.A0H = interfaceC7000NbT;
        this.A09 = abstractC4258MIh;
        this.A00 = i;
        this.A01 = i2;
        this.A06 = r6;
        this.A08 = r8;
        this.A0A = charSequence2;
        this.A03 = truncateAt;
        this.A0C = num;
        this.A0F = z;
        this.A05 = r5;
        this.A07 = r7;
        this.A0G = r4;
        this.A0E = z2;
        this.A0D = num2;
        this.A02 = i3;
        this.A04 = r3;
    }

    public 1Jx render(2Gk r14) {
        C3648LwU c3648LwU;
        csz.A0q(r14, 0);
        r14.A09(-1029909644, 0);
        try {
            C4426MPb c4426MPb = (C4426MPb) AbstractC5253Mkf.A02(r14, this.A0H);
            r14.A07();
            r14.A09(-1029909643, 0);
            1Px r7 = (1Px) C6571NMt.A00(r14, c4426MPb, this, new Object[]{c4426MPb, this.A09, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A06, this.A08, this.A0A, this.A0D, this.A04}, 76);
            r14.A07();
            1Pz r1 = this.A0G;
            boolean z = this.A0E;
            CharSequence charSequence = this.A0B;
            20X r4 = this.A05;
            if (z) {
                if (r4 == null) {
                    r4 = 1Rt.A02;
                }
                csz.A0q(charSequence, 0);
                csz.A0f(r4);
                c3648LwU = new C3648LwU();
                c3648LwU.A02 = charSequence;
                c3648LwU.A01 = r7;
                c3648LwU.A00 = r4;
                c3648LwU.A03 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                if (r4 == null) {
                    r4 = 1Rt.A02;
                }
                c3648LwU = new 4YY((1PX) null, r4, (4EB) null, (4Yd) null, r7, this.A07, charSequence, true, false, false);
            }
            if (r1 != null) {
                ((1Jx) c3648LwU).mHandle = r1;
            }
            return c3648LwU;
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
