package X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: X.Mk9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5230Mk9 {
    public static final CallerContext A07 = CallerContext.A0A(C5230Mk9.class.getName());
    public MLJ A00;
    public MMk A01;
    public boolean A02;
    public final 0MK A05 = 18v.A00(147685);
    public final 0MK A03 = 18v.A00(147540);
    public final 0MK A04 = 18w.A00(246479);
    public final PriorityQueue A06 = new PriorityQueue(10, new NCG());

    public static final void A00(C5230Mk9 c5230Mk9, FbUserSession fbUserSession) {
        MLJ mlj;
        Activity activityA0C;
        if (c5230Mk9.A02) {
            return;
        }
        PriorityQueue priorityQueue = c5230Mk9.A06;
        if (priorityQueue.isEmpty() || (mlj = (MLJ) priorityQueue.poll()) == null || (activityA0C = ((1PK) 18k.A0n(c5230Mk9.A03)).A0C()) == null) {
            return;
        }
        18l.A1N(c5230Mk9.A04);
        String str = mlj.A04;
        csz.A0q(str, 1);
        0K2 r4 = 1Nf.A00(fbUserSession).A5Z("fb4a_stories_surfaces_error_handler");
        if (r4.isSampled()) {
            r4.A9w("source", str);
            r4.A9w(Nc0.A00(634), "STORY_INSTANT_FEEDBACK");
            r4.A7P("action", false);
            r4.EAs();
        }
        c5230Mk9.A02 = true;
        1PS r7 = new 1PS(activityA0C, (1uG) null, (1Pk) null);
        c5230Mk9.A00 = mlj;
        int i = mlj.A00;
        C1822LGo c1822LGo = new C1822LGo(r7);
        String strA0M = AbstractC5347Mmr.A0M(c1822LGo, i);
        if (strA0M != null) {
            LI4 li4 = c1822LGo.A04;
            li4.A02 = strA0M;
            li4.A03 = true;
            c1822LGo.A04 = li4;
        }
        c1822LGo.A07 = mlj.A03;
        c1822LGo.A03 = null;
        MMk mMkA00 = AbstractC4862Mct.A00(A07, MXK.A01, c1822LGo, new C5625Msv(c5230Mk9, mlj, fbUserSession), null, r7, 0Rv.A00);
        c5230Mk9.A01 = mMkA00;
        mMkA00.A01();
    }

    public final void A01(MLJ mlj) {
        this.A06.offer(mlj);
        A00(this, 19p.A00((5Xr) 18k.A0n(this.A05)));
    }
}
