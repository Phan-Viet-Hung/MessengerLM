package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineNetworkService;

/* JADX INFO: renamed from: X.Mtk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5676Mtk implements SbK {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC6707NSb A01;
    public final /* synthetic */ ImageAspectRatio A02;
    public final /* synthetic */ ImagineSource A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public C5676Mtk(InterfaceC6707NSb interfaceC6707NSb, ImageAspectRatio imageAspectRatio, ImagineSource imagineSource, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A03 = imagineSource;
        this.A04 = str;
        this.A08 = z;
        this.A09 = z2;
        this.A07 = z3;
        this.A05 = z4;
        this.A00 = i;
        this.A02 = imageAspectRatio;
        this.A06 = z5;
        this.A01 = interfaceC6707NSb;
    }

    public 5Mf ASe() {
        bsq bsqVar = ImagineNetworkService.A08;
        ImagineSource imagineSource = this.A03;
        String str = this.A04;
        boolean z = this.A08;
        boolean z2 = this.A09;
        boolean z3 = this.A07;
        boolean z4 = this.A05;
        int i = this.A00;
        return ImagineNetworkService.A01(null, this.A02, imagineSource, null, str, i, C5340Mmk.A00(), z, true, z2, z3, z4, this.A06);
    }
}
