package X;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lt9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3443Lt9 extends 1NX {
    public final int A00;
    public final Fragment A01;
    public final C4688MZu A02;
    public final MBT A03;
    public final InterfaceC6707NSb A04;
    public final Function0 A05;
    public final Function0 A06;
    public final Function1 A07;
    public final boolean A08;
    public final boolean A09;

    public C3443Lt9(Fragment fragment, C4688MZu c4688MZu, MBT mbt, InterfaceC6707NSb interfaceC6707NSb, Function0 function0, Function0 function1, Function1 function2, int i, boolean z, boolean z2) {
        7Bs.A1O(interfaceC6707NSb, function2, c4688MZu);
        csz.A0k(mbt);
        this.A04 = interfaceC6707NSb;
        this.A07 = function2;
        this.A00 = i;
        this.A01 = fragment;
        this.A02 = c4688MZu;
        this.A08 = z;
        this.A03 = mbt;
        this.A06 = function0;
        this.A09 = z2;
        this.A05 = function1;
    }

    public 1Jx render(2Gk r11) {
        Function1 function1 = this.A07;
        int i = this.A00;
        Fragment fragment = this.A01;
        C4688MZu c4688MZu = this.A02;
        boolean z = this.A08;
        MBT mbt = this.A03;
        20X r3 = 1Rt.A02;
        boolean z2 = this.A09;
        Function0 function0 = this.A05;
        HqC.A1V(function1, fragment, c4688MZu);
        csz.A0k(mbt);
        C3690LxA c3690LxA = new C3690LxA();
        c3690LxA.A06 = function1;
        c3690LxA.A00 = i;
        c3690LxA.A01 = fragment;
        c3690LxA.A03 = c4688MZu;
        c3690LxA.A07 = z;
        c3690LxA.A04 = mbt;
        c3690LxA.A02 = r3;
        c3690LxA.A08 = z2;
        c3690LxA.A05 = function0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3690LxA;
    }
}
