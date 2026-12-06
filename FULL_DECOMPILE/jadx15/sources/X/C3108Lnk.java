package X;

import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lnk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3108Lnk extends 1NX {
    public int A00;
    public 1Rt A01;
    public C4731Maj A02;
    public C1739LCk A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public fum A07;
    public Yod A08;

    public 1Jx render(2Gk r11) {
        C1739LCk c1739LCk = this.A03;
        Yod yod = this.A08;
        int i = this.A00;
        Function1 function1 = this.A05;
        fum fumVar = this.A07;
        Function1 function2 = this.A06;
        Function1 function3 = this.A04;
        1Rt r2 = this.A01;
        C4731Maj c4731Maj = this.A02;
        18m.A1B(c1739LCk, yod, function1);
        4HX.A1R(fumVar, function2, function3, r2);
        csz.A0l(c4731Maj);
        C3109Lnl c3109Lnl = new C3109Lnl();
        c3109Lnl.A03 = c1739LCk;
        c3109Lnl.A08 = yod;
        c3109Lnl.A00 = i;
        c3109Lnl.A05 = function1;
        c3109Lnl.A07 = fumVar;
        c3109Lnl.A06 = function2;
        c3109Lnl.A04 = function3;
        c3109Lnl.A01 = r2;
        c3109Lnl.A02 = c4731Maj;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3109Lnl;
    }
}
