package X;

import android.content.Context;
import com.facebook.common.staggeredgrid.HorizontalStaggeredLayoutManager;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mwy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5875Mwy implements 4Hf {
    public static final C5875Mwy A00 = new C5875Mwy();

    /* JADX WARN: Type inference failed for: r3v0, types: [X.LEZ, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, java.lang.Object] */
    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        ?? lez = new LEZ(context, null);
        lez.A00 = 20L;
        lez.A1H(new HorizontalStaggeredLayoutManager(context, new C2462LcW(QJa.A00, context.getResources().getDimensionPixelSize(2132410372), context.getResources().getDimensionPixelSize(2132410368)), 2, false, true));
        lez.setClipChildren(false);
        lez.setClipToPadding(false);
        lez.A0x(0);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lez;
    }
}
