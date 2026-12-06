package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: X.Mve, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5794Mve implements Q9h {
    public final /* synthetic */ FragmentActivity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ MigColorScheme A03;
    public final /* synthetic */ 5Hh A04;
    public final /* synthetic */ C5328MmY A05;
    public final /* synthetic */ AtomicReference A06;

    public C5794Mve(FragmentActivity fragmentActivity, FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, 5Hh r5, C5328MmY c5328MmY, AtomicReference atomicReference) {
        this.A01 = fbUserSession;
        this.A00 = fragmentActivity;
        this.A05 = c5328MmY;
        this.A06 = atomicReference;
        this.A02 = threadKey;
        this.A03 = migColorScheme;
        this.A04 = r5;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void onClick(View view) throws 0Up {
        long jLongValue;
        XLV xlvA00;
        csz.A0q(view, 0);
        1hl r0 = (1hl) 195.A02(98906);
        FbUserSession fbUserSession = this.A01;
        if (r0.A04(fbUserSession) && (xlvA00 = UQc.A00(18k.A0N(this.A00))) != null) {
            xlvA00.A01("GROUP_CHAT_THREAD_HEADER", 1);
            return;
        }
        C5328MmY c5328MmY = this.A05;
        AoM aoMA00 = AoL.A00(c5328MmY.A02);
        aoMA00.A07("8");
        C5328MmY.A05(c5328MmY, aoMA00, "deterministic_entrypoint");
        5ly r2 = (5ly) 195.A02(98579);
        String string = (String) this.A06.getAndSet(null);
        if (string == null) {
            r2.A01();
            string = r2.A01.toString();
        }
        String strA0f = 18l.A0f();
        ThreadKey threadKey = this.A02;
        NOX nox = new NOX(this.A03, fbUserSession, this.A00, this.A04, view, threadKey, strA0f, string, 4);
        if (threadKey.A1G()) {
            Number numberA0m = 18k.A0m(threadKey, C5271Mkx.A01);
            if (numberA0m == null) {
                4uo.A00(2Oy.A00, fbUserSession, CallerContext.A0A("ThreadViewMetaAiButtonWrapper"), HqD.A0S(), threadKey).A03(new HIm(nox, threadKey, 2));
                return;
            }
            jLongValue = numberA0m.longValue();
        } else {
            jLongValue = threadKey.A12();
        }
        nox.invoke(Long.valueOf(jLongValue));
    }
}
