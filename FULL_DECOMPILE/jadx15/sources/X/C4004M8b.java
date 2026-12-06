package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.M8b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4004M8b extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "AiStudioHomeLauncherFragment";
    public NTQ A00;
    public final 0V3 A03 = C1618L7l.A03(this, 34);
    public final 0V3 A01 = C1618L7l.A03(this, 32);
    public final 0V3 A02 = C1618L7l.A03(this, 33);
    public final 0V3 A04 = C1618L7l.A03(this, 35);

    public static final C4004M8b A01(Fragment fragment) {
        C4004M8b c4004M8b;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C4004M8b) || (c4004M8b = (C4004M8b) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be AiStudioHomeLauncherFragment");
        }
        return c4004M8b;
    }

    @Override // X.AbstractC3907M3x
    public void A0O(Function0 function0) {
        NTQ ntq = this.A00;
        if (ntq != null) {
            ntq.AXk();
        } else {
            super.A0O(function0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) throws 0Up {
        Class cls;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        int iOrdinal = ((AiStudioHomeParams) this.A03.getValue()).A04.ordinal();
        if (iOrdinal == 0 || iOrdinal == 2 || iOrdinal == 3) {
            cls = M8B.class;
        } else {
            if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            cls = M88.class;
        }
        AbstractC5296Mlq.A04(this, cls);
    }
}
