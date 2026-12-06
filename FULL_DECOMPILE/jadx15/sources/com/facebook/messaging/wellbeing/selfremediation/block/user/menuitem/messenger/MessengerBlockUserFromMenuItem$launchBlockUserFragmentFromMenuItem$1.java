package com.facebook.messaging.wellbeing.selfremediation.block.user.menuitem.messenger;

import X.04M;
import X.0YG;
import X.18k;
import X.190;
import X.1EX;
import X.1F2;
import X.1G9;
import X.1HI;
import X.3CK;
import X.5Bx;
import X.5Oq;
import X.5Os;
import X.7Yu;
import X.JGJ;
import X.Jc9;
import X.K5p;
import X.Kf4;
import X.Kf8;
import X.Vuz;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.wellbeing.selfremediation.block.user.menuitem.messenger.MessengerBlockUserFromMenuItem$launchBlockUserFragmentFromMenuItem$1", f = "MessengerBlockUserFromMenuItem.kt", l = {67, 75}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MessengerBlockUserFromMenuItem$launchBlockUserFragmentFromMenuItem$1 extends Vuz implements fum {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 5Os $hasFragmentManager;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ UserKey $userKey;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ Jc9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerBlockUserFromMenuItem$launchBlockUserFragmentFromMenuItem$1(Context context, FbUserSession fbUserSession, ThreadKey threadKey, Jc9 jc9, UserKey userKey, 5Os r7, 5Bx r8) {
        super(2, r8);
        this.$hasFragmentManager = r7;
        this.$context = context;
        this.$fbUserSession = fbUserSession;
        this.$userKey = userKey;
        this.this$0 = jc9;
        this.$threadKey = threadKey;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        5Os r6 = this.$hasFragmentManager;
        Context context = this.$context;
        FbUserSession fbUserSession = this.$fbUserSession;
        UserKey userKey = this.$userKey;
        return new MessengerBlockUserFromMenuItem$launchBlockUserFragmentFromMenuItem$1(context, fbUserSession, this.$threadKey, this.this$0, userKey, r6, r10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        5Oq r3;
        0YG r4;
        K5p k5p;
        FbUserSession fbUserSession;
        User user;
        Object objAQi = obj;
        1HI r0 = 1HI.A02;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                r3 = (5Oq) this.L$1;
                04M.A01(obj);
            } else {
                if (i != 2) {
                    throw 18k.A0i();
                }
                user = (User) this.L$7;
                fbUserSession = (FbUserSession) this.L$6;
                k5p = (K5p) this.L$5;
                r4 = (0YG) this.L$3;
                04M.A01(obj);
            }
            K5p.A02(r4, fbUserSession, (ThreadSummary) objAQi, JGJ.A0D, k5p, user);
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        1F2 r5 = 1EX.A08();
        3CK r6 = 1EX.A00();
        UserKey userKey = this.$userKey;
        7Yu r7 = 1G9.A02(r6, new Kf4(this.$context, this.$fbUserSession, this.this$0, userKey, null, 7), r5);
        1F2 r8 = 1EX.A08();
        r3 = 1G9.A02(1EX.A00(), new Kf8(this.$fbUserSession, this.$threadKey, this.this$0, (5Bx) null, 21), r8);
        this.L$0 = null;
        this.L$1 = r3;
        this.label = 1;
        objAQi = r7.AQi(this);
        if (objAQi == r0) {
            return r0;
        }
        User user2 = (User) objAQi;
        r4 = this.$hasFragmentManager.EHM();
        if (user2 != null && r4 != null) {
            190.A03(247429);
            k5p = new K5p(this.$context);
            fbUserSession = this.$fbUserSession;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = r4;
            this.L$4 = null;
            this.L$5 = k5p;
            this.L$6 = fbUserSession;
            this.L$7 = user2;
            this.label = 2;
            Object objAQi2 = r3.AQi(this);
            if (objAQi2 == r0) {
                return r0;
            }
            user = user2;
            objAQi = objAQi2;
            K5p.A02(r4, fbUserSession, (ThreadSummary) objAQi, JGJ.A0D, k5p, user);
        }
        return Unit.INSTANCE;
    }
}
