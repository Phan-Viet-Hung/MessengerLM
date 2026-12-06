package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1806LFy extends edy {
    public Function0 A00;
    public final emx A01;
    public final 1Jx A02;
    public static final long A04 = 2J6.A0G();
    public static final long A08 = 2J6.A0D();
    public static final long A06 = 2J6.A0I();
    public static final long A07 = 2J6.A04();
    public static final long A05 = 2J6.A09();
    public static final long A03 = 2J6.A03();

    public C1806LFy(EnumC4215MGl enumC4215MGl, emx emxVar) {
        this.A01 = emxVar;
        C2652LgO c2652LgO = new C2652LgO();
        c2652LgO.A01 = emxVar;
        c2652LgO.A00 = enumC4215MGl;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c2652LgO;
    }

    public dwS A05() {
        return dwS.A09;
    }

    public 1Jx A06() {
        return this.A02;
    }

    public Integer A07() {
        return 0Rv.A0A;
    }

    public void A0B(Integer num) {
        Function0 function0 = this.A00;
        if (function0 != null) {
            function0.invoke();
        }
        A09();
    }

    public boolean A0C() {
        return false;
    }

    public boolean A0D() {
        return true;
    }
}
