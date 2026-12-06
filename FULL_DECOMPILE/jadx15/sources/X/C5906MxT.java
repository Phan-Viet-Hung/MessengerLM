package X;

import com.facebook.litho.ComponentHost;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MxT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5906MxT implements 52v {
    public final /* synthetic */ Function1 A00;

    public C5906MxT(Function1 function1) {
        this.A00 = function1;
    }

    public /* bridge */ 2bA ARi(1RF r4, Object obj, Object obj2) {
        ComponentHost componentHostA07 = 18o.A07(r4, obj);
        if (componentHostA07 instanceof ComponentHost) {
            componentHostA07.A0A = ANR.A0T(this.A00);
        }
        return C6557NMf.A00(componentHostA07, 111);
    }

    public /* bridge */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
