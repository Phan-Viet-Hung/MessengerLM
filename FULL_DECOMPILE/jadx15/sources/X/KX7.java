package X;

import com.google.common.base.Function;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX7 implements Function {
    public final /* synthetic */ HtJ A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public KX7(HtJ htJ, boolean z, boolean z2) {
        this.A00 = htJ;
        this.A01 = z;
        this.A02 = z2;
    }

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Gl2 gl2 = (Gl2) obj;
        if (gl2 == null) {
            return null;
        }
        HtJ htJ = this.A00;
        boolean z = this.A01;
        boolean z2 = this.A02;
        return ((JuL) 19I.A0F(htJ.A0K)).A02(htJ.A04, K2t.A01(gl2, 9, System.currentTimeMillis(), z, z2, htJ.A0v, false, false));
    }
}
