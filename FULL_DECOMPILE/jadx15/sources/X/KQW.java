package X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQW implements InterfaceC0759KpA {
    public final /* synthetic */ long A00;
    public final /* synthetic */ K6N A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public KQW(K6N k6n, String str, String str2, long j, boolean z) {
        this.A01 = k6n;
        this.A04 = z;
        this.A00 = j;
        this.A02 = str;
        this.A03 = str2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0759KpA
    public void Edf(Throwable th) throws 0S4 {
        BlockUserFragment blockUserFragmentA03;
        K3w k3w;
        K6N k6n = this.A01;
        String str = this.A03;
        boolean z = this.A04;
        Jz4.A00((Jz4) 19I.A0F(k6n.A06), "block_on_facebook_failed", z ? "block" : "unblock");
        19I.A0D(k6n.A0E).markerEnd(z ? 30282654 : 30289127, (short) 3);
        Jth jth = k6n.A0N;
        ImmutableMap immutableMap = jth != null ? jth.A02 : null;
        if (immutableMap == null) {
            immutableMap = JyI.A00;
        }
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator itA17 = 001.A17(immutableMap);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            if (001.A00(entryA1A.getKey()) != 1) {
                002.A0j(linkedHashMapA13, entryA1A);
            }
        }
        K6N.A0B(k6n, ImmutableMap.copyOf(linkedHashMapA13));
        if (K6N.A0H(k6n) && (k3w = (blockUserFragmentA03 = K6N.A03(k6n)).A03) != null) {
            K6e k6e = new K6e(3, blockUserFragmentA03, z);
            if (blockUserFragmentA03.A00 == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            Context contextRequireContext = blockUserFragmentA03.requireContext();
            String strA0o = HqD.A0o((38A) 19I.A0F(k3w.A03), str, z ? 2132019755 : 2132039933);
            19I.A0H(k3w.A01);
            HvU hvUA03 = 7lj.A03(contextRequireContext, k3w.A04);
            hvUA03.A0C(strA0o);
            hvUA03.A0D(true);
            hvUA03.A06((DialogInterface.OnClickListener) null);
            hvUA03.A0G(k6e, 2132039867);
            k3w.A00 = hvUA03.A0E();
        }
        7Bs.A0W(k6n.A0K).flowEndFail(this.A00, "BlockUserPresenter::getFacebookBlockCallback", th.getMessage());
        K6N.A0C(k6n, 0Rv.A0C);
    }

    @Override // X.InterfaceC0759KpA
    public void onSuccess() {
        QuickPerformanceLogger quickPerformanceLoggerA0D;
        int i;
        K6N k6n = this.A01;
        boolean z = this.A04;
        Jz4.A00((Jz4) 19I.A0F(k6n.A06), "block_on_facebook_completed", z ? "block" : "unblock");
        if (z) {
            K6N.A08(k6n);
            quickPerformanceLoggerA0D = 19I.A0D(k6n.A0E);
            i = 30282654;
        } else {
            quickPerformanceLoggerA0D = 19I.A0D(k6n.A0E);
            i = 30289127;
        }
        quickPerformanceLoggerA0D.markerEnd(i, (short) 2);
        7Bs.A0W(k6n.A0K).flowEndSuccess(this.A00);
        2SP r2 = k6n.A05;
        String str = this.A02;
        csz.A0o(str);
        KGL kgl = new KGL();
        kgl.A01 = z;
        kgl.A00 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.A03(kgl);
        K6N.A0C(k6n, 0Rv.A01);
    }
}
