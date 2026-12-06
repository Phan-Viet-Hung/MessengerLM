package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M8e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4007M8e extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "EditLauncherFragment";
    public C5236MkG A00;
    public ImagineGeneratedMedia A01;
    public C4659MYh A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public final String A07 = __redex_internal_original_name;
    public final 0V3 A0E = C6558NMg.A01(this, 2);
    public final 0V3 A0G = C6558NMg.A01(this, 6);
    public final 0V3 A0C = C6556NMe.A01(this, 169);
    public final 0V3 A09 = C6556NMe.A01(this, 164);
    public final 0V3 A08 = C6556NMe.A01(this, 163);
    public final 0V3 A0A = C6556NMe.A01(this, 165);
    public final C5081Mge A06 = new C5081Mge(LifecycleOwnerKt.getLifecycleScope(this));
    public final 0V3 A0B = C6556NMe.A01(this, 167);
    public final 0V3 A0D = C6558NMg.A01(this, 0);
    public final 0V3 A0F = C6558NMg.A01(this, 4);

    public static final C4007M8e A01(Fragment fragment) {
        C4007M8e c4007M8e;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C4007M8e) || (c4007M8e = (C4007M8e) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be EditLauncherFragment");
        }
        return c4007M8e;
    }

    public static final C4838McU A02(C4007M8e c4007M8e) {
        int i;
        Context contextRequireContext = c4007M8e.requireContext();
        0V3 r2 = c4007M8e.A0C;
        if (AbstractC1600L6t.A0m(r2).A02 == EnumC4100MBu.APPLY) {
            i = 2132029363;
        } else if (AbstractC1600L6t.A0m(r2).A02 == EnumC4100MBu.SEND) {
            i = 2132029386;
        } else if (AbstractC1600L6t.A0m(r2).A02 == EnumC4100MBu.DONE) {
            i = 2132029374;
        } else {
            if (AbstractC1600L6t.A0m(r2).A02 != EnumC4100MBu.NEXT) {
                throw 001.A0O("Unexpected action button");
            }
            i = 2132029380;
        }
        String string = contextRequireContext.getString(i);
        Integer num = 0Rv.A01;
        L7H l7hA02 = L7H.A02(c4007M8e, 101);
        return new C4838McU(null, MGY.A2b, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, string, num, string, l7hA02, true);
    }

    public static final void A03(C4007M8e c4007M8e, Function1 function1) {
        View view = ((Fragment) c4007M8e).mView;
        if (view != null) {
            new MZE().A00(null, view, function1);
        }
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        int iA02 = 05s.A02(-1633498489);
        super.onDestroy();
        C5236MkG c5236MkG = this.A00;
        if (c5236MkG != null) {
            c5236MkG.A03(getContext());
            this.A00 = null;
        }
        05s.A08(-890484904, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A0E.getValue();
        if (this.A00 == null) {
            C5236MkG c5236MkGA00 = C5236MkG.A00(this, 24);
            this.A00 = c5236MkGA00;
            c5236MkGA00.A02(getContext());
        }
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            this.A02 = new C4659MYh(c6024MzYA0J);
            NIE.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 65);
        }
        AbstractC5296Mlq.A04(this, C3998M7v.class);
        A0N(AbstractC1600L6t.A0p(this.A0A));
        NIE.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 64);
    }
}
