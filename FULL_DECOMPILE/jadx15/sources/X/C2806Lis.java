package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lis, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2806Lis extends 1NX {
    public InterfaceC6707NSb A00;
    public C6170N5a A01;
    public 1X3 A02;

    public 1Jx render(2Gk r54) {
        20X r1 = Fv3.A0S(r54, 0);
        1Rt r43 = Fv7.A0W(2H1.A0U(r1, AbstractC5346Mmq.A0K(r54, MGX.A1T)));
        ArrayList arrayListA0z = 001.A0z();
        r54.A08(1489637146);
        try {
            CharSequence charSequenceA01 = AbstractC5254Mkg.A01(r54, AbstractC1602L6v.A15(r54, C6563NMl.A03(r54, 37), new Object[0]), new C6603NOa((65P) r54, this, (Function1) C6612NOj.A03(r54, 31)));
            csz.A0p(charSequenceA01);
            MGV mgv = MGV.A05;
            MGY mgy = MGY.A2p;
            1Rt r13 = 2H1.A0j(r1, AbstractC5346Mmq.A0K(r54, MGX.A1S), AbstractC5346Mmq.A0K(r54, MGX.A1R));
            1QN r14 = 1QN.A07;
            1RT r16 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z.add(new C3489Ltt(null, null, r13, r14, null, r16, mgy, mgv, gqK, charSequenceA01, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            for (MOT mot : this.A01.A03) {
                String str = mot.A00;
                if (str.length() > 0) {
                    arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0j(r1, AbstractC5346Mmq.A0K(r54, MGX.A1V), AbstractC5346Mmq.A0K(r54, MGX.A1U)), r14, null, r16, mgy, MGV.A03, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                }
                for (C4390MNr c4390MNr : mot.A01) {
                    long j = C3260LqC.A02;
                    L95 l95 = new L95(28, mot, r54, this);
                    csz.A0q(c4390MNr, 0);
                    C3260LqC c3260LqC = new C3260LqC();
                    c3260LqC.A00 = c4390MNr;
                    c3260LqC.A01 = l95;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3260LqC);
                }
            }
            return new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r54.A07();
            throw th;
        }
    }
}
