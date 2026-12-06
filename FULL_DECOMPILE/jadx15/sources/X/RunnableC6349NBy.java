package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dsp.core.ColorData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NBy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6349NBy implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewMetaAiButtonWrapper$Companion$launchPromptSheet$1$onComposerTapped$1$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FragmentActivity A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ Function1 A04;
    public final /* synthetic */ boolean A05;

    public RunnableC6349NBy(FragmentActivity fragmentActivity, FbUserSession fbUserSession, ThreadKey threadKey, Function1 function1, long j, boolean z) {
        this.A01 = fragmentActivity;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A05 = z;
        this.A00 = j;
        this.A04 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        5TG r2 = 1oH.A03;
        FragmentActivity fragmentActivity = this.A01;
        Context contextA08 = Dhg.A08(fragmentActivity);
        Parcelable parcelable = this.A03;
        FbUserSession fbUserSession = this.A02;
        r2.A06(contextA08, fbUserSession, parcelable, (75V) null);
        if (!this.A05) {
            6KS r5 = new 6KS();
            long j = this.A00;
            Bundle bundleA06 = 001.A06();
            bundleA06.putParcelable("thread_key", parcelable);
            bundleA06.putLong(4HV.A00(594), j);
            bundleA06.putBoolean("is_fullscreen", false);
            r5.setArguments(bundleA06);
            this.A04.invoke(r5);
            return;
        }
        long j2 = this.A00;
        N0M n0m = new N0M();
        n0m.A02 = fbUserSession;
        n0m.A01 = parcelable;
        n0m.A00 = j2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        T0C t0c = T0C.A00;
        ColorData colorDataA00 = MUT.A00(fragmentActivity, MGY.A1t);
        U9o u9o = T1o.A0e;
        U9p u9p = T1o.A0b;
        T1n t1n = T1o.A0d;
        T0l t0l = T0l.A03;
        AbstractC4944MeE.A00(fragmentActivity, n0m, AbstractC5336Mmg.A08(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, u9p, t1n, u9o, t0c), fbUserSession, C6570NMs.A00(n0m, fbUserSession, 138));
    }
}
