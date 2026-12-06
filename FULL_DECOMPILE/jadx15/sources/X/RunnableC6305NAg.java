package X;

/* JADX INFO: renamed from: X.NAg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6305NAg implements Runnable {
    public static final String __redex_internal_original_name = "InstantGameArcadeFbIconAnimatedComponent$render$1";
    public final /* synthetic */ 2Gk A00;
    public final /* synthetic */ C3263LqF A01;

    public RunnableC6305NAg(2Gk r1, C3263LqF c3263LqF) {
        this.A00 = r1;
        this.A01 = c3263LqF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2Gk r7 = this.A00;
        r7.A08(-311790831);
        try {
            85P r6 = new 85P();
            5lx r5 = C3263LqF.A02;
            ((3DM) r6).A02 = r5;
            2mN r4 = 1QY.A07("transition_key_arcade_fb_icon_text");
            61W r3 = 2ae.A08;
            AbstractC1604L6x.A0v(r5, r4, r3, 0.0f);
            61W r2 = 2ae.A00;
            AbstractC1604L6x.A0v(r5, r4, r2, 0.0f);
            2mN r1 = 1QY.A07("transtion_key_arcade_fb_icon_background");
            AbstractC1604L6x.A0v(r5, r1, r3, 32.0f);
            r1.A02(Fv6.A01(r1, r2));
            ((3DM) r1).A02 = r5;
            Fv3.A1Q(r7, new 1QY[]{r6, r4, r1});
        } finally {
            r7.A07();
        }
    }
}
