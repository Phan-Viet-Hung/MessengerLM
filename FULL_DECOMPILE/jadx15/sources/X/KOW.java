package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOW implements 75X {
    public Context A00;
    public 0YG A01;
    public FbUserSession A02;
    public WgL A03;
    public 19I A04;
    public 19I A05;
    public 19I A06;
    public 19I A07;
    public ThreadSummary A08;
    public JVG A09;
    public K1y A0A;
    public BFC A0B;
    public MigColorScheme A0C;
    public 0Jy A0D;
    public 0V3 A0E;

    public void A00(boolean z) {
        WgL wgL;
        Jrx jrx;
        1iX r0;
        ThreadSummary threadSummary = this.A08;
        FbUserSession fbUserSession = this.A02;
        ArrayList arrayListA00 = BFC.A00(fbUserSession, threadSummary);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = arrayListA00.iterator();
        while (it.hasNext()) {
            HqD.A1R(arrayListA0z, it);
        }
        Context context = this.A00;
        K1y k1y = this.A0A;
        String strA04 = k1y.A04(arrayListA00);
        String strA03 = k1y.A03(arrayListA00);
        ThreadSummary threadSummary2 = this.A08;
        long j = threadSummary2.A0e.A04;
        ImmutableList.Builder builder = ImmutableList.builder();
        Jrx jrx2 = new Jrx();
        jrx2.A01 = KQ5.A00(this, 74);
        K1y k1y2 = this.A0A;
        jrx2.A00(k1y2.A01());
        jrx2.A00 = 1iX.A1o;
        builder.add(new Jtb(jrx2));
        Jrx jrx3 = new Jrx();
        jrx3.A01 = new C0055KPi(this, arrayListA00, j);
        jrx3.A00(k1y2.A02(arrayListA00.size()));
        jrx3.A00 = 1iX.A1w;
        builder.add(new Jtb(jrx3));
        FbUserSessionImpl fbUserSessionImpl = this.A02;
        FbUserSessionImpl fbUserSessionImpl2 = fbUserSessionImpl;
        if (!fbUserSessionImpl2.A03 && 2jS.A05(threadSummary2, fbUserSessionImpl2.A00)) {
            0Jy r8 = this.A0D;
            7VS r16 = (7VS) r8.get();
            Context context2 = this.A00;
            boolean z2 = true;
            if (r16.A03(context2, fbUserSessionImpl, threadSummary2, (User) null, (1nH) null).A00(28)) {
                jrx = new Jrx();
                jrx.A01 = KQ5.A00(this, 75);
                jrx.A00(k1y2.A00.getString(k1y2.A04 ? 2132019847 : 2132019838));
                r0 = 1iX.A1c;
            } else {
                if (HqC.A0e(this.A06).A0G(fbUserSessionImpl, threadSummary2) || !((7VS) r8.get()).A03(context2, fbUserSessionImpl, threadSummary2, (User) null, (1nH) null).A00(19)) {
                    jrx = new Jrx();
                    jrx.A01 = KQ5.A00(this, 77);
                    jrx.A00(k1y2.A00.getString(2132024448));
                    jrx.A00 = 1iX.A0n;
                    z2 = false;
                } else {
                    jrx = new Jrx();
                    jrx.A01 = KQ5.A00(this, 76);
                    jrx.A00(k1y2.A00.getString(2132019839));
                    r0 = 1iX.A0M;
                }
                jrx.A03 = z2;
                builder.add(new Jtb(jrx));
            }
            jrx.A00 = r0;
            jrx.A03 = z2;
            builder.add(new Jtb(jrx));
        }
        WgL wgLA00 = UR4.A00(context, fbUserSession, this.A0C, 393.A00(builder), strA04, strA03, arrayListA0z, z);
        this.A03 = wgLA00;
        wgLA00.setOnCancelListener(new K6R(this, 10));
        BFC bfc = this.A0B;
        FbUserSession fbUserSession2 = this.A02;
        csz.A0n(fbUserSession2);
        KOW kow = bfc.A03;
        if (kow != null && (wgL = kow.A03) != null) {
            wgL.show();
        }
        JuJ juJ = bfc.A02;
        if (juJ != null) {
            juJ.A02(fbUserSession2);
        }
    }

    public void dismiss() {
        WgL wgL = this.A03;
        if (wgL != null) {
            wgL.dismiss();
        }
    }
}
