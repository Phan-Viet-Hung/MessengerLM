package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Luj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3540Luj extends 1NX {
    public static final 1Rt A07 = Fv8.A0O(2H1.A0E(1Rt.A02, Fv6.A05(2QH.A05)));
    public FbUserSession A00;
    public 1Rt A01;
    public 62i A02;
    public InterfaceC6725NSt A03;
    public MigColorScheme A04;
    public ImmutableList A05;
    public ImmutableList A06;

    public static final String A03(C4313MKk c4313MKk) {
        User user = c4313MKk.A02;
        if (user == null) {
            ThreadSummary threadSummary = c4313MKk.A00;
            return threadSummary != null ? 002.A0N("horizontal_row_user_item_tag", threadSummary.A0e) : "horizontal_row_user_item_tag";
        }
        String str = user.A18;
        csz.A0a(str);
        return 0SF.A0b("horizontal_row_user_item_tag", str);
    }

    public 1Jx render(2Gk r53) {
        csz.A0q(r53, 0);
        ImmutableList<User> immutableList = this.A06;
        ImmutableList<ThreadSummary> immutableList2 = this.A05;
        MigColorScheme migColorScheme = this.A04;
        ArrayList arrayListA0z = 001.A0z();
        for (User user : immutableList) {
            csz.A0f(migColorScheme);
            C4313MKk c4313MKk = new C4313MKk();
            c4313MKk.A02 = user;
            c4313MKk.A00 = null;
            c4313MKk.A01 = migColorScheme;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c4313MKk);
        }
        if (immutableList2 != null) {
            for (ThreadSummary threadSummary : immutableList2) {
                csz.A0f(migColorScheme);
                C4313MKk c4313MKk2 = new C4313MKk();
                c4313MKk2.A02 = null;
                c4313MKk2.A00 = threadSummary;
                c4313MKk2.A01 = migColorScheme;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c4313MKk2);
            }
        }
        62i r15 = this.A02;
        1Rt r14 = this.A01;
        long jA07 = ANS.A07();
        6C6 r17 = 8et.A0U;
        1PS r8 = r53.A0D;
        04s r2 = r8.A03.A01;
        XTE xte = r2.A06;
        boolean z = r2.A0O;
        boolean z2 = r2.A0g;
        Integer num = 0Rv.A00;
        8ek r3 = Fv3.A0b(r8);
        1Rt r19 = A07;
        8ek.A02(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r3, "start_padding");
        8ek.A04(r3, arrayListA0z, C6608NOf.A01(121), C6608NOf.A01(122), L7H.A02(this, 23));
        8ek.A02(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r3, "end_padding");
        return new 8er(r17, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r14, (2rI) null, (5pK) null, 9Pv.A05(r8, xte, 0, -1, AbstractC1600L6t.A08(r8.A0E, 1, jA07), z, z2), r3.A01, r15, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
    }
}
