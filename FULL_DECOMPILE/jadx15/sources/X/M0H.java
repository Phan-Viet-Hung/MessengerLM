package X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0H extends 4zs {
    public float A00;
    public int A01;
    public long A02;
    public FbUserSession A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function1 A0C;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx A03(1PS r15, int i, int i2) throws 0Up {
        csz.A0n(r15);
        int i3 = this.A01;
        FbUserSession fbUserSession = this.A03;
        Integer num = this.A04;
        csz.A0n(fbUserSession);
        csz.A0o(num);
        int iA01 = C5269Mkv.A01(num);
        String str = this.A05;
        Function1 function1 = this.A0C;
        Function0 function0 = this.A0B;
        String str2 = this.A06;
        float f = this.A00;
        long j = this.A02;
        String str3 = this.A07;
        Function0 function2 = this.A09;
        Function0 function3 = this.A08;
        Function0 function4 = this.A0A;
        4HX.A1R(str, function1, function0, str2);
        C3162Loc c3162Loc = new C3162Loc();
        c3162Loc.A03 = i3;
        c3162Loc.A02 = iA01;
        c3162Loc.A01 = i2;
        c3162Loc.A04 = i;
        c3162Loc.A06 = str;
        c3162Loc.A0D = function1;
        c3162Loc.A0C = function0;
        c3162Loc.A07 = str2;
        c3162Loc.A00 = f;
        c3162Loc.A05 = j;
        c3162Loc.A08 = str3;
        c3162Loc.A0A = function2;
        c3162Loc.A09 = function3;
        c3162Loc.A0B = function4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3162Loc;
    }

    public String A04() {
        return 0SF.A0b("AnimatedMetaAiTitleBarButton-", this.A05);
    }
}
