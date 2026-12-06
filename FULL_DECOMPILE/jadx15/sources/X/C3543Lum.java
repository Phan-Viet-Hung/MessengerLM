package X;

import android.content.Context;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lum, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3543Lum extends 1NX {
    public static final Integer A07 = 0Rv.A0C;
    public final InterfaceC6707NSb A00;
    public final Hq8 A01;
    public final N5G A02;
    public final C6403NEb A03;
    public final C5309Mm7 A04;
    public final boolean A05;
    public final boolean A06;

    public C3543Lum(InterfaceC6707NSb interfaceC6707NSb, Hq8 hq8, N5G n5g, C6403NEb c6403NEb, C5309Mm7 c5309Mm7, boolean z, boolean z2) {
        AbstractC1602L6v.A1S(interfaceC6707NSb, n5g, c5309Mm7);
        this.A00 = interfaceC6707NSb;
        this.A02 = n5g;
        this.A03 = c6403NEb;
        this.A01 = hq8;
        this.A06 = z;
        this.A04 = c5309Mm7;
        this.A05 = z2;
    }

    public 1Jx render(2Gk r16) {
        csz.A0q(r16, 0);
        C6403NEb c6403NEb = this.A03;
        String str = c6403NEb.A0S;
        boolean z = c6403NEb.A1A;
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        Hq8 hq8 = this.A01;
        C5309Mm7 c5309Mm7 = this.A04;
        Fv6.A1Z(interfaceC6707NSb, c6403NEb, c5309Mm7);
        C6233N7l c6233N7l = new C6233N7l();
        c6233N7l.A04 = z;
        c6233N7l.A00 = interfaceC6707NSb;
        c6233N7l.A02 = c6403NEb;
        c6233N7l.A01 = hq8;
        c6233N7l.A03 = c5309Mm7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MXH mxh = new MXH(this);
        boolean zA0P = AbstractC5346Mmq.A0P(r16, MGU.A0e);
        Context context = r16.A0D.A0B;
        02y[] r10 = 02y.A01(MGN.class, MGN.A05);
        long j = C3471Ltb.A0D;
        N5G n5g = this.A02;
        csz.A0q(n5g, 0);
        List list = n5g.A02;
        int i = n5g.A01;
        int i2 = n5g.A00;
        C4406MOh c4406MOh = new C4406MOh();
        c4406MOh.A02 = list;
        c4406MOh.A01 = i;
        c4406MOh.A00 = i2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z2 = this.A06;
        boolean zA0P2 = AbstractC5346Mmq.A0P(r16, MGU.A0m);
        C6568NMq c6568NMqA01 = C6568NMq.A01(r16, this, 43);
        C6524NKy c6524NKy = new C6524NKy(26, context, this, zA0P);
        fum fumVar = c6403NEb.A0f;
        fum fumVar2 = c6403NEb.A0g;
        boolean z3 = c6403NEb.A1H;
        boolean z4 = this.A05;
        C3471Ltb c3471Ltb = new C3471Ltb();
        c3471Ltb.A03 = c4406MOh;
        c3471Ltb.A02 = c6233N7l;
        c3471Ltb.A01 = mxh;
        c3471Ltb.A0B = z2;
        c3471Ltb.A04 = str;
        c3471Ltb.A0C = zA0P2;
        c3471Ltb.A05 = c6568NMqA01;
        c3471Ltb.A06 = c6524NKy;
        c3471Ltb.A07 = fumVar;
        c3471Ltb.A08 = fumVar2;
        c3471Ltb.A09 = z3;
        c3471Ltb.A00 = interfaceC6707NSb;
        c3471Ltb.A0A = z4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC1601L6u.A0Z(c3471Ltb, r10);
    }
}
