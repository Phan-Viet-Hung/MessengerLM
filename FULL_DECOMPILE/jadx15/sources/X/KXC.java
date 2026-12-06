package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXC implements Function {
    public static final KXC A00 = new KXC();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC0998Kt3 interfaceC0998Kt3;
        InterfaceC0997Kt2 interfaceC0997Kt2DUS;
        InterfaceC0996Kt1 interfaceC0996Kt1CIf;
        ImmutableList immutableListDE9;
        ImmutableList immutableListA00;
        63B r7 = (63B) obj;
        ImmutableList.Builder builderA0q = 7Br.A0q();
        if (r7 == null || (interfaceC0998Kt3 = (InterfaceC0998Kt3) r7.Cue()) == null || (interfaceC0997Kt2DUS = interfaceC0998Kt3.DUS()) == null || (interfaceC0996Kt1CIf = interfaceC0997Kt2DUS.CIf()) == null || (immutableListDE9 = interfaceC0996Kt1CIf.DE9()) == null || (immutableListA00 = 8zc.A00(immutableListDE9)) == null) {
            return ImmutableList.of();
        }
        DPY dpyA0V = 18l.A0V(immutableListA00);
        while (dpyA0V.hasNext()) {
            InterfaceC1577L5s interfaceC1577L5s = (InterfaceC1577L5s) dpyA0V.next();
            csz.A0p(interfaceC1577L5s);
            iMD imd = new iMD();
            imd.A01 = interfaceC1577L5s.Cxd();
            imd.A03 = interfaceC1577L5s.getPosition();
            imd.A00 = interfaceC1577L5s.CJ2();
            imd.A02 = interfaceC1577L5s.CJ3();
            imd.A04 = interfaceC1577L5s.DIl();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            builderA0q.add(imd);
        }
        return 393.A00(builderA0q);
    }
}
