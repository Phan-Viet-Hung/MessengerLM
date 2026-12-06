package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lx8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3688Lx8 extends 579 {
    public final 1Rt A00;
    public final C5158Mhx A01;
    public final Function0 A02;
    public final Function0 A03;
    public final Function0 A04;
    public final Function0 A05;
    public final Function1 A06;

    public /* synthetic */ C3688Lx8(1Rt r3, C5158Mhx c5158Mhx, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i) {
        r3 = (i & 1) != 0 ? null : r3;
        C6607NOe c6607NOeA02 = C6607NOe.A02(47);
        function0 = (i & 8) != 0 ? C1655L8w.A01(33) : function0;
        function1 = (i & 16) != 0 ? C1655L8w.A01(34) : function1;
        function2 = (i & 32) != 0 ? C1655L8w.A01(35) : function2;
        function3 = (i & 64) != 0 ? C1655L8w.A01(36) : function3;
        csz.A0o(c5158Mhx);
        csz.A0g(function0);
        4HX.A1N(function1, function2, function3);
        this.A00 = r3;
        this.A01 = c5158Mhx;
        this.A06 = c6607NOeA02;
        this.A05 = function0;
        this.A04 = function1;
        this.A03 = function2;
        this.A02 = function3;
    }

    public 2L5 A08(2Ks r4) {
        csz.A0q(r4, 0);
        return AbstractC1600L6t.A0Q(this.A00, C5960MyL.A00, AbstractC1602L6v.A0o(r4, AbstractC1603L6w.A0a(new C5853Mwc(this), false), C6612NOj.A03(this, 167)));
    }
}
