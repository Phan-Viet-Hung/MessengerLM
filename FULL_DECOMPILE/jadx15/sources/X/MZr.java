package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MZr {
    public final int A00;
    public final MD7 A01;
    public final CharSequence A02;
    public final boolean A03;

    public MZr(MYP myp) {
        this.A02 = myp.A02;
        this.A01 = myp.A01;
        this.A00 = myp.A00;
        this.A03 = myp.A03;
    }

    public void A00(C5174MiE c5174MiE) {
        csz.A0n(c5174MiE);
        c5174MiE.A01 = this.A00;
        c5174MiE.A0F = this.A03;
        c5174MiE.A05 = this.A01.locale;
    }
}
