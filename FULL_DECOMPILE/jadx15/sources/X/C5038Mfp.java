package X;

import android.text.Editable;

/* JADX INFO: renamed from: X.Mfp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5038Mfp {
    public final int A00;
    public final int A01;
    public final Editable A02;
    public final Integer A03;
    public final boolean A04;

    public C5038Mfp(Editable editable, Integer num, int i, int i2, boolean z) {
        this.A04 = z;
        this.A02 = editable;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = num;
    }

    public static String A00(C5038Mfp c5038Mfp) {
        return c5038Mfp.A02.subSequence(c5038Mfp.A01, c5038Mfp.A00).toString();
    }
}
