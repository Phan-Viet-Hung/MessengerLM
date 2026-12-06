package X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MR3 {
    @Deprecated(message = "This component has been deprecated, please use KComponent version", replaceWith = @ReplaceWith(expression = "FDSTextInput", imports = {"com.facebook.fds.textinput.FDSTextInput"}))
    public static final C1813LGf A00(1PS r2) {
        EnumC4141MDk enumC4141MDk = EnumC4141MDk.A03;
        C1813LGf c1813LGf = new C1813LGf(r2);
        c1813LGf.A01 = enumC4141MDk;
        c1813LGf.A00 = MI3.A02;
        c1813LGf.A02 = iRE.A07;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1813LGf;
    }
}
