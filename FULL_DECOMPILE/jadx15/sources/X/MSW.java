package X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSW {
    public static final void A00(0YG r19, FbUserSession fbUserSession, BDo bDo, 4nJ r22, boolean z) throws Exception {
        FragmentActivity fragmentActivity = r22.A00;
        FragmentActivity fragmentActivity2 = fragmentActivity instanceof FragmentActivity ? fragmentActivity : null;
        Long lValueOf = Long.valueOf(bDo.A00.A00);
        Fvw fvw = new Fvw(14, r22, z);
        csz.A0f(fbUserSession);
        AtomicBoolean atomicBoolean = iPV.A00;
        if (atomicBoolean.compareAndSet(false, true)) {
            long jLongValue = lValueOf.longValue();
            M96 m96 = new M96(fbUserSession, 0Rv.A0N, 48);
            m96.A01 = fbUserSession;
            m96.A00 = jLongValue;
            m96.A02 = fvw;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                VNK vnk = new VNK(0.9f, false);
                U9o u9o = U9o.A05;
                CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
                fixedAlpha.A00 = 0.5f;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC4958MeS.A00(fragmentActivity, fragmentActivity2, null, AbstractC5336Mmg.A05(MUT.A00(fragmentActivity, MGY.A39), fixedAlpha, T1o.A0b, new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0), T0l.A03, T1o.A0d, u9o, vnk, r19 != null ? new N0C(r19, null) : null), null, null, m96, 18j.A00(1327), true);
            } catch (Exception e) {
                atomicBoolean.set(false);
                throw e;
            }
        }
    }
}
