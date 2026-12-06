package X;

import com.facebook.http.interfaces.RequestPriority;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc5 implements Runnable {
    public static final String __redex_internal_original_name = "PageResponsivenessHandler$updateFutureForPageResponsivenessFetch$1";
    public final /* synthetic */ JUi A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ String A02;

    @NeverInline
    public Kc5(JUi jUi, SettableFuture settableFuture, String str) {
        this.A01 = settableFuture;
        this.A00 = jUi;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettableFuture settableFuture = this.A01;
        JUi jUi = this.A00;
        String str = this.A02;
        5tF r0 = (5tF) 19I.A0F(jUi.A03);
        if (str.length() <= 0) {
            throw 18k.A0j();
        }
        1ck r7 = 7Br.A0O(HqD.A0M(str), new 1cj(IiF.class, "FetchPageResponsivenessQuery", (String) null, "fbandroid", KkD.A00, 2070946108, 0, 3383700713L, 3383700713L, false));
        r7.A03.A01 = RequestPriority.A03;
        r7.A0D(180L);
        r7.A0E(180L);
        1Ip r6 = 1Ip.A01;
        2OD r5 = 2FM.A03(C0257KXh.A00, 7ZN.A00(34p.A01(r0, r7, r6)), r6);
        jUi.A04.put(str, r5);
        1JE.A0G(new KYW(str, jUi, 9), r5, r6);
        settableFuture.setFuture(r5);
    }
}
