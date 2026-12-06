package X;

import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3435Lt1 extends 1NX {
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public InterfaceC6707NSb A00;
    public C6403NEb A01;
    public N6B A02;
    public N6B A03;
    public N6C A04;
    public List A05;
    public List A06;
    public fum A07;
    public boolean A08;

    static {
        long jA09 = 2J6.A09();
        A09 = jA09;
        A0B = jA09;
        A0A = 2J6.A07();
    }

    public 1Jx render(2Gk r29) {
        MGV mgv;
        MGY mgy;
        1NX metaAIRichTextComponentV2;
        20X r2 = Fv3.A0S(r29, 0);
        ArrayList arrayListA0z = 001.A0z();
        C6403NEb c6403NEb = this.A01;
        boolean z = c6403NEb.A19;
        C4853Mck c4853Mck = this.A02.A00;
        String str = c4853Mck.A00;
        List list = c4853Mck.A01;
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        if (z) {
            mgv = MGV.A03;
            mgy = MGY.A2p;
        } else {
            mgv = MGV.A0l;
            mgy = MGY.A0R;
        }
        C5309Mm7 c5309Mm7 = new C5309Mm7(18k.A1D(HlO.class));
        csz.A0n(interfaceC6707NSb);
        arrayListA0z.add(new MetaAIRichTextComponentV2(interfaceC6707NSb, c6403NEb, mgy, mgv, str, list, c5309Mm7));
        N6B n6b = this.A03;
        if (n6b != null) {
            C4853Mck c4853Mck2 = n6b.A00;
            String str2 = c4853Mck2.A00;
            List list2 = c4853Mck2.A01;
            MGV mgv2 = z ? MGV.A02 : MGV.A0S;
            MGY mgy2 = MGY.A2p;
            C5309Mm7 c5309Mm8 = new C5309Mm7(18k.A1D(HlO.class));
            csz.A0n(interfaceC6707NSb);
            arrayListA0z.add(new MetaAIRichTextComponentV2(interfaceC6707NSb, c6403NEb, mgy2, mgv2, str2, list2, c5309Mm8));
        }
        List list3 = this.A06;
        if (!list3.isEmpty()) {
            1Rt r18 = ANS.A0P(r2, A0B);
            ArrayList arrayListA0z2 = 001.A0z();
            java.util.Map map = c6403NEb.A0V;
            fum fumVar = this.A07;
            long j = C3425Lsr.A08;
            MGY mgy3 = MGY.A0r;
            csz.A0j(map);
            csz.A0k(fumVar);
            C3425Lsr c3425Lsr = new C3425Lsr();
            c3425Lsr.A05 = list3;
            c3425Lsr.A00 = 3;
            c3425Lsr.A02 = r2;
            c3425Lsr.A01 = j;
            c3425Lsr.A04 = mgy3;
            c3425Lsr.A03 = null;
            c3425Lsr.A06 = map;
            c3425Lsr.A07 = fumVar;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3425Lsr);
            arrayListA0z.add(new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        List list4 = this.A05;
        if (!list4.isEmpty()) {
            long j2 = C3385LsD.A06;
            1Rt r9 = ANS.A0P(r2, A09);
            C3385LsD c3385LsD = new C3385LsD();
            c3385LsD.A03 = list4;
            c3385LsD.A02 = null;
            c3385LsD.A04 = true;
            c3385LsD.A05 = true;
            c3385LsD.A00 = 8.0f;
            c3385LsD.A01 = r9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3385LsD);
        }
        N6C n6c = this.A04;
        if (n6c != null) {
            1Rt r10 = ANS.A0P(r2, A0A);
            ArrayList arrayListA0z3 = 001.A0z();
            if (this.A08 && n6c.A03) {
                String str3 = n6c.A01;
                MGV mgv3 = MGV.A05;
                MGY mgy4 = MGY.A2p;
                C5309Mm7 c5309Mm9 = new C5309Mm7(18k.A1D(HlO.class));
                csz.A0n(interfaceC6707NSb);
                metaAIRichTextComponentV2 = new C3247Lpz(new MetaAIRichTextComponentV2(interfaceC6707NSb, c6403NEb, mgy4, mgv3, str3, null, c5309Mm9), null);
            } else {
                String str4 = n6c.A01;
                MGV mgv4 = MGV.A05;
                MGY mgy5 = MGY.A2p;
                C5309Mm7 c5309Mm10 = new C5309Mm7(18k.A1D(HlO.class));
                csz.A0n(interfaceC6707NSb);
                metaAIRichTextComponentV2 = new MetaAIRichTextComponentV2(interfaceC6707NSb, c6403NEb, mgy5, mgv4, str4, null, c5309Mm10);
            }
            arrayListA0z3.add(metaAIRichTextComponentV2);
            arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
