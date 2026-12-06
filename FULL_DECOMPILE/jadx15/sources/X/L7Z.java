package X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.common.callercontext.ContextChain;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7Z implements Runnable {
    public static final String __redex_internal_original_name = "VitoViewImpl2$show$2";
    public final /* synthetic */ View A00;
    public final /* synthetic */ AHY A01;
    public final /* synthetic */ 8fR A02;
    public final /* synthetic */ InterfaceC6733NTb A03;
    public final /* synthetic */ Object A04;

    public L7Z(View view, AHY ahy, 8fR r3, InterfaceC6733NTb interfaceC6733NTb, Object obj) {
        this.A01 = ahy;
        this.A02 = r3;
        this.A04 = obj;
        this.A03 = interfaceC6733NTb;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Vkt vktA01 = 8fL.A01();
        AHY ahy = this.A01;
        8fR r8 = this.A02;
        Object obj = this.A04;
        InterfaceC6733NTb interfaceC6733NTb = this.A03;
        View view = this.A00;
        vktA01.Aoh(new Rect(0, 0, view.getWidth(), view.getHeight()), (ContextChain) null, (ViZ) null, ahy, r8, interfaceC6733NTb, obj);
    }
}
