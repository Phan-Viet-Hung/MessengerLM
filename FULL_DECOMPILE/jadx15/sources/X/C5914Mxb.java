package X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mxb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5914Mxb implements 52v {
    public final /* synthetic */ Function1 A00;

    public C5914Mxb(Function1 function1) {
        this.A00 = function1;
    }

    public /* synthetic */ 2bA ARi(1RF r4, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r4, obj);
        return AbstractC1600L6t.A0a(new C6504NKd((View.OnLayoutChangeListener) ((C6608NOf) this.A00).invoke(viewA07), viewA07));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
