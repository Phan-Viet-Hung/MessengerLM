package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3159LoZ extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public N5G A02;
    public C6403NEb A03;
    public Integer A04;
    public Integer A05;
    public C5309Mm7 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public 1Jx render(2Gk r13) {
        csz.A0n(r13);
        boolean z = this.A0A;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        C6403NEb c6403NEb = this.A03;
        C5309Mm7 c5309Mm7 = this.A06;
        Fv6.A1Z(interfaceC6707NSb, c6403NEb, c5309Mm7);
        C6233N7l c6233N7l = new C6233N7l();
        c6233N7l.A04 = z;
        c6233N7l.A00 = interfaceC6707NSb;
        c6233N7l.A02 = c6403NEb;
        c6233N7l.A01 = null;
        c6233N7l.A03 = c5309Mm7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        N5G n5g = this.A02;
        csz.A0n(n5g);
        List list = n5g.A02;
        int i = n5g.A01;
        int i2 = n5g.A00;
        C4406MOh c4406MOh = new C4406MOh();
        c4406MOh.A02 = list;
        c4406MOh.A01 = i;
        c4406MOh.A00 = i2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z2 = this.A0C;
        boolean z3 = this.A08;
        boolean z4 = this.A07;
        boolean z5 = this.A09;
        boolean z6 = this.A0B;
        1Rt r3 = this.A00;
        Integer num = this.A05;
        Integer num2 = this.A04;
        C3160Loa c3160Loa = new C3160Loa();
        c3160Loa.A02 = c4406MOh;
        c3160Loa.A0C = z2;
        c3160Loa.A01 = c6233N7l;
        c3160Loa.A05 = null;
        c3160Loa.A09 = z3;
        c3160Loa.A08 = z4;
        c3160Loa.A0A = z5;
        c3160Loa.A0B = z6;
        c3160Loa.A00 = r3;
        c3160Loa.A04 = num;
        c3160Loa.A03 = num2;
        c3160Loa.A06 = null;
        c3160Loa.A07 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3160Loa;
    }
}
