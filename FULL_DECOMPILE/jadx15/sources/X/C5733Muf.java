package X;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: X.Muf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5733Muf implements 5AT {
    public final /* synthetic */ C4690MZx A00;
    public final /* synthetic */ 2np A01;
    public final /* synthetic */ 2np A02;
    public final /* synthetic */ C3532Lub A03;
    public final /* synthetic */ List A04;

    public C5733Muf(C4690MZx c4690MZx, 2np r2, 2np r3, C3532Lub c3532Lub, List list) {
        this.A03 = c3532Lub;
        this.A04 = list;
        this.A02 = r2;
        this.A00 = c4690MZx;
        this.A01 = r3;
    }

    public final 2Ah AdH(Context context, int i, boolean z, boolean z2) {
        C3532Lub c3532Lub = this.A03;
        List list = this.A04;
        return new C3820LzH(context, this.A00, this.A02, this.A01, c3532Lub, list, i, z, z2);
    }
}
