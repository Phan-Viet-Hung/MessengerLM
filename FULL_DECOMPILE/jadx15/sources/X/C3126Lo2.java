package X;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3126Lo2 extends 1NX {
    public InterfaceC6707NSb A00;
    public Hq8 A01;
    public InterfaceC6685NRf A02;
    public C4812Mc4 A03;
    public C6403NEb A04;
    public C5124MhO A05;
    public Function0 A06;
    public fum A07;
    public C5309Mm7 A08;
    public boolean A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r26) throws 0Up {
        1Jx c2975Llb;
        boolean z;
        csz.A0q(r26, 0);
        r26.A09(-2075435853, 0);
        try {
            Function1 function1A0r = Fv4.A0r(r26, C6615NOm.A04(r26, this, 44));
            InterfaceC6685NRf interfaceC6685NRf = this.A02;
            if (interfaceC6685NRf instanceof N5F) {
                Set set = C3554Lux.A09;
                20X r7 = 1Rt.A02;
                long jA0G = 2J6.A0G();
                return new C3554Lux(2QR.A04(Fv6.A0h(r7, 1S9.A06(jA0G), Fv5.A0o(), jA0G), C1612L7f.A03(this, 122)), (N5F) interfaceC6685NRf, C6567NMp.A08(135), true, true, false, false, AbstractC5346Mmq.A0P(r26, MGU.A08));
            }
            if (interfaceC6685NRf instanceof N5G) {
                N5G n5g = (N5G) interfaceC6685NRf;
                C6403NEb c6403NEb = this.A04;
                boolean z2 = c6403NEb != null ? c6403NEb.A1N : false;
                InterfaceC6707NSb interfaceC6707NSb = this.A00;
                1Rt r6 = 2QR.A04(2H1.A0k(1Rt.A02, Fv5.A0m(), Fv5.A0o()), C1612L7f.A03(this, 123));
                if (c6403NEb == null) {
                    c6403NEb = new C6403NEb(null, -1, -1, false, false, false, false, false, false, false, false, false, false, false);
                } else {
                    z = true;
                    if (!c6403NEb.A1A) {
                    }
                    C5309Mm7 c5309Mm7 = this.A08;
                    csz.A0q(n5g, 0);
                    csz.A0q(interfaceC6707NSb, 1);
                    csz.A0q(c5309Mm7, 17);
                    c2975Llb = new C3159LoZ();
                    c2975Llb.A02 = n5g;
                    c2975Llb.A01 = interfaceC6707NSb;
                    c2975Llb.A0C = z2;
                    c2975Llb.A08 = true;
                    c2975Llb.A07 = true;
                    c2975Llb.A09 = true;
                    c2975Llb.A0B = true;
                    c2975Llb.A0A = z;
                    c2975Llb.A00 = r6;
                    c2975Llb.A05 = 0;
                    c2975Llb.A04 = 0;
                    c2975Llb.A03 = c6403NEb;
                    c2975Llb.A06 = c5309Mm7;
                }
                z = false;
                C5309Mm7 c5309Mm8 = this.A08;
                csz.A0q(n5g, 0);
                csz.A0q(interfaceC6707NSb, 1);
                csz.A0q(c5309Mm8, 17);
                c2975Llb = new C3159LoZ();
                c2975Llb.A02 = n5g;
                c2975Llb.A01 = interfaceC6707NSb;
                c2975Llb.A0C = z2;
                c2975Llb.A08 = true;
                c2975Llb.A07 = true;
                c2975Llb.A09 = true;
                c2975Llb.A0B = true;
                c2975Llb.A0A = z;
                c2975Llb.A00 = r6;
                c2975Llb.A05 = 0;
                c2975Llb.A04 = 0;
                c2975Llb.A03 = c6403NEb;
                c2975Llb.A06 = c5309Mm8;
            } else {
                if (!(interfaceC6685NRf instanceof N5H)) {
                    throw 18k.A1A();
                }
                N5H n5h = (N5H) interfaceC6685NRf;
                if (this.A09) {
                    Hq8 hq8 = this.A01;
                    if (this.A07 == null) {
                        function1A0r = null;
                    }
                    r26.A09(-2075435852, 0);
                    Function1 function1A02 = C1612L7f.A02(r26, this, 124);
                    L7H l7hA02 = L7H.A02(this, 86);
                    C4812Mc4 c4812Mc4 = this.A03;
                    Function0 function0 = this.A06;
                    C5124MhO c5124MhO = this.A05;
                    20X r1 = 1Rt.A02;
                    C6564NMm c6564NMmA05 = C6564NMm.A05(142);
                    csz.A0q(n5h, 0);
                    csz.A0l(function0);
                    csz.A0d(c5124MhO);
                    c2975Llb = new C3446LtC();
                    c2975Llb.A02 = n5h;
                    c2975Llb.A01 = hq8;
                    c2975Llb.A08 = function1A0r;
                    c2975Llb.A07 = function1A02;
                    c2975Llb.A09 = l7hA02;
                    c2975Llb.A03 = c4812Mc4;
                    c2975Llb.A00 = r1;
                    c2975Llb.A06 = function0;
                    c2975Llb.A05 = c6564NMmA05;
                    c2975Llb.A04 = c5124MhO;
                } else {
                    Hq8 hq9 = this.A01;
                    Function0 function1 = this.A06;
                    20X r2 = 1Rt.A02;
                    C6564NMm c6564NMmA06 = C6564NMm.A05(136);
                    csz.A0q(n5h, 0);
                    csz.A0g(function1);
                    c2975Llb = new C2975Llb();
                    c2975Llb.A02 = n5h;
                    c2975Llb.A01 = hq9;
                    c2975Llb.A00 = r2;
                    c2975Llb.A04 = function1;
                    c2975Llb.A03 = c6564NMmA06;
                }
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2975Llb;
        } catch (Throwable th) {
            r26.A07();
            throw th;
        }
    }
}
