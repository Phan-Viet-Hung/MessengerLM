package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcV implements Runnable {
    public static final String __redex_internal_original_name = "StandaloneSharedAlbumsRepository$Handle$loadOnUiThread$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ K5x A01;
    public final /* synthetic */ hMd A02;
    public final /* synthetic */ Long A03;

    public KcV(K5x k5x, hMd hmd, Long l, int i) {
        this.A01 = k5x;
        this.A00 = i;
        this.A03 = l;
        this.A02 = hmd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K5x k5x = this.A01;
        int i = this.A00;
        if (K5x.A06(k5x, i)) {
            Long l = this.A03;
            if (l != null) {
                k5x.A05 = l;
                hMd hmd = this.A02;
                ((Tuj) hmd.A02.DRE()).A00(l.longValue()).A9h(new KUK(i, 8, k5x, hmd), hMd.A00(hmd));
                return;
            }
            Object value = k5x.A0F.getValue();
            if (value == null) {
                throw 001.A0P();
            }
            Iqc iqc = (Iqc) value;
            Integer num = 0Rv.A0j;
            List list = iqc.A02;
            Ioi ioi = iqc.A00;
            csz.A0n(list);
            K5x.A00(new Iqc(ioi, num, list), k5x);
        }
    }
}
