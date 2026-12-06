package X;

import android.content.Context;
import androidx.lifecycle.ViewModelLazy;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTP {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MmD A00(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineMEmuParams imagineMEmuParams, Function0 function0, Function1 function1) throws 0Up {
        int iOrdinal = imagineMEmuParams.A02.ordinal();
        if (iOrdinal == 1) {
            return new C4021M8s(context, interfaceC6707NSb, imagineMEmuParams, function1);
        }
        if (iOrdinal != 0) {
            throw 18k.A1A();
        }
        C4019M8q c4019M8q = new C4019M8q(context, interfaceC6707NSb);
        c4019M8q.A04 = imagineMEmuParams;
        c4019M8q.A09 = function1;
        c4019M8q.A08 = function0;
        c4019M8q.A06 = 0Uz.A00(0Rv.A0C, new C6570NMs(interfaceC6707NSb, c4019M8q, 79));
        c4019M8q.A00 = imagineMEmuParams.A0G ? MEJ.ForceDarkMode : MEJ.Default;
        c4019M8q.A0E = 1Y8.A0e();
        c4019M8q.A01 = 1Y8.A0A("IMPLEMENTATION").A00;
        c4019M8q.A05 = 1Y8.A0A("IMPLEMENTATION").A02;
        c4019M8q.A03 = new C4801Mbs(interfaceC6707NSb, imagineMEmuParams);
        c4019M8q.A07 = new ViewModelLazy(18k.A1D(M6T.class), C6563NMl.A03(c4019M8q, 137), new C6570NMs(interfaceC6707NSb, c4019M8q, 80), new FJo(6));
        c4019M8q.A02 = new C5079Mgc(context, AbstractC1600L6t.A0k(c4019M8q.A06), C6613NOk.A04(c4019M8q, 104));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4019M8q;
    }
}
