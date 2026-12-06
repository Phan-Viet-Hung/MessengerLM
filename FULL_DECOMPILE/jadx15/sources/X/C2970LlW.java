package X;

import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2970LlW extends 1NX {
    public DeterministicThreadAIViewModel A00;
    public Function0 A01;
    public Function1 A02;
    public Function1 A03;
    public fum A04;

    public 1Jx render(2Gk r14) {
        Object obj;
        csz.A0q(r14, 0);
        r14.A09(404354855, 0);
        try {
            DeterministicThreadAIViewModel deterministicThreadAIViewModel = this.A00;
            if (AbstractC1603L6w.A1b(r14, deterministicThreadAIViewModel.A0B)) {
                C6563NMl c6563NMlA03 = C6563NMl.A03(this, 72);
                C2715LhP c2715LhP = new C2715LhP();
                c2715LhP.A00 = 100.0f;
                c2715LhP.A01 = c6563NMlA03;
                obj = c2715LhP;
            } else {
                InterfaceC6707NSb interfaceC6707NSb = deterministicThreadAIViewModel.A02;
                Function1 function1 = this.A03;
                Function1 function2 = this.A02;
                fum fumVar = this.A04;
                long j = C3523LuS.A05;
                csz.A0o(interfaceC6707NSb);
                csz.A0f(function1);
                C3523LuS c3523LuS = new C3523LuS();
                c3523LuS.A01 = deterministicThreadAIViewModel;
                c3523LuS.A00 = interfaceC6707NSb;
                c3523LuS.A03 = function1;
                c3523LuS.A02 = function2;
                c3523LuS.A04 = fumVar;
                obj = c3523LuS;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new 2IP(2QR.A01(Fv3.A0T(), C6612NOj.A03(this, 53)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(obj), false);
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
