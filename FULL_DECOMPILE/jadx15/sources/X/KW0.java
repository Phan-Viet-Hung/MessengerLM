package X;

import android.content.Intent;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KW0 implements 5iq {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ 19I A02;
    public final /* synthetic */ 19I A03;
    public final /* synthetic */ 19I A04;
    public final /* synthetic */ ThreadSummary A05;
    public final /* synthetic */ Iyr A06;
    public final /* synthetic */ User A07;
    public final /* synthetic */ boolean A08;

    public KW0(FbUserSession fbUserSession, 19I r2, 19I r3, 19I r4, 19I r5, ThreadSummary threadSummary, Iyr iyr, User user, boolean z) {
        this.A05 = threadSummary;
        this.A02 = r2;
        this.A00 = fbUserSession;
        this.A03 = r3;
        this.A07 = user;
        this.A06 = iyr;
        this.A08 = z;
        this.A04 = r4;
        this.A01 = r5;
    }

    public void EZ8(551 r6) {
        boolean zA1O;
        User userA00 = ((1zr) 19I.A0F(this.A04)).A00(this.A07.A0p);
        if (userA00 == null || (zA1O = 18m.A1O(userA00.A01(), 2TV.A04)) == this.A08) {
            return;
        }
        JVn jVn = (JVn) 19I.A0F(this.A01);
        jVn.A01(userA00.A18, "profile_in_messenger_thread_action");
        jVn.A02 = "block_user_success";
        jVn.A04.put("is_blocked", String.valueOf(zA1O));
        jVn.A00();
    }

    public void EZC(551 r9) {
        ThreadSummary threadSummary = this.A05;
        if (2mY.A09(threadSummary)) {
            this.A02.get();
            Biv.A07(this.A00, 4HW.A0p(threadSummary.A0e), 9, 7Bs.A07(this.A07), HqD.A1T(this.A03, threadSummary));
        }
    }

    public void FCd(MotionEvent motionEvent) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }
}
