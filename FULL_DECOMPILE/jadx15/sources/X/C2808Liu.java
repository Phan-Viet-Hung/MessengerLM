package X;

import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Liu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2808Liu extends 1NX {
    public DeterministicThreadAIAskMetaAiViewModel A00;
    public Function0 A01;
    public Function1 A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    public 1Jx render(2Gk r15) throws 0Up {
        GX7 gx7;
        csz.A0q(r15, 0);
        int iA06 = AbstractC5346Mmq.A06(r15, MGY.A3K, null);
        r15.A09(-531705541, 0);
        try {
            DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = this.A00;
            C4754Mb6 c4754Mb6 = (C4754Mb6) 4a9.A01(r15, deterministicThreadAIAskMetaAiViewModel.A07);
            r15.A07();
            MJ2 mj2 = c4754Mb6.A00;
            if (mj2 instanceof M76) {
                csz.A0t(mj2, "null cannot be cast to non-null type com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAskMetaAiUIState.Processing");
                String str = ((M76) mj2).A00;
                if (str.length() > 0) {
                    String str2 = c4754Mb6.A01;
                    if (str.equals(str2)) {
                        String str3 = c4754Mb6.A01;
                        csz.A0q(str3, 0);
                        gx7 = new C2639LgB();
                        gx7.A00 = str3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        if (!deterministicThreadAIAskMetaAiViewModel.A09) {
                            C5278Ml5.A00(deterministicThreadAIAskMetaAiViewModel.A02, "first_token_rendered");
                            deterministicThreadAIAskMetaAiViewModel.A09 = true;
                        }
                        gx7 = new GX7(deterministicThreadAIAskMetaAiViewModel.A01, str2, str, C6564NMm.A05(88), this.A02);
                    }
                } else {
                    String str4 = c4754Mb6.A01;
                    csz.A0q(str4, 0);
                    gx7 = new C2639LgB();
                    gx7.A00 = str4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } else if (mj2 instanceof M78) {
                C6564NMm c6564NMmA05 = C6564NMm.A05(89);
                gx7 = new C2715LhP();
                gx7.A00 = 100.0f;
                gx7.A01 = c6564NMmA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                if (!(mj2 instanceof M77)) {
                    throw 18k.A1A();
                }
                if (!deterministicThreadAIAskMetaAiViewModel.A09) {
                    C5278Ml5.A00(deterministicThreadAIAskMetaAiViewModel.A02, "first_token_rendered");
                    deterministicThreadAIAskMetaAiViewModel.A09 = true;
                }
                csz.A0t(mj2, "null cannot be cast to non-null type com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAskMetaAiUIState.Success");
                M77 m77 = (M77) mj2;
                gx7 = new GX7(deterministicThreadAIAskMetaAiViewModel.A01, m77.A00, m77.A01, C6563NMl.A03(this, 66), this.A02);
            }
            return new 2IP(2QR.A01(20Y.A0G(Fv3.A0T(), iA06), C6612NOj.A03(this, 45)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(gx7), false);
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
