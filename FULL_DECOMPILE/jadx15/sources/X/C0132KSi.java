package X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.simplejni.NativeHolder;

/* JADX INFO: renamed from: X.KSi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0132KSi implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ J6Z A04;
    public final /* synthetic */ 269 A05;
    public final /* synthetic */ String A06;

    public C0132KSi(37V r1, J6Z j6z, 269 r3, String str, int i, int i2, long j) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = j;
        this.A06 = str;
        this.A04 = j6z;
        this.A03 = r1;
        this.A05 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        4VB.A06(this.A00);
        int i = this.A01;
        long j = this.A02;
        String str = this.A06;
        J6Z j6z = this.A04;
        NativeHolder nativeHolder = (NativeHolder) MailboxOrcaJNI.dispatchOIJOOO(2, i, j, obj, str, HqT.A01(this, j6z, 106));
        37V r0 = this.A03;
        j6z.A01(nativeHolder);
        r0.setResult(j6z);
    }
}
