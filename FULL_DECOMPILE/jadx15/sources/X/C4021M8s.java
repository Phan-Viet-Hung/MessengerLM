package X;

import android.content.Context;
import androidx.lifecycle.ViewModelLazy;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M8s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4021M8s extends MmD {
    public 5Jf A00;
    public 5Jf A01;
    public 5Jf A02;
    public 5Jf A03;
    public boolean A04;
    public final 7HQ A05;
    public final C5079Mgc A06;
    public final C4801Mbs A07;
    public final ImagineMEmuParams A08;
    public final C5168Mi7 A09;
    public final String A0A;
    public final 0V3 A0B;
    public final 0V3 A0C;
    public final Function1 A0D;
    public final boolean A0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4021M8s(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineMEmuParams imagineMEmuParams, Function1 function1) {
        super(context, interfaceC6707NSb);
        csz.A0g(function1);
        this.A08 = imagineMEmuParams;
        this.A0D = function1;
        this.A0E = 1Y8.A0e();
        this.A05 = 1Y8.A0A("IMPLEMENTATION").A00;
        this.A0A = 1Y8.A0A("IMPLEMENTATION").A02;
        this.A07 = new C4801Mbs(interfaceC6707NSb, imagineMEmuParams);
        this.A0C = new ViewModelLazy(18k.A1D(M6U.class), C6563NMl.A03(this, 137), new C6570NMs(interfaceC6707NSb, this, 82), new FJo(6));
        this.A0B = 0Uz.A00(0Rv.A0C, new C6570NMs(interfaceC6707NSb, this, 81));
        MEJ mej = imagineMEmuParams.A0G ? MEJ.ForceDarkMode : MEJ.Default;
        this.A09 = new C5168Mi7(null, null, MUT.A00(context, MGY.A3K), null, CdsBottomSheetDimmingBehaviour.Default.A00, T0C.A00, mej, null, null, 0Rv.A0N, null, 48, true, false, true, false, false, true, false);
        this.A06 = new C5079Mgc(context, AbstractC1600L6t.A0k(this.A0B), C6613NOk.A04(this, 114));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static final void A00(C4021M8s c4021M8s) {
        AbstractC4951MeL abstractC4951MeL;
        Integer num;
        Integer num2;
        0V3 r2 = c4021M8s.A0C;
        Object value = AbstractC1600L6t.A0l(r2).A08().getValue();
        if (value instanceof C6148N3w) {
            abstractC4951MeL = M6Q.A00;
        } else {
            if (value instanceof C6143N3r) {
                num = c4021M8s.A08.A05;
                num2 = 0Rv.A0C;
            } else if (csz.areEqual(value, C6149N3x.A00)) {
                num = c4021M8s.A08.A05;
                num2 = 0Rv.A0j;
            } else {
                abstractC4951MeL = M6H.A00;
            }
            if (num == num2) {
                abstractC4951MeL = M6H.A00;
            } else {
                abstractC4951MeL = M6Q.A00;
            }
        }
        AbstractC1742LCp.A00(abstractC4951MeL, r2);
    }
}
