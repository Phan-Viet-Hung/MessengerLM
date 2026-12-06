package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.meta.metaai.shared.litho.ui.coreux.imagine.MetaAIImagineResultComponent$createImage$1$1$onFailure$$inlined$CoroutineExceptionHandler$1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: X.Mt7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5637Mt7 implements InterfaceC6733NTb {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 65P A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ 2Vu A03;
    public final /* synthetic */ N6F A04;
    public final /* synthetic */ 5zU A05;
    public final /* synthetic */ boolean A06;

    public C5637Mt7(Context context, 65P r2, 2Vu r3, 2Vu r4, N6F n6f, 5zU r6, boolean z) {
        this.A01 = r2;
        this.A06 = z;
        this.A02 = r3;
        this.A04 = n6f;
        this.A05 = r6;
        this.A03 = r4;
        this.A00 = context;
    }

    @Override // X.InterfaceC6733NTb
    public void Edm(Drawable drawable, Throwable th, long j) {
        AoM aoMA03 = AoL.A03(C3459LtP.A0B, 0Rv.A0N, th);
        AbstractC5256Mki.A01(this.A01, aoMA03);
        aoMA03.A03();
        String str = this.A04.A06.A05;
        5zU r5 = this.A05;
        1G9.A06(new MetaAIImagineResultComponent$createImage$1$1$onFailure$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NI6(this.A00, this.A03, str, (5Bx) null), r5);
    }

    @Override // X.InterfaceC6733NTb
    public void Eej(Drawable drawable, 5Md r5, int i, long j) {
        AoM aoMA03 = AoL.A03(C3459LtP.A0B, 0Rv.A0C, (Throwable) null);
        AbstractC5256Mki.A01(this.A01, aoMA03);
        aoMA03.A03();
        if (this.A06) {
            this.A02.A01();
        }
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void Ejg(long j, Throwable th) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void Ejk(5Md r1, long j) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void EvI(Drawable drawable, long j) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void F04(long j) {
    }

    @Override // X.InterfaceC6733NTb
    public void F8t(long j, Object obj) {
        AoM aoMA03 = AoL.A03(C3459LtP.A0B, 0Rv.A01, (Throwable) null);
        AbstractC5256Mki.A01(this.A01, aoMA03);
        aoMA03.A03();
        if (this.A06) {
            this.A02.A00();
        }
    }
}
