package X;

import android.text.TextUtils;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Ld7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2496Ld7 extends DataClassSuper {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final TextUtils.TruncateAt A04;
    public final C2529LeD A05;
    public final 2Qs A06;
    public final 2QN A07;
    public final CharSequence A08;
    public final Integer A09;
    public final Integer A0A;
    public final Integer A0B;
    public final Integer A0C;
    public final boolean A0D;
    public final boolean A0E;

    public /* synthetic */ C2496Ld7(TextUtils.TruncateAt truncateAt, C2529LeD c2529LeD, 2Qs r20, 2QN r21, CharSequence charSequence, Integer num, int i, int i2, long j, boolean z, boolean z2) {
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        C2529LeD c2529LeD2 = c2529LeD;
        2Qs r13 = r20;
        2QN r12 = r21;
        CharSequence charSequence2 = charSequence;
        Integer num2 = num;
        int i3 = i;
        long j2 = j;
        boolean z3 = z2;
        boolean zA1P = Dhg.A1P(i2 & 1, z);
        r12 = (i2 & 4) != 0 ? 2QN.A04 : r12;
        truncateAt2 = (i2 & 8) != 0 ? TextUtils.TruncateAt.END : truncateAt2;
        charSequence2 = (i2 & 16) != 0 ? null : charSequence2;
        i3 = (i2 & 64) != 0 ? Integer.MAX_VALUE : i3;
        j2 = (i2 & 128) != 0 ? 9221401712017801216L : j2;
        c2529LeD2 = (i2 & 256) != 0 ? null : c2529LeD2;
        Integer num3 = 0Rv.A00;
        num2 = (i2 & 2048) != 0 ? num3 : num2;
        r13 = (i2 & 8192) != 0 ? 2Qs.A04 : r13;
        z3 = (i2 & 131072) != 0 ? true : z3;
        csz.A0f(r12);
        csz.A0g(truncateAt2);
        csz.A0e(num2);
        csz.A0q(r13, 13);
        this.A0E = zA1P;
        this.A07 = r12;
        this.A04 = truncateAt2;
        this.A08 = charSequence2;
        this.A01 = Integer.MIN_VALUE;
        this.A00 = i3;
        this.A02 = j2;
        this.A05 = c2529LeD2;
        this.A0B = num3;
        this.A09 = num2;
        this.A0C = num3;
        this.A06 = r13;
        this.A0A = num3;
        this.A03 = 9221401712017801216L;
        this.A0D = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C2496Ld7() {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        this(null, objArr, objArr2, objArr3, objArr4, objArr5, 0, 524287, 0L, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
    }
}
