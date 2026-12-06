package X;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: renamed from: X.NBr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6342NBr implements Runnable {
    public static final String __redex_internal_original_name = "NewXMDSPhotoReviewFragment$onPreviewImageReady$$inlined$doOnPreDraw$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ ImageView A03;
    public final /* synthetic */ M2A A04;

    public RunnableC6342NBr(View view, View view2, View view3, ImageView imageView, M2A m2a) {
        this.A02 = view;
        this.A04 = m2a;
        this.A01 = view2;
        this.A00 = view3;
        this.A03 = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M2A.A01(this.A01, this.A00, this.A03, this.A04);
    }
}
