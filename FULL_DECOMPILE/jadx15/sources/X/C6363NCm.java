package X;

import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NCm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6363NCm implements Sen {
    public final /* synthetic */ long A00;
    public final /* synthetic */ LifecycleOwner A01;
    public final /* synthetic */ 7HZ A02;
    public final /* synthetic */ LDY A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Function1 A05;
    public final /* synthetic */ boolean A06;

    public C6363NCm(LifecycleOwner lifecycleOwner, 7HZ r2, LDY ldy, String str, Function1 function1, long j, boolean z) {
        this.A03 = ldy;
        this.A00 = j;
        this.A01 = lifecycleOwner;
        this.A05 = function1;
        this.A06 = z;
        this.A02 = r2;
        this.A04 = str;
    }

    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r15) {
        3CK r0 = 1GE.A00;
        Object objA00 = 1G9.A00(r15, 1vc.A00, new NHA(obj, this.A01, this.A02, this.A03, this.A05, this.A04, null, 0, this.A00, this.A06));
        return objA00 != 1HI.A02 ? Unit.INSTANCE : objA00;
    }
}
