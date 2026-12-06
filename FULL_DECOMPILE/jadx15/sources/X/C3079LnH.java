package X;

import android.text.Layout;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LnH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3079LnH extends 1NX {
    public int A00;
    public int A01;
    public Layout.Alignment A02;
    public 20V A03;
    public MigColorScheme A04;
    public Integer A05;
    public List A06;
    public boolean A07;

    public 1Jx render(2Gk r25) {
        csz.A0q(r25, 0);
        List list = this.A06;
        if (list.isEmpty()) {
            return null;
        }
        r25.A09(1423882900, 0);
        try {
            2Vu r2 = L75.A01(r25, 63);
            r25.A09(1423882901, 0);
            C5037Mfo c5037Mfo = (C5037Mfo) L75.A02(r25, new Object[0], 64);
            r25.A07();
            r25.A09(1423882902, 0);
            2Vw.A00(r25, C6571NMt.A02(c5037Mfo, r2, this, 41), new Object[]{c5037Mfo, 7Bs.A0i(list)});
            r25.A07();
            int iA03 = AbstractC1601L6u.A03(r25.A0D, 1, 2J6.A0b(this.A01));
            r25.A09(1423882903, 0);
            List listA15 = Fv6.A15(r25, L7X.A00(this, iA03, 17), new Object[]{list, Integer.valueOf(iA03)});
            L8W l8wA03 = L8W.A03(this, 18);
            int iA04 = Fv7.A04(r2) % list.size();
            20X r3 = 1Rt.A02;
            1Rt r13 = 2QR.A06(2QR.A07(2Jv.A01(2H1.A0N(r3, Fv7.A0x(this.A00))), L8W.A03(c5037Mfo, 16), 0.0f, 0.0f), L8W.A03(c5037Mfo, 17), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2tA(r3, L81.A0K(l8wA03, listA15, 7)));
            AtomicLong atomicLong = dOp.A08;
            arrayListA0z.add(new dOp(AbstractC1603L6w.A0K(2QL.A06(r3), ANS.A07()), this.A02 == Layout.Alignment.ALIGN_CENTER ? 0Rv.A01 : 0Rv.A00, new 1xS(iA04, list.get(iA04)), "AnimatedContent", C6608NOf.A01(120), C6608NOf.A01(18), (Function1) null, new C6620NOr(l8wA03, iA03, 0)));
            return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r25.A07();
            throw th;
        }
    }
}
