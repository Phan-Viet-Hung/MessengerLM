package X;

import android.content.Context;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUZ {
    public static final void A00(Context context, InterfaceC6707NSb interfaceC6707NSb, EnumC4132MDb enumC4132MDb, M95 m95, Function1 function1) {
        csz.A0f(m95);
        C4846Mcd c4846Mcd = m95.A01;
        C4788Mbf c4788Mbf = c4846Mcd.A04;
        csz.A0n(interfaceC6707NSb);
        C3916M4g c3916M4g = C3916M4g.A00;
        Integer num = c4788Mbf.A00;
        Integer num2 = 0Rv.A00;
        boolean z = false;
        MetaAINuxUiConfig metaAINuxUiConfig = new MetaAINuxUiConfig(null, false, 001.A1W(num, num2), false, true);
        boolean z2 = c4846Mcd.A0G;
        boolean z3 = c4846Mcd.A0F;
        Integer num3 = c4846Mcd.A05;
        String strA01 = AbstractC4964MeY.A01(num3);
        boolean zA1Y = 18k.A1Y(1B2.A06(), 72341001750388450L);
        Integer num4 = c4788Mbf.A00;
        if ((num3 == 0Rv.A03 || num3 == 0Rv.A1G || num3 == 0Rv.A02 || num3 == 0Rv.A08 || num3 == 0Rv.A09 || num3 == 0Rv.A0D || num3 == num2 || num3 == 0Rv.A01) && (18k.A1Y(1B2.A06(), 72341001750388450L) || 18k.A1Y(1B2.A06(), 72341001750257376L) || 18k.A1Y(1B2.A06(), 72341001750322913L))) {
            csz.A0n(interfaceC6707NSb);
            z = true;
        }
        MetaAILoggingParams metaAILoggingParams = c4846Mcd.A01;
        String str = metaAILoggingParams.A06;
        String str2 = metaAILoggingParams.A0C;
        String str3 = metaAILoggingParams.A04;
        String str4 = metaAILoggingParams.A09;
        MetaAINuxArgs metaAINuxArgs = new MetaAINuxArgs(new MetaAILoggingParams(EnumC4229MHe.MISC, metaAILoggingParams.A01, null, str, str2, str3, str4, null, null, null, null, null, null, null), enumC4132MDb, metaAINuxUiConfig, num4, strA01, null, null, z2, z3, zA1Y, z, false);
        InterfaceC6707NSb interfaceC6707NSb2 = m95.A00;
        C6609NOg c6609NOgA01 = C6609NOg.A01(function1, 71);
        synchronized (C4020M8r.A07) {
            if (!C4020M8r.A06) {
                C4020M8r c4020M8r = new C4020M8r(context, interfaceC6707NSb2);
                c4020M8r.A02 = metaAINuxArgs;
                c4020M8r.A05 = c6609NOgA01;
                c4020M8r.A00 = MEJ.Default;
                c4020M8r.A04 = context.getString(2132029982);
                c4020M8r.A01 = 1Y8.A0A("IMPLEMENTATION").A00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4020M8r.A0J();
                C4020M8r.A06 = true;
            }
        }
    }
}
