package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBS implements Runnable {
    public static final String __redex_internal_original_name = "FigNTRadioButtonComponentSpec$onCheckedChanged$1";
    public final /* synthetic */ Uut A00;
    public final /* synthetic */ Vln A01;
    public final /* synthetic */ 9Ae A02;
    public final /* synthetic */ boolean A03;

    public NBS(Uut uut, Vln vln, 9Ae r3, boolean z) {
        this.A03 = z;
        this.A00 = uut;
        this.A02 = r3;
        this.A01 = vln;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A03;
        if (z) {
            this.A00.A05();
        }
        9Ae r3 = this.A02;
        UwI.A01(r3).A02.A05(r3, Boolean.valueOf(z), "FigNTRadioButtonComponent.onCheckedChanged", 53, this.A01.BH7());
    }
}
