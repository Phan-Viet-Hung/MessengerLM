package X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.simplejni.NativeHolder;

/* JADX INFO: renamed from: X.KSk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0134KSk implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ J6a A04;
    public final /* synthetic */ 269 A05;
    public final /* synthetic */ boolean A06;

    public C0134KSk(37V r1, J6a j6a, 269 r3, int i, long j, long j2, boolean z) {
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
        this.A04 = j6a;
        this.A06 = z;
        this.A03 = r1;
        this.A05 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        4VB.A06(this.A00);
        long j = this.A02;
        long j2 = this.A01;
        J6a j6a = this.A04;
        NativeHolder nativeHolder = (NativeHolder) MailboxOrcaJNI.dispatchOJJOOZ(0, j, j2, obj, HqT.A01(this, j6a, 108), this.A06);
        37V r0 = this.A03;
        j6a.A01(nativeHolder);
        r0.setResult(j6a);
    }
}
