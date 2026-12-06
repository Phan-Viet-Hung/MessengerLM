package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import com.meta.metaai.aistudio.immersivethread.view.StackedImageView;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mwc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5853Mwc implements 4Hf {
    public final /* synthetic */ C3688Lx8 A00;

    public C5853Mwc(C3688Lx8 c3688Lx8) {
        this.A00 = c3688Lx8;
    }

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        LC8 lc8 = new LC8(context, null, 0);
        lc8.A03 = C5244MkU.A00(context);
        lc8.A0C = L82.A01(108);
        lc8.A0A = C6567NMp.A08(113);
        lc8.A0E = NPT.A01(28);
        lc8.A09 = C6567NMp.A08(112);
        lc8.A0D = L82.A01(109);
        lc8.A0B = L82.A01(107);
        lc8.A00 = 001.A07();
        LayoutInflater.from(context).inflate(2132804258, (ViewGroup) lc8, true);
        StackedImageView stackedImageView = (StackedImageView) lc8.requireViewById(2131431899);
        Iterator it = stackedImageView.A01.A02.iterator();
        while (it.hasNext()) {
            ((NetworkImageView) it.next()).A04 = true;
        }
        stackedImageView.A02.A04 = true;
        lc8.A06 = stackedImageView;
        lc8.A01 = (FrameLayout) lc8.requireViewById(2131432559);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3688Lx8 c3688Lx8 = this.A00;
        Function1 function1 = c3688Lx8.A06;
        csz.A0q(function1, 0);
        lc8.A0C = function1;
        Function0 function0 = c3688Lx8.A05;
        csz.A0q(function0, 0);
        lc8.A0A = function0;
        return lc8;
    }
}
