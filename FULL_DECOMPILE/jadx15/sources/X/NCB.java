package X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.common.callercontext.ContextChain;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCB implements Runnable {
    public static final String __redex_internal_original_name = "FrescoVitoSlideshowComponentSpec$onMount$animation$1";
    public int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ ContextChain A02;
    public final /* synthetic */ TGD A03;
    public final /* synthetic */ 2Qp A04;
    public final /* synthetic */ 1PS A05;
    public final /* synthetic */ Object A06;
    public final /* synthetic */ List A07;
    public final /* synthetic */ 2D0 A08;

    public NCB(ContextChain contextChain, TGD tgd, 2Qp r3, 1PS r4, Object obj, List list, 2D0 r7, int i, int i2) {
        this.A08 = r7;
        this.A01 = i2;
        this.A05 = r4;
        this.A03 = tgd;
        this.A07 = list;
        this.A04 = r3;
        this.A06 = obj;
        this.A02 = contextChain;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = (this.A00 + 1) % this.A01;
        1PS r3 = this.A05;
        Resources resourcesA04 = r3.A04();
        TGD tgd = this.A03;
        List list = this.A07;
        2Qp r9 = this.A04;
        Object obj = this.A06;
        ContextChain contextChain = this.A02;
        AHY ahyA02 = tgd.A02(tgd.A00);
        if (ahyA02 == null) {
            throw 001.A0P();
        }
        if (!ahyA02.Dya() || ahyA02.Dm5()) {
            AHY ahyA08 = tgd.A08();
            if (!ahyA08.Dya() || ahyA08.Dm5()) {
                tgd.A0A();
                C3750Ly9.A04(resourcesA04, (Uri) AbstractC1602L6v.A14(list, i), contextChain, tgd, r9, obj);
            }
        }
        this.A00 = i;
        if (r3.A01 != null) {
            r3.A0Q(new 2of(001.A1Y(i), -2147483647), C3750Ly9.class);
        }
    }
}
