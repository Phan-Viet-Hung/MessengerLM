package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3478Lti extends 1NX {
    public long A00;
    public long A01;
    public 1Jx A02;
    public 1Rt A03;
    public InterfaceC6693NRn A04;
    public String A05;
    public String A06;
    public Function0 A07;
    public Function1 A08;
    public Function1 A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public /* synthetic */ C3478Lti(1Jx r18, 1Rt r19, String str, String str2, Function0 function0, Function1 function1, Function1 function2, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) {
        1Jx r14 = r18;
        Function0 function3 = function0;
        Function1 function4 = function1;
        Function1 function5 = function2;
        long j3 = j;
        boolean z5 = z;
        boolean z6 = z2;
        long jA0J = j2;
        InterfaceC6693NRn interfaceC6693NRn = str != null ? C6221N6z.A00 : C6220N6y.A00;
        z5 = (i & 8) != 0 ? true : z5;
        j3 = (i & 16) != 0 ? 0L : j3;
        z6 = (i & 32) != 0 ? true : z6;
        function3 = (i & 64) != 0 ? null : function3;
        jA0J = (i & 128) != 0 ? 2J6.A0J() : jA0J;
        r14 = (i & 256) != 0 ? null : r14;
        boolean zA1P = Dhg.A1P(i & 1024, z3);
        function4 = (i & 2048) != 0 ? null : function4;
        boolean zA1P2 = Dhg.A1P(i & 4096, z4);
        function5 = (i & 8192) != 0 ? null : function5;
        csz.A0m(r19);
        this.A05 = str;
        this.A06 = str2;
        this.A04 = interfaceC6693NRn;
        this.A0B = z5;
        this.A01 = j3;
        this.A0A = z6;
        this.A07 = function3;
        this.A00 = jA0J;
        this.A02 = r14;
        this.A03 = r19;
        this.A0D = zA1P;
        this.A09 = function4;
        this.A0C = zA1P2;
        this.A08 = function5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r7) {
        csz.A0n(r7);
        return new C3322LrC(this.A03, null, C6568NMq.A01(r7, this, 54), this.A00);
    }
}
