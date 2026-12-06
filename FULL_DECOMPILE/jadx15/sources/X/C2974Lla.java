package X;

import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lla, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2974Lla extends 1NX {
    public Hf7 A00;
    public InterfaceC6707NSb A01;
    public C6403NEb A02;
    public C6180N5k A03;
    public C5309Mm7 A04;

    public 1Jx render(2Gk r32) {
        csz.A0q(r32, 0);
        1S9 r21 = AbstractC5346Mmq.A0K(r32, MGX.A0f);
        1Rt r20 = 2H1.A0R(1Rt.A02, AbstractC5346Mmq.A0K(r32, MGX.A0e));
        ArrayList arrayListA0z = 001.A0z();
        C6180N5k c6180N5k = this.A03;
        N6F n6f = c6180N5k.A02;
        Integer num = c6180N5k.A05;
        Hf7 hf7 = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        Fv6.A17(0, n6f, num, interfaceC6707NSb);
        C3513LuI c3513LuI = new C3513LuI();
        c3513LuI.A02 = n6f;
        c3513LuI.A03 = num;
        c3513LuI.A00 = hf7;
        c3513LuI.A01 = interfaceC6707NSb;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3513LuI);
        C4853Mck c4853Mck = c6180N5k.A00.A00;
        String str = c4853Mck.A00;
        List list = c4853Mck.A01;
        C6403NEb c6403NEb = this.A02;
        arrayListA0z.add(new C3614Lvv(interfaceC6707NSb, null, c6403NEb, null, c6403NEb.A0A, null, str, list, this.A04, c6403NEb.A12, c6403NEb.A1N, false));
        return new 2JV(r20, r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
