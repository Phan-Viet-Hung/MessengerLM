package X;

import android.view.View;
import com.facebook.rendercore.text.RCTextView;

/* JADX INFO: renamed from: X.NBk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6335NBk implements Runnable {
    public static final String __redex_internal_original_name = "TextStreamingComponentV2$render$style$1$3";
    public final /* synthetic */ 2np A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ C3128Lo4 A02;
    public final /* synthetic */ Object A03;

    public RunnableC6335NBk(2np r1, 2Vu r2, C3128Lo4 c3128Lo4, Object obj) {
        this.A00 = r1;
        this.A02 = c3128Lo4;
        this.A01 = r2;
        this.A03 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A02();
        this.A01.A05(C6612NOj.A03(this.A02, 155));
        Object obj = this.A03;
        if (obj instanceof RCTextView) {
            ((View) obj).requestLayout();
        }
    }
}
