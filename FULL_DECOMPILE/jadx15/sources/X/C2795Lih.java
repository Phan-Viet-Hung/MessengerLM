package X;

import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2795Lih extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public CanvasIcebreakersViewModel A02;

    public 1Jx render(2Gk r47) {
        NRY nry;
        csz.A0q(r47, 0);
        r47.A09(-898206058, 0);
        try {
            CanvasIcebreakersViewModel canvasIcebreakersViewModel = this.A02;
            C4809Mc1 c4809Mc1 = (C4809Mc1) 4a9.A01(r47, canvasIcebreakersViewModel.A0J);
            r47.A07();
            r47.A09(-898206057, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r47);
            r47.A09(-898206056, 0);
            int iA00 = 001.A00(4a9.A01(r47, canvasIcebreakersViewModel.A0I));
            r47.A07();
            NRW nrw = c4809Mc1.A01;
            boolean z = c4809Mc1.A05;
            if (nrw instanceof N4K) {
                N4K n4k = (N4K) nrw;
                List list = n4k.A01;
                C4368MMu c4368MMu = n4k.A00;
                csz.A0q(list, 0);
                csz.A0o(c4368MMu);
                N4S n4s = new N4S();
                n4s.A01 = list;
                n4s.A00 = c4368MMu;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                nry = n4s;
            } else {
                nry = nrw instanceof N4O ? N4U.A00 : N4T.A00;
            }
            r47.A09(-898206055, 0);
            2Vu r11 = C6567NMp.A03(r47, 165);
            r47.A09(-898206054, 0);
            Unit unit = Unit.INSTANCE;
            long j = ((1S9) 2Gp.A00(r47, C6556NMe.A02(r47, 76), new Object[]{unit})).A00;
            r47.A07();
            r47.A09(-898206053, 0);
            2Vw.A00(r47, new Fvv(r11, r47, 133), new Object[]{unit});
            if (Fv8.A1W(r47, r11)) {
                j = 9221401712017801216L;
            }
            2JS r40 = 2JS.A04;
            2JR r41 = 2JR.A03;
            1Rt r36 = Fv6.A0S(2QR.A04(this.A00, C6613NOk.A04(this, 13)), j);
            ArrayList arrayListA0z = 001.A0z();
            C3939M5e c3939M5e = new C3939M5e(nry, false);
            InterfaceC6707NSb interfaceC6707NSb = this.A01;
            ImageAspectRatio imageAspectRatio = c4809Mc1.A00;
            boolean z2 = canvasIcebreakersViewModel.A0L;
            MB3 mb3 = canvasIcebreakersViewModel.A06;
            NIY niyA13 = AbstractC1600L6t.A13(canvasIcebreakersViewModel, 65);
            NIY niyA14 = AbstractC1600L6t.A13(canvasIcebreakersViewModel, 66);
            20X r5 = 1Rt.A02;
            1Rt r2 = Fv5.A0T(r5, 100.0f);
            csz.A0q(interfaceC6707NSb, 1);
            csz.A0f(imageAspectRatio);
            csz.A0i(mb3);
            C3110Lnm c3110Lnm = new C3110Lnm();
            c3110Lnm.A02 = c3939M5e;
            c3110Lnm.A01 = interfaceC6707NSb;
            c3110Lnm.A03 = imageAspectRatio;
            c3110Lnm.A07 = z2;
            c3110Lnm.A08 = z;
            c3110Lnm.A04 = mb3;
            c3110Lnm.A05 = niyA13;
            c3110Lnm.A06 = niyA14;
            c3110Lnm.A00 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3110Lnm);
            if (canvasIcebreakersViewModel.A0O) {
                String str = c4809Mc1.A03;
                String str2 = c4809Mc1.A02;
                arrayListA0z.add(new C3484Lto(AbstractC5346Mmq.A0H(r47, 2H1.A08(r5, 100.0f), MGY.A1t, null), l9pA00, MGT.A08, str, str2, null, null, null, C6556NMe.A02(this, 73), C6556NMe.A02(this, 74), C6556NMe.A02(this, 75), C6613NOk.A04(this, 14), iA00, ANS.A07(), true, false, true));
            }
            return new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, r40, r41, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r47.A07();
            throw th;
        }
    }
}
