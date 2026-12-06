package X;

/* JADX INFO: renamed from: X.Lha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2726Lha extends 1NX {
    public C6403NEb A00;
    public String A01;

    public 1Jx render(2Gk r12) {
        csz.A0q(r12, 0);
        r12.A09(1877415930, 0);
        try {
            String str = this.A01;
            2Vu r6 = 2Vk.A01(r12, new Fvk(145), new Object[]{str});
            if (Fv8.A1W(r12, r6)) {
                return null;
            }
            1PS r5 = r12.A0D;
            float fA03 = r5.A0E.A03(12.0f);
            MGY mgy = MGY.A2w;
            C6403NEb c6403NEb = this.A00;
            int iA06 = AbstractC5346Mmq.A06(r12, mgy, c6403NEb != null ? c6403NEb.A0S : null);
            r12.A09(1877415931, 0);
            2Qp r4 = (2Qp) 2Gp.A00(r12, new HiP(fA03, iA06, 20), new Object[]{Integer.valueOf(iA06), Float.valueOf(fA03)});
            r12.A07();
            r12.A09(1877415932, 0);
            Fqo fqoA0U = AbstractC1602L6v.A0U(r12, FwJ.A00(this, 51), new Object[]{str, c6403NEb != null ? c6403NEb.A0V : null});
            r12.A09(1877415933, 0);
            C5632Mt2 c5632Mt2 = (C5632Mt2) 2Gp.A00(r12, FwJ.A00(r6, 50), new Object[]{str, r6});
            r12.A07();
            8f2 r1 = 8f0.A05(r5);
            r1.A28("MsgrEmbeddedScreensStepArtifactsComponent");
            r1.A0f(60.0f);
            r1.A0S(60.0f);
            r1.A0I();
            r1.A26(r4);
            r1.A27(fqoA0U);
            r1.A25(c5632Mt2);
            r1.A0B();
            return r1.A00;
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
