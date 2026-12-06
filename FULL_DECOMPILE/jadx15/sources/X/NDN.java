package X;

import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDN implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        NTK ntk;
        C4735Man c4735Man;
        csz.A0f(interfaceC6721NSp);
        csz.A0q(c5309Mm7, 3);
        if (!(interfaceC6721NSp instanceof ifA) || c4837McT == null || (ntk = c4837McT.A07) == null) {
            return null;
        }
        List list = ((ifA) interfaceC6721NSp).A00.A00;
        Function0 function0 = c4837McT.A06;
        C6403NEb c6403NEb = c4837McT.A05;
        if (c6403NEb == null || (c4735Man = c6403NEb.A05) == null) {
            c4735Man = new C4735Man();
            c4735Man.A00 = 3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        Fv6.A1Z(ntk, c5309Mm7, c4735Man);
        C2980Llg c2980Llg = new C2980Llg();
        c2980Llg.A01 = list;
        c2980Llg.A04 = ntk;
        c2980Llg.A03 = c5309Mm7;
        c2980Llg.A02 = function0;
        c2980Llg.A00 = c4735Man;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2980Llg;
    }
}
