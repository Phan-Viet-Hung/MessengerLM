package X;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KQu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0092KQu implements Q9h {
    public final /* synthetic */ Iyz A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public C0092KQu(Iyz iyz, boolean z, boolean z2) {
        this.A01 = z;
        this.A02 = z2;
        this.A00 = iyz;
    }

    public final void onClick(View view) {
        Function0 function0;
        if ((this.A01 || (this.A02 && this.A00.A04 != null)) && (function0 = this.A00.A0A) != null) {
            function0.invoke();
        }
    }
}
