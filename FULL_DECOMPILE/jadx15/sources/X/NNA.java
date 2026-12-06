package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNA extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNA(Object obj, int i, int i2, boolean z) {
        super(1);
        this.$t = i2;
        this.A02 = z;
        this.A01 = obj;
        this.A00 = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.$t == 0) {
            boolean z = false;
            if (this.A02) {
                GXs gXs = (GXs) this.A01;
                if (gXs.A04 == null && this.A00 < gXs.A03.size() - 1) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
        2J3 r5 = (2J3) obj;
        csz.A0q(r5, 0);
        if (this.A02) {
            C2789Lib c2789Lib = (C2789Lib) this.A01;
            ML8 ml8 = c2789Lib.A01;
            String str = c2789Lib.A02.A0N;
            if (str == null) {
                throw 001.A0P();
            }
            20X r8 = 1Rt.A02;
            1Rt r7 = 2QL.A0Q(r8, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            FbUserSession fbUserSession = ml8.A02;
            MigColorScheme migColorScheme = ml8.A03;
            csz.A0q(fbUserSession, 0);
            csz.A0o(migColorScheme);
            CRS crs = new CRS();
            crs.A01 = fbUserSession;
            crs.A03 = migColorScheme;
            crs.A00 = 0.0f;
            crs.A04 = str;
            crs.A02 = r7;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            List list = r5.A01;
            Fv4.A1E(crs, r5, (String) null, list);
            Fv4.A1E(new 2IP(20Y.A0G(2QL.A0E(r8, Fv8.A0o()), this.A00), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r5, (String) null, list);
        }
        return Unit.INSTANCE;
    }
}
