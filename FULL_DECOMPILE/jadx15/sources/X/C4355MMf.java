package X;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.MMf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4355MMf {
    public int A00;
    public HmV A01;
    public String A02;
    public 3CK A03;
    public 5zU A04;
    public Yoq A05;
    public Fuk A06;
    public 5Jf A07;

    public final void A00() {
        5Jf r1 = this.A07;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        this.A07 = null;
        this.A02 = null;
        this.A05.Fpa(C3836Lza.A00);
    }

    public final void A01(String str) {
        Yoq yoq = this.A05;
        if (yoq.getValue() != C3836Lza.A00) {
            String strA12 = 4HW.A12(str);
            if (!csz.areEqual(this.A02, strA12) || yoq.getValue() == C3837Lzb.A00) {
                this.A02 = strA12;
                5Bx r4 = Fv6.A16(this.A07);
                yoq.Fpa(C3838Lzc.A00);
                this.A07 = 1G9.A04(this.A03, new NHX(this, strA12, r4, 5), this.A04);
            }
        }
    }
}
