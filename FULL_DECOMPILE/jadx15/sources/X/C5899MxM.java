package X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MxM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5899MxM implements 52v {
    public final /* synthetic */ EZG A00;

    public C5899MxM(EZG ezg) {
        this.A00 = ezg;
    }

    public /* synthetic */ 2bA ARi(1RF r4, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r4, obj);
        EZG ezg = this.A00;
        ezg.A01 = viewA07;
        Function1 function1 = ezg.A02;
        if (function1 != null) {
            function1.invoke(viewA07);
        }
        return AbstractC1600L6t.A0a(new Fe3(ezg, 129));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
