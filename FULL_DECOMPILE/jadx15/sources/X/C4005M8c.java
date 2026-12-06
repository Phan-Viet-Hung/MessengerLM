package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M8c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4005M8c extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "MEmuLauncherFragment";
    public Function1 A00;
    public boolean A01;
    public final 0V3 A08;
    public final 0V3 A0B;
    public final 0V3 A04 = C6558NMg.A01(this, 45);
    public final 0V3 A0A = C6558NMg.A01(this, 51);
    public final 0V3 A07 = C6558NMg.A01(this, 48);
    public final 0V3 A03 = MU0.A00(C6564NMm.A05(27));
    public final 0V3 A09 = C6558NMg.A01(this, 50);
    public final 0V3 A02 = C6558NMg.A01(this, 44);
    public final 0V3 A05 = C6558NMg.A01(this, 46);
    public final 0V3 A06 = C6558NMg.A01(this, 47);

    public C4005M8c() {
        C6558NMg c6558NMgA02 = C6558NMg.A02(this, 55);
        0V3 r3 = 0Uz.A00(0Rv.A0C, C6558NMg.A02(C6558NMg.A02(this, 52), 53));
        this.A0B = AbstractC1602L6v.A0R(r3, C6558NMg.A02(r3, 54), c6558NMgA02, 18k.A1D(AbstractC1742LCp.class), 4);
        this.A08 = C6558NMg.A01(this, 49);
    }

    public static final void A01(C4005M8c c4005M8c) {
        if (!AbstractC1603L6w.A0f(c4005M8c.A0A).A0H) {
            c4005M8c.A0O(null);
        } else {
            c4005M8c.A0N(AbstractC1600L6t.A0p(((AbstractC3907M3x) c4005M8c).A02));
            c4005M8c.A0P(L82.A01(162));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC1735LCe
    public void onDestroy() throws 0S4 {
        Function1 function1;
        int iA02 = 05s.A02(2017156139);
        super.onDestroy();
        if (!this.A01 && (function1 = this.A00) != null) {
            AbstractC1601L6u.A1X(function1, AbstractC4532MTj.A00(null));
        }
        0V3 r4 = this.A0B;
        AbstractC1600L6t.A0l(r4).A09();
        AbstractC1742LCp abstractC1742LCpA0l = AbstractC1600L6t.A0l(r4);
        EnumC4235MHk enumC4235MHk = abstractC1742LCpA0l instanceof M6U ? ((M6U) abstractC1742LCpA0l).A02 : ((M6T) abstractC1742LCpA0l).A02;
        if (enumC4235MHk != null) {
            Mm8 mm8A0k = AbstractC1600L6t.A0k(this.A07);
            AbstractC1742LCp abstractC1742LCpA0l2 = AbstractC1600L6t.A0l(r4);
            mm8A0k.A06(enumC4235MHk, abstractC1742LCpA0l2 instanceof M6U ? ((M6U) abstractC1742LCpA0l2).A0a : ((M6T) abstractC1742LCpA0l2).A0O);
        }
        this.A01 = false;
        05s.A08(-205762800, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        0V3 r2 = this.A0A;
        if (AbstractC1603L6w.A0f(r2).A05 != 0Rv.A0C) {
            Mm8.A02(EnumC4244MHt.A0v, AbstractC1600L6t.A0k(this.A07));
        }
        AbstractC1600L6t.A0l(this.A0B).A0E(AbstractC1603L6w.A0f(r2));
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        3CK r0 = 1GE.A00;
        4Di r3 = 1vc.A00;
        NIE.A06(this, null, r3, lifecycleScope, 73);
        NIE.A06(this, null, r3, LifecycleOwnerKt.getLifecycleScope(this), 74);
        NIE.A06(this, null, r3, LifecycleOwnerKt.getLifecycleScope(this), 75);
    }
}
