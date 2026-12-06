package X;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGY extends LH3 {
    public int A00;
    public InterfaceC6740NTi A01;
    public 5T1 A02;
    public ArrayList A03;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0n(c4439MPo);
        InterfaceC6740NTi interfaceC6740NTi = this.A01;
        if (interfaceC6740NTi == null) {
            return null;
        }
        int iA03 = super.A03.A03(this.A00) + interfaceC6740NTi.B81(c4439MPo);
        5T1 r5 = this.A02;
        2J8 r4 = 2J8.A09;
        interfaceC6740NTi.EFa(r4, this.A00);
        r5.A26(interfaceC6740NTi.ASx(c4439MPo));
        Iterator it = this.A03.iterator();
        csz.A0a(it);
        while (it.hasNext()) {
            InterfaceC6740NTi interfaceC6740NTi2 = (InterfaceC6740NTi) 18l.A0d(it);
            interfaceC6740NTi2.EFd(r4, interfaceC6740NTi2.B81(c4439MPo) == -1 ? 0 : iA03 - interfaceC6740NTi2.B81(c4439MPo));
            r5.A26(interfaceC6740NTi2.ASx(c4439MPo));
        }
        return r5;
    }
}
