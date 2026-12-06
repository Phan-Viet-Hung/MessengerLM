package X;

import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Llj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2983Llj extends 1NX {
    public WriteWithAICreationViewModel A00;
    public Function0 A01;
    public Function0 A02;
    public fum A03;
    public boolean A04;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        r29.A09(-1465068482, 0);
        try {
            WriteWithAICreationViewModel writeWithAICreationViewModel = this.A00;
            C5163Mi2 c5163Mi2 = (C5163Mi2) 4a9.A01(r29, writeWithAICreationViewModel.A0D);
            r29.A07();
            if (c5163Mi2.A08) {
                return AbstractC1600L6t.A0P();
            }
            1PS r1 = r29.A0D;
            Object objA0L = r1.A0L(7HR.class);
            if (objA0L == null) {
                throw 001.A0P();
            }
            1Rt r4 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r18 = 2QL.A0Q(r4, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            boolean z = this.A04;
            AbstractC4348MLt abstractC4348MLt = c5163Mi2.A01;
            if (abstractC4348MLt.A00() && (abstractC4348MLt instanceof MAE) && ((MAE) abstractC4348MLt).A05) {
                r4 = 4HX.A0L(r4, (int) (((double) 7Bs.A0D(r1.A0B).heightPixels) * 0.4d));
            }
            1Rt r14 = 2H1.A0U(2QL.A0Q(r4, (1S9) null, fA0d, fA0d, (Float) null), Fv5.A0l());
            NPS nps = new NPS(this, 32);
            C6609NOg c6609NOgA01 = C6609NOg.A01(this, 74);
            NPS nps2 = new NPS(this, 33);
            L95 l95 = new L95(34, objA0L, r29, this);
            C6568NMq c6568NMqA01 = C6568NMq.A01(c5163Mi2, this, 94);
            NMD nmdA00 = NMD.A00(this, 47);
            C3112Lno c3112Lno = new C3112Lno();
            c3112Lno.A01 = c5163Mi2;
            c3112Lno.A07 = nps;
            c3112Lno.A04 = c6609NOgA01;
            c3112Lno.A06 = nps2;
            c3112Lno.A05 = l95;
            c3112Lno.A03 = c6568NMqA01;
            c3112Lno.A02 = nmdA00;
            c3112Lno.A08 = z;
            c3112Lno.A00 = r14;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3112Lno);
            NMD nmdA01 = NMD.A00(this, 48);
            C6609NOg c6609NOgA02 = C6609NOg.A01(this, 75);
            C6609NOg c6609NOgA03 = C6609NOg.A01(this, 76);
            C6609NOg c6609NOgA04 = C6609NOg.A01(this, 73);
            NPZ npz = new NPZ(this, 21);
            1Rt r15 = 2QL.A0Q(r4, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            boolean z2 = writeWithAICreationViewModel.A0E;
            boolean z3 = writeWithAICreationViewModel.A0F;
            boolean z4 = writeWithAICreationViewModel.A0I;
            C3455LtL c3455LtL = new C3455LtL();
            c3455LtL.A01 = c5163Mi2;
            c3455LtL.A02 = nmdA01;
            c3455LtL.A04 = c6609NOgA02;
            c3455LtL.A05 = c6609NOgA03;
            c3455LtL.A03 = c6609NOgA04;
            c3455LtL.A06 = npz;
            c3455LtL.A09 = z;
            c3455LtL.A00 = r15;
            c3455LtL.A07 = z2;
            c3455LtL.A08 = z3;
            c3455LtL.A0A = z4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3455LtL);
            return new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
