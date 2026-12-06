package X;

import android.text.TextUtils;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MiE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5174MiE {
    public float A00;
    public int A03;
    public 5dD A05;
    public C5224Mk3 A06;
    public 4Yc A09;
    public CharSequence A0A;
    public Integer A0B;
    public Integer A0C;
    public Integer A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public 2QN A08 = 2QN.A04;
    public TextUtils.TruncateAt A04 = TextUtils.TruncateAt.END;
    public int A01 = Integer.MAX_VALUE;
    public int A02 = Integer.MIN_VALUE;
    public 2Qs A07 = 2Qs.A04;

    public C5174MiE() {
        Integer num = 0Rv.A00;
        this.A0C = num;
        this.A0B = num;
        this.A0D = num;
        this.A0E = true;
    }

    public static C5174MiE A00() {
        return new C5174MiE();
    }

    public final MZ1 A01() {
        boolean z = this.A0F;
        boolean z2 = this.A0G;
        2QN r0 = this.A08;
        TextUtils.TruncateAt truncateAt = this.A04;
        CharSequence charSequence = this.A0A;
        int i = this.A01;
        int i2 = this.A02;
        float f = this.A00;
        C5224Mk3 c5224Mk3 = this.A06;
        2Qs r10 = this.A07;
        5dD r9 = this.A05;
        Integer num = this.A0C;
        Integer num2 = this.A0B;
        Integer num3 = this.A0D;
        4Yc r5 = this.A09;
        boolean z3 = this.A0H;
        int i3 = this.A03;
        boolean z4 = this.A0E;
        MZ1 mz1 = new MZ1();
        mz1.A0F = z;
        mz1.A0G = z2;
        mz1.A08 = r0;
        mz1.A04 = truncateAt;
        mz1.A0A = charSequence;
        mz1.A01 = i;
        mz1.A02 = i2;
        mz1.A00 = f;
        mz1.A06 = c5224Mk3;
        mz1.A07 = r10;
        mz1.A05 = r9;
        mz1.A0C = num;
        mz1.A0B = num2;
        mz1.A0D = num3;
        mz1.A09 = r5;
        mz1.A0H = z3;
        mz1.A03 = i3;
        mz1.A0E = z4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mz1;
    }

    public final void A02(1js r2) {
        if (r2 != null) {
            this.A06 = new C5224Mk3(r2);
        }
    }

    public final void A03(MDF mdf) {
        csz.A0n(mdf);
        this.A07 = mdf.textAlignment;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    public final void A04(MZ1 mz1) {
        boolean z;
        int i = this.A01;
        if (i == Integer.MAX_VALUE) {
            i = mz1.A01;
        }
        this.A01 = i;
        int i2 = this.A02;
        if (i2 == Integer.MIN_VALUE) {
            i2 = mz1.A02;
        }
        this.A02 = i2;
        boolean z2 = this.A0F;
        if (!z2) {
            z2 = mz1.A0F;
        }
        this.A0F = z2;
        2Qs r0 = mz1.A07;
        if (r0 == null) {
            r0 = this.A07;
        }
        this.A07 = r0;
        C5224Mk3 c5224Mk3 = mz1.A06;
        if (c5224Mk3 == null) {
            c5224Mk3 = this.A06;
        }
        this.A06 = c5224Mk3;
        boolean z3 = mz1.A0G;
        if (!z3) {
            z3 = this.A0G;
        }
        this.A0G = z3;
        2QN r1 = mz1.A08;
        if (r1 == 2QN.A04) {
            r1 = this.A08;
        }
        this.A08 = r1;
        TextUtils.TruncateAt truncateAt = mz1.A04;
        if (truncateAt == TextUtils.TruncateAt.END) {
            truncateAt = this.A04;
        }
        this.A04 = truncateAt;
        CharSequence charSequence = mz1.A0A;
        if (charSequence == null) {
            charSequence = this.A0A;
        }
        this.A0A = charSequence;
        float f = mz1.A00;
        if (f == 0.0f) {
            f = this.A00;
        }
        this.A00 = f;
        Integer num = mz1.A0C;
        Integer num2 = 0Rv.A00;
        if (num == num2) {
            num = this.A0C;
        }
        this.A0C = num;
        Integer num3 = mz1.A0B;
        if (num3 == num2) {
            num3 = this.A0B;
        }
        this.A0B = num3;
        Integer num4 = mz1.A0D;
        if (num4 == num2) {
            num4 = this.A0D;
        }
        this.A0D = num4;
        if (!mz1.A0H) {
            z = this.A0H;
        }
        this.A0H = z;
        int i3 = mz1.A03;
        if (i3 != 0) {
            i3 = this.A03;
        }
        this.A03 = i3;
        5dD r2 = mz1.A05;
        if (r2 == null) {
            r2 = this.A05;
        }
        this.A05 = r2;
        4Yc r3 = mz1.A09;
        if (r3 == null) {
            r3 = this.A09;
        }
        this.A09 = r3;
        this.A0E = mz1.A0E;
    }
}
