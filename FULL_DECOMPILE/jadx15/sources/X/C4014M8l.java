package X;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M8l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4014M8l extends AbstractC3907M3x implements NTX {
    public static final String __redex_internal_original_name = "WriteWithAIFragment";
    public C4667MYp A00;
    public LDQ A01;
    public LDZ A02;
    public C5231MkA A03;
    public C5324MmT A04;
    public WriteWithAICreationViewModel A05;
    public final 7HQ A06 = 1Y8.A0A("IMPLEMENTATION").A00;
    public final boolean A08 = 1Y8.A0A("IMPLEMENTATION").A03;
    public final 0V3 A07 = 0Uz.A00(0Rv.A0C, NMD.A00(this, 39));

    public static final C4014M8l A01(Fragment fragment) {
        C4014M8l c4014M8l;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C4014M8l) || (c4014M8l = (C4014M8l) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be WriteWithAIFragment");
        }
        return c4014M8l;
    }

    public static C4846Mcd A02(AbstractC1735LCe abstractC1735LCe) {
        return ((N0L) abstractC1735LCe.A0D()).A00.A01;
    }

    public static final void A03(C4014M8l c4014M8l) {
        WriteWithAICreationViewModel writeWithAICreationViewModel = c4014M8l.A05;
        if (writeWithAICreationViewModel != null) {
            writeWithAICreationViewModel.A0A();
            WriteWithAICreationViewModel writeWithAICreationViewModel2 = c4014M8l.A05;
            if (writeWithAICreationViewModel2 != null) {
                c4014M8l.A0N((C5341Mml) writeWithAICreationViewModel2.A0C.getValue());
                C5231MkA c5231MkA = c4014M8l.A03;
                if (c5231MkA != null) {
                    c5231MkA.A02();
                    C5324MmT c5324MmT = c4014M8l.A04;
                    if (c5324MmT != null) {
                        c5324MmT.A07();
                        WriteWithAICreationViewModel writeWithAICreationViewModel3 = c4014M8l.A05;
                        if (writeWithAICreationViewModel3 != null) {
                            writeWithAICreationViewModel3.A0C(AbstractC4963MeX.A01(A02(c4014M8l).A02), A02(c4014M8l).A02.A00);
                            WriteWithAICreationViewModel writeWithAICreationViewModel4 = c4014M8l.A05;
                            if (writeWithAICreationViewModel4 != null) {
                                writeWithAICreationViewModel4.A09();
                                return;
                            }
                            AbstractC1600L6t.A1B();
                        } else {
                            AbstractC1600L6t.A1B();
                        }
                    } else {
                        csz.A0x("writeWithAIperfLogger");
                    }
                } else {
                    csz.A0x("writeWithAILogger");
                }
            } else {
                AbstractC1600L6t.A1B();
            }
        } else {
            AbstractC1600L6t.A1B();
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final LDQ A0Q() throws 0S4 {
        LDQ ldq = this.A01;
        if (ldq != null) {
            return ldq;
        }
        csz.A0x("feedbackViewModel");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final String A0R() throws 0S4 {
        MAE mae;
        String str;
        WriteWithAICreationViewModel writeWithAICreationViewModel = this.A05;
        if (writeWithAICreationViewModel != null) {
            AbstractC4348MLt abstractC4348MLt = ((C5163Mi2) writeWithAICreationViewModel.A0D.getValue()).A01;
            return (!(abstractC4348MLt instanceof MAE) || (mae = (MAE) abstractC4348MLt) == null || (str = mae.A00) == null) ? "" : str;
        }
        AbstractC1600L6t.A1B();
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final String A0S() throws 0S4 {
        MAE mae;
        String str;
        WriteWithAICreationViewModel writeWithAICreationViewModel = this.A05;
        if (writeWithAICreationViewModel != null) {
            AbstractC4348MLt abstractC4348MLt = ((C5163Mi2) writeWithAICreationViewModel.A0D.getValue()).A01;
            return (!(abstractC4348MLt instanceof MAE) || (mae = (MAE) abstractC4348MLt) == null || (str = mae.A01) == null) ? "" : str;
        }
        AbstractC1600L6t.A1B();
        throw 0S4.createAndThrow();
    }

    @Override // X.NTX
    public void EOM() {
        A0Q().A07(A0R(), A0S());
    }

    @Override // X.NTX
    public void ETw() {
        A0Q().A04();
    }

    @Override // X.NTX
    public void ETz() {
        LDQ.A01(A0Q(), A0R(), A0S(), null);
    }

    @Override // X.NTX
    public void ElR() {
        ((C5088Mgn) this.A07.getValue()).A02("https://www.facebook.com/privacy/genai");
    }

    @Override // X.NTX
    public void Erd(MCP mcp) {
        csz.A0n(mcp);
        A0Q().A05(mcp, A0R(), A0R(), null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC1735LCe
    public void onDestroy() throws 0S4 {
        int iA02 = 05s.A02(1120174442);
        C5231MkA c5231MkA = this.A03;
        if (c5231MkA == null) {
            csz.A0x("writeWithAILogger");
            throw 0S4.createAndThrow();
        }
        InterfaceC6738NTg interfaceC6738NTg = c5231MkA.A03;
        C4846Mcd c4846Mcd = c5231MkA.A05;
        interfaceC6738NTg.EBV(EnumC4237MHm.WRITE, AbstractC4963MeX.A00(c4846Mcd.A05), c4846Mcd.A0B);
        super.onDestroy();
        05s.A08(-443621553, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        EnumC4132MDb enumC4132MDb;
        boolean z = false;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        this.A04 = new C5324MmT(A02(this));
        String str = null;
        this.A03 = new C5231MkA(A0F(), A02(this));
        Integer num = 0Rv.A00;
        MetaAILoggingParams metaAILoggingParams = A02(this).A01;
        Integer num2 = A02(this).A05;
        csz.A0q(num2, 0);
        C3988M7l c3988M7l = new C3988M7l();
        c3988M7l.A00 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = new C4667MYp(null, c3988M7l, metaAILoggingParams, null, num, "", "", A02(this).A0B);
        WriteWithAICreationViewModel writeWithAICreationViewModel = (WriteWithAICreationViewModel) new ViewModelProvider(this, new C5517MrA(AbstractC1602L6v.A0K(this), ((N0L) A0D()).A00.A00, A02(this))).get(WriteWithAICreationViewModel.class);
        csz.A0q(writeWithAICreationViewModel, 0);
        this.A05 = writeWithAICreationViewModel;
        C5088Mgn c5088Mgn = (C5088Mgn) this.A07.getValue();
        C4667MYp c4667MYp = this.A00;
        if (c4667MYp == null) {
            csz.A0x("feedbackParams");
            throw 0S4.createAndThrow();
        }
        LDQ ldqA01 = c5088Mgn.A01(this, c4667MYp, this.A08);
        csz.A0q(ldqA01, 0);
        this.A01 = ldqA01;
        Application applicationA0K = AbstractC1602L6v.A0K(this);
        InterfaceC6707NSb interfaceC6707NSb = ((N0L) A0D()).A00.A00;
        WriteWithAICreationViewModel writeWithAICreationViewModel2 = this.A05;
        if (writeWithAICreationViewModel2 == null) {
            AbstractC1600L6t.A1B();
            throw 0S4.createAndThrow();
        }
        C4846Mcd c4846Mcd = writeWithAICreationViewModel2.A06;
        if (c4846Mcd.A0G) {
            enumC4132MDb = EnumC4132MDb.WRITE_WITH_AI_MMLLM;
        } else {
            enumC4132MDb = c4846Mcd.A0F ? EnumC4132MDb.WRITE_WITH_AI_E2EE : EnumC4132MDb.WRITE_WITH_AI;
        }
        String strA01 = AbstractC4964MeY.A01(A02(this).A05);
        String str2 = A02(this).A0B;
        MetaAILoggingParams metaAILoggingParams2 = A02(this).A01;
        7HQ r8 = this.A06;
        C3916M4g c3916M4g = C3916M4g.A00;
        boolean z2 = A02(this).A0G;
        Integer num3 = A02(this).A04.A00;
        A02(this);
        LDZ ldz = (LDZ) new ViewModelProvider(this, new C5519MrC(applicationA0K, interfaceC6707NSb, r8, metaAILoggingParams2, enumC4132MDb, num3, strA01, str2, str, 30720, z2, z, z)).get(LDZ.class);
        csz.A0q(ldz, 0);
        this.A02 = ldz;
        AbstractC5296Mlq.A04(this, M84.class);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        NHT nht = new NHT(this, null, 11);
        1Eu r5 = 1Eu.A00;
        1G9.A03(num, r5, nht, lifecycleScope);
        1G9.A03(num, r5, new NHT(this, null, 13), LifecycleOwnerKt.getLifecycleScope(this));
        1G9.A03(num, r5, new NHT(this, null, 15), LifecycleOwnerKt.getLifecycleScope(this));
        1G9.A03(num, r5, new NHT(this, null, 17), LifecycleOwnerKt.getLifecycleScope(this));
        LDZ ldz2 = this.A02;
        if (ldz2 != null) {
            ldz2.A0H();
        } else {
            csz.A0x("nuxViewModel");
            throw 0S4.createAndThrow();
        }
    }
}
