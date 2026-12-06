package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MMh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4357MMh {
    public 5tF A00;
    public 5CQ A01;
    public S0H A02;
    public Object A03;
    public Object A04;
    public Function1 A05;
    public Function1 A06;
    public Yoq A07;

    public final 1fT A00() {
        synchronized (this.A03) {
            if (this.A01 == null) {
                this.A01 = null;
                5Mf r4 = (5Mf) this.A06.invoke(this.A04);
                this.A05.invoke(r4);
                this.A01 = this.A00.Anl(new C5640MtA(this, 5), new C5648MtI(this, 10), r4, 1Ip.A01);
            }
        }
        return Dhg.A10((5Jf) null, this.A07);
    }

    public void A01() {
        synchronized (this.A03) {
            5CQ r0 = this.A01;
            if (r0 != null) {
                r0.cancel();
            }
            this.A01 = null;
        }
    }
}
