package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.TimeZone;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lsz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3433Lsz extends 1NX {
    public static final CallerContext A09 = CallerContext.A0A("AppointmentDetailBodyComponentSpec");
    public long A00;
    public long A01;
    public FbUserSession A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public TimeZone A07;
    public boolean A08;

    public 1Jx render(2Gk r22) {
        1Rt r11 = 2H1.A0U(Fv3.A0S(r22, 0), Fv6.A0x(r22));
        ArrayList arrayListA0z = 001.A0z();
        long j = this.A01;
        if (j > 0) {
            long j2 = this.A00;
            if (j2 > 0) {
                FbUserSession fbUserSession = this.A02;
                TimeZone timeZone = this.A07;
                csz.A0q(fbUserSession, 0);
                csz.A0g(timeZone);
                iD6 id6 = new iD6();
                id6.A02 = fbUserSession;
                id6.A01 = j;
                id6.A00 = j2;
                id6.A03 = timeZone;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(id6);
            }
        }
        String str = this.A06;
        if (str != null && str.length() != 0) {
            2RU r0 = 1Rq.A04(r22.A0D, 2132870111);
            r0.A2K(str);
            Fv3.A1S(r0, arrayListA0z);
        }
        if (this.A08) {
            arrayListA0z.add(new LHT((L78) AbstractC1610L7d.A06(L78.A00, Fv6.A0x(r22)), EnumC4112MCh.A02, 0Rv.A00, 1, false));
            FbUserSession fbUserSession2 = this.A02;
            String str2 = this.A04;
            String str3 = this.A05;
            String str4 = this.A03;
            csz.A0q(fbUserSession2, 0);
            iD5 id5 = new iD5();
            id5.A00 = fbUserSession2;
            id5.A02 = str2;
            id5.A03 = str3;
            id5.A01 = str4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(id5);
        }
        arrayListA0z.add(new LHT((L78) AbstractC1610L7d.A06(L78.A00, Fv6.A0x(r22)), EnumC4112MCh.A02, 0Rv.A00, 1, false));
        return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
