package com.facebook.messaging.friending.intent;

import X.19H;
import X.19I;
import X.1G5;
import X.1PS;
import X.1Pk;
import X.1uG;
import X.2LP;
import X.4HV;
import X.7Br;
import X.AbstractC4862Mct;
import X.AbstractC5347Mmr;
import X.C1822LGo;
import X.LGD;
import X.MMk;
import X.MXK;
import X.fdA;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AddFriendInSmallGroupRequestIntentHandler {
    public int A00 = 2;
    public final 19I A01 = 19H.A00(114972);

    public static final void A00(Context context, FbUserSession fbUserSession, AddFriendInSmallGroupRequestIntentHandler addFriendInSmallGroupRequestIntentHandler, long j, boolean z) {
        1PS r2 = new 1PS(context, (1uG) null, (1Pk) null);
        1G5 r15 = 7Br.A1D();
        C1822LGo c1822LGoA0D = AbstractC5347Mmr.A0D(r2, r2.A0M(z ? 2132023965 : 2132023964));
        C1822LGo c1822LGoA0D2 = AbstractC5347Mmr.A0D(r2, r2.A0M(2132039728));
        MXK mxk = MXK.A01;
        String strA00 = 4HV.A00(904);
        MMk mMkA00 = AbstractC4862Mct.A00(CallerContext.A0A(strA00), mxk, c1822LGoA0D2, null, null, r2, null);
        if (z) {
            LGD lgd = new LGD(r2);
            lgd.A0X(r2.A0M(2132020292));
            lgd.A0W(r2.A0M(2132020292));
            AbstractC5347Mmr.A0Y(lgd, c1822LGoA0D, new 2LP((1PS) null, (Function0) null, new fdA(0, j, context, fbUserSession, mMkA00, addFriendInSmallGroupRequestIntentHandler, r15)));
        }
        MMk mMkA01 = AbstractC4862Mct.A00(CallerContext.A0A(strA00), mxk, c1822LGoA0D, null, null, r2, null);
        r15.element = mMkA01;
        mMkA01.A01();
    }
}
