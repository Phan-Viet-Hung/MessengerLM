package X;

import java.util.Arrays;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUA {
    public static final List A00() {
        C6210N6o c6210N6o = new C6210N6o();
        NKW nkw = NKW.A00;
        C6213N6r c6213N6r = new C6213N6r();
        c6213N6r.A00 = nkw;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return Arrays.asList(c6210N6o, c6213N6r, new C6212N6q(), new C6211N6p());
    }
}
