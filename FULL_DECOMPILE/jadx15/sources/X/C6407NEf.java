package X;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NEf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6407NEf implements NTK {
    public static final Integer A08 = 0Rv.A0B;
    public final InterfaceC6707NSb A00;
    public final C4713MaP A01;
    public final InterfaceC7030Nbz A02;
    public final C6403NEb A03;
    public final List A04;
    public final AtomicBoolean A05;
    public final AtomicBoolean A06;
    public final C5309Mm7 A07;

    public C6407NEf(InterfaceC6707NSb interfaceC6707NSb, C4713MaP c4713MaP, InterfaceC7030Nbz interfaceC7030Nbz, C6403NEb c6403NEb, List list, C5309Mm7 c5309Mm7) {
        csz.A0q(interfaceC6707NSb, 0);
        csz.A0g(c5309Mm7);
        this.A00 = interfaceC6707NSb;
        this.A02 = interfaceC7030Nbz;
        this.A03 = c6403NEb;
        this.A07 = c5309Mm7;
        this.A01 = c4713MaP;
        this.A04 = list;
        this.A06 = 4HW.A1B(false);
        this.A05 = 4HW.A1B(false);
    }

    public static final 1NX A00(C6407NEf c6407NEf, N6B n6b, Integer num, int i, boolean z) {
        C6403NEb c6403NEb = c6407NEf.A03;
        if (!c6403NEb.A1I) {
            InterfaceC7030Nbz interfaceC7030Nbz = c6407NEf.A02;
            if (interfaceC7030Nbz == null) {
                return null;
            }
            C4853Mck c4853Mck = n6b.A00;
            return interfaceC7030Nbz.DFW(num, c4853Mck.A00, c4853Mck.A01, i);
        }
        if (!c6403NEb.A0i.A06) {
            Iterator itA02 = C5309Mm7.A02(InterfaceC7022Nbr.class, "get", c6407NEf.A07);
            while (itA02.hasNext() && !Fv9.A1X(InterfaceC7022Nbr.class, itA02)) {
            }
        } else if (z) {
            Iterator itA03 = C5309Mm7.A02(InterfaceC7022Nbr.class, "get", c6407NEf.A07);
            while (itA03.hasNext() && !Fv9.A1X(InterfaceC7022Nbr.class, itA03)) {
            }
        }
        InterfaceC6707NSb interfaceC6707NSb = c6407NEf.A00;
        C4853Mck c4853Mck2 = n6b.A00;
        String str = c4853Mck2.A00;
        List list = c4853Mck2.A01;
        C5309Mm7 c5309Mm7 = c6407NEf.A07;
        return new C3614Lvv(interfaceC6707NSb, A01(c6407NEf), c6403NEb, null, c6403NEb.A0A, num, str, list, c5309Mm7, c6403NEb.A12, c6403NEb.A1N, c6403NEb.A1S);
    }

    public static final Hq8 A01(C6407NEf c6407NEf) {
        5wd r0;
        Object value;
        Iterator itA0i = Fv9.A0i(Hq8.class, c6407NEf.A07);
        do {
            if (!itA0i.hasNext()) {
                return null;
            }
            java.util.Map.Entry entryA1A = 001.A1A(itA0i);
            r0 = Fv3.A15(entryA1A);
            value = entryA1A.getValue();
        } while (!Fv4.A1b(Hq8.class, r0));
        return (Hq8) (value instanceof Hq8 ? value : null);
    }

    public static final C6403NEb A02(InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0q(interfaceC6707NSb, 0);
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36319677974330382L);
        boolean zA1Y2 = 18k.A1Y(1B2.A09(), 36319677976493087L);
        boolean zA1Y3 = 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36319677976099868L);
        boolean zA1Y4 = 18k.A1Y(1B2.A09(), 36319677976165405L);
        int iA09 = 18k.A09(1B2.A09(), 36601152952997457L);
        boolean zA1Y5 = 18k.A1Y(1B2.A09(), 36319677976230942L);
        int iA010 = 18k.A09(1B2.A09(), 36601152953062994L);
        int iA011 = 18k.A09(1B2.A09(), 36601152953128531L);
        boolean zA1Y6 = 18k.A1Y(1B2.A09(), 36319677977148453L);
        csz.A0n(interfaceC6707NSb);
        C4830McM c4830McM = new C4830McM();
        c4830McM.A08 = zA1Y3;
        c4830McM.A06 = zA1Y4;
        c4830McM.A02 = 50;
        c4830McM.A01 = iA09;
        c4830McM.A09 = zA1Y5;
        c4830McM.A03 = iA010;
        c4830McM.A04 = iA011;
        c4830McM.A07 = zA1Y6;
        c4830McM.A05 = Integer.MAX_VALUE;
        c4830McM.A00 = 20;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C6403NEb(c4830McM, -16780849, -14729217, false, true, zA1Y, zA1Y2, true, true, 18k.A1Y(1B2.A09(), 36319677976558624L), 18k.A1Y(1B2.A09(), 36319677976689698L), true, true, true);
    }

    @Override // X.NTK
    public void D6M() {
        C6403NEb c6403NEb = this.A03;
        if (c6403NEb.A0j == MGN.A02) {
            Iterator itA0i = Fv9.A0i(InterfaceC7013Nbi.class, this.A07);
            while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7013Nbi.class, itA0i)) {
            }
        } else if (c6403NEb.A0o) {
            C5267Mkt.A00();
        }
    }

    @Override // X.NTK
    public 1Jx Fzc(Context context, Function0 function0, InterfaceC6732NTa interfaceC6732NTa, C5309Mm7 c5309Mm7, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) throws Exception {
        AoM aoMA04;
        csz.A0n(context);
        csz.A0g(c5309Mm7);
        C6545NLt c6545NLt = new C6545NLt(context, this, function0, interfaceC6732NTa, c5309Mm7, i, i2, i3, z, z2, z3, z5, z4);
        String strA00 = 18j.A00(59);
        String strA01 = 000.A00(11);
        if (interfaceC6732NTa instanceof C6187N5r) {
            return (1Jx) c6545NLt.invoke();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer num = A08;
        AoM aoMA05 = AoL.A04(num, 0Rv.A01, (Throwable) null);
        String strBMd = interfaceC6732NTa.BMd();
        AbstractC4953MeN.A01(aoMA05, strBMd);
        AbstractC4953MeN.A00(aoMA05, i);
        C4713MaP c4713MaP = this.A01;
        aoMA05.A05(c4713MaP);
        aoMA05.A03();
        try {
            1Jx r10 = (1Jx) c6545NLt.invoke();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (r10 != null) {
                aoMA04 = AoL.A04(num, 0Rv.A0C, (Throwable) null);
                AbstractC4953MeN.A01(aoMA04, strBMd);
                AbstractC4953MeN.A00(aoMA04, i);
                aoMA04.A09(strA01, String.valueOf(jCurrentTimeMillis2));
            } else {
                aoMA04 = AoL.A04(num, 0Rv.A0N, (Throwable) null);
                AbstractC4953MeN.A01(aoMA04, strBMd);
                AbstractC4953MeN.A00(aoMA04, i);
                aoMA04.A09(strA01, String.valueOf(jCurrentTimeMillis2));
                aoMA04.A09(strA00, 18j.A00(199));
            }
            aoMA04.A05(c4713MaP);
            aoMA04.A03();
            return r10;
        } catch (Exception e) {
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            AoM aoMA06 = AoL.A04(num, 0Rv.A0N, e);
            AbstractC4953MeN.A01(aoMA06, strBMd);
            AbstractC4953MeN.A00(aoMA06, i);
            aoMA06.A09(strA01, String.valueOf(jCurrentTimeMillis3));
            AbstractC1602L6v.A1M(aoMA06, c4713MaP, strA00, "exception");
            throw e;
        }
    }

    @Override // X.NTK
    public 1NX Fzd(Context context, Function0 function0, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        18m.A1B(context, interfaceC6721NSp, c5309Mm7);
        if (!(interfaceC6721NSp instanceof C6408NEg) && !(interfaceC6721NSp instanceof C6418NEq) && !(interfaceC6721NSp instanceof C6414NEm) && (interfaceC6721NSp instanceof C6412NEk) && this.A02 != null) {
            csz.A0o(((C6412NEk) interfaceC6721NSp).A00);
        }
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C4713MaP c4713MaP = this.A01;
        C6403NEb c6403NEb = this.A03;
        InterfaceC7030Nbz interfaceC7030Nbz = this.A02;
        C4837McT c4837McT = new C4837McT();
        c4837McT.A02 = i;
        c4837McT.A08 = z;
        c4837McT.A0A = z4;
        c4837McT.A0C = z2;
        c4837McT.A06 = function0;
        c4837McT.A0B = z3;
        c4837McT.A03 = c4713MaP;
        c4837McT.A05 = c6403NEb;
        c4837McT.A07 = this;
        c4837McT.A04 = interfaceC7030Nbz;
        c4837McT.A01 = i2;
        c4837McT.A00 = i3;
        c4837McT.A09 = z5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Iterator it = 19H.A03(379).iterator();
        while (it.hasNext()) {
            1NX r0 = ((InterfaceC6720NSo) it.next()).AsA(context, interfaceC6707NSb, c4837McT, c5309Mm7, interfaceC6721NSp);
            if (r0 != null) {
                return r0;
            }
        }
        return null;
    }
}
