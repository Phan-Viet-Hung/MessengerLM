package X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.common.callercontext.ContextChain;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.NBl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6336NBl implements Runnable {
    public static final String __redex_internal_original_name = "VitoViewImpl2$show$1";
    public final /* synthetic */ AHY A00;
    public final /* synthetic */ 8fR A01;
    public final /* synthetic */ InterfaceC6733NTb A02;
    public final /* synthetic */ Object A03;
    public final /* synthetic */ WeakReference A04;

    public RunnableC6336NBl(AHY ahy, 8fR r2, InterfaceC6733NTb interfaceC6733NTb, Object obj, WeakReference weakReference) {
        this.A04 = weakReference;
        this.A00 = ahy;
        this.A01 = r2;
        this.A03 = obj;
        this.A02 = interfaceC6733NTb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = (View) this.A04.get();
        if (view != null) {
            Vkt vktA01 = 8fL.A01();
            AHY ahy = this.A00;
            8fR r8 = this.A01;
            Object obj = this.A03;
            vktA01.Aoh(new Rect(0, 0, view.getWidth(), view.getHeight()), (ContextChain) null, (ViZ) null, ahy, r8, this.A02, obj);
        }
    }
}
