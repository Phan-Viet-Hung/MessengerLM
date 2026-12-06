package X;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0M extends b8N {
    public final int $t;
    public final Object A00;

    public M0M(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void A03(Exception exc) {
        int i = this.$t;
        csz.A0n(exc);
        if (i != 0) {
            Mm8 mm8 = ((C2966LlS) this.A00).A01;
            String string = exc.toString();
            csz.A0q(string, 0);
            Mm8.A01(EnumC4244MHt.A0x, null, null, EnumC4223MGy.CAMERA_CAPTURE_ERROR, mm8, string);
            3dx.A00().FWa(164832702, "memu_onboarding");
            return;
        }
        Mm8 mm9 = ((C3590LvX) this.A00).A02;
        String string2 = exc.toString();
        csz.A0q(string2, 0);
        Mm8.A01(EnumC4244MHt.A0x, null, null, EnumC4223MGy.CAMERA_CAPTURE_ERROR, mm9, string2);
        3dx.A00().FWa(164832702, "memu_onboarding");
    }

    public /* bridge */ /* synthetic */ void A04(Object obj) {
        Function1 function1;
        Bitmap bitmap = (Bitmap) obj;
        if (this.$t != 0) {
            C2966LlS c2966LlS = (C2966LlS) this.A00;
            if (bitmap == null) {
                Mm8.A01(EnumC4244MHt.A0R, null, null, EnumC4223MGy.CAMERA_CAPTURE_ERROR, c2966LlS.A01, "Created bitmap is null");
                3dx.A00().FWa(164832702, "memu_onboarding");
                return;
            }
            function1 = c2966LlS.A04;
        } else {
            C3590LvX c3590LvX = (C3590LvX) this.A00;
            if (bitmap == null) {
                Mm8.A01(EnumC4244MHt.A0R, null, null, EnumC4223MGy.CAMERA_CAPTURE_ERROR, c3590LvX.A02, "Created bitmap is null");
                3dx.A00().FWa(164832702, "memu_onboarding");
                return;
            }
            function1 = c3590LvX.A04;
        }
        M6D m6d = new M6D();
        m6d.A00 = bitmap;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(m6d);
    }
}
