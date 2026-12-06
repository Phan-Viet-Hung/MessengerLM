package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHS extends AbstractC3495Ltz {
    public static final CallerContext A04 = CallerContext.A0A("FDSContextMenuActionRowComponent");
    public final int A00;
    public final int A01;
    public final C2463LcX A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHS(C2463LcX c2463LcX, int i, int i2, boolean z) {
        super("FDSContextMenuActionRowComponent");
        csz.A0n(c2463LcX);
        this.A02 = c2463LcX;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0061  */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r29, MM5 mm5) {
        boolean z;
        ady adyVar = null;
        boolean zA1U = 18m.A1U(r29, mm5);
        1PS r9 = r29.A0D;
        4MF r0 = 4MF.A01(r9);
        C2463LcX c2463LcX = this.A02;
        ady adyVar2 = c2463LcX.A00;
        boolean z2 = false;
        if (adyVar2 != null) {
            z2 = true;
            adyVar = adyVar2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        69D r7 = 69D.A10;
        long jA0G = AbstractC1602L6v.A0G(r0, r7);
        r29.A09(1108198460, zA1U ? 1 : 0);
        try {
            long jA09 = AbstractC5343Mmn.A09(4sq.A01(r9), 5vf.A0N, r29);
            20X r10 = Fv3.A0R(r29);
            1Rt r13 = Fv7.A0b(20Y.A0S(Fv6.A0O(2H1.A0C(r10, jA09), jA0G), (String) null), new NOO(this, r29, zA1U ? 1 : 0));
            2JS r18 = 2JS.A04;
            2JR r19 = 2JR.A06;
            ArrayList arrayListA0z = 001.A0z();
            if (z2) {
                if (this.A03) {
                    z = adyVar == ady.A5r;
                }
                ady adyVar3 = adyVar;
                arrayListA0z.add(new C1834LHb(adyVar3, EnumC4248MHx.SIZE_24, EnumC4250MHz.OUTLINE, 1js.A1e, (L78) AbstractC1610L7d.A09(L78.A00, AbstractC1603L6w.A0W(r0, r7)), MCA.ON_SURFACE, z));
            }
            String str = c2463LcX.A01;
            arrayListA0z.add(new FDSText(1js.A1h, (L78) L78.A03(L78.A00, Float.valueOf(1.0f), null).A0K(), 5Hc.A0H, null, null, str));
            return new 2IP(2H1.A0U(r10, AbstractC1603L6w.A0W(r0, 69D.A1R)), (1S9) null, (1S9) null, (2JS) null, 2JS.A0C, (2JR) null, (5tT) null, (String) null, 18l.A0w(C5208Mjk.A00(new C5087Mgl(str, C6610NOh.A03(this, 90)), new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z, zA1U), r29, AbstractC1602L6v.A0F(r0, 4MH.A0V))), zA1U);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
