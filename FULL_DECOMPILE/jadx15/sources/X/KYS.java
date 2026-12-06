package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYS implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public KYS(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, String str2, String str3, int i) {
        this.$t = i;
        this.A04 = obj5;
        this.A01 = obj;
        this.A02 = obj4;
        this.A00 = obj2;
        this.A06 = str;
        this.A03 = obj3;
        this.A05 = str2;
        this.A07 = str3;
    }

    public void Edf(Throwable th) {
        if (this.$t != 0) {
            ((JP7) this.A04).A02.remove(this.A03);
            ((Function1) this.A02).invoke(51k.A07);
        } else {
            PLR.A02((Context) this.A01, (PLR) this.A04);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.$t == 0) {
            boolean zA1V = 001.A1V(obj);
            PLR plr = (PLR) this.A04;
            if (!zA1V) {
                PLR.A02((Context) this.A01, plr);
                return;
            }
            PJc pJc = (PJc) 19I.A0F(plr.A07);
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            pJc.A03((Context) this.A01, (OfV) this.A00, (JHA) this.A03, fbUserSession, this.A06, this.A05, this.A07);
            return;
        }
        QJa qJa = (List) obj;
        csz.A0q(qJa, 0);
        JP7 jp7 = (JP7) this.A04;
        Object obj2 = this.A03;
        Function1 function1 = (Function1) this.A02;
        Object obj3 = this.A00;
        String str = this.A07;
        String str2 = this.A06;
        String str3 = this.A05;
        Object obj4 = this.A01;
        try {
            QJa qJa2 = QJa.A00;
            try {
                if (qJa.isEmpty()) {
                    qJa = qJa2;
                    qJa2 = qJa;
                } else {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = ((623) 1DJ.A06(jp7.A00, 98464)).A04;
                    if (!mobileConfigUnsafeContext.BA3(72342217225742744L)) {
                        qJa = qJa2;
                    } else if (!mobileConfigUnsafeContext.BA3(72342217226594719L)) {
                        QJa qJaA0z = 001.A0z();
                        for (Object obj5 : qJa) {
                            if (((IqT) obj5).A00 != acO.A08) {
                                qJaA0z.add(obj5);
                            }
                        }
                        qJa = qJaA0z;
                    }
                    qJa2 = qJa;
                }
            } catch (Exception e) {
                0sS.A0H(7Bq.A00(367), 7Bq.A00(366), e);
            }
            if (qJa2.isEmpty()) {
                jp7.A02.remove(obj2);
                function1.invoke(51k.A07);
                return;
            }
            try {
                Ji8 ji8 = (Ji8) 190.A03(115670);
                FbUserSession fbUserSession2 = jp7.A00;
                ArrayList arrayListA0m = Dhh.A0m(fbUserSession2, 0);
                Iterator it = qJa2.iterator();
                while (it.hasNext()) {
                    acO aco = ((IqT) it.next()).A00;
                    if (aco != null) {
                        arrayListA0m.add(aco.name());
                    }
                }
                SettableFuture settableFutureA05 = 68W.A05();
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                graphQlQueryParamSetA0Q.A01(new 1bk(str2, arrayListA0m, str, 76), "input");
                SettableFuture settableFutureA00 = 34p.A00(7Bt.A0W(fbUserSession2), 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(IcE.class, "MessagingSocialCuesImpression", (String) null, (String) null, "fbandroid", Kj5.A00, 221423531, 0, 4098246427L, 4098246427L, false)));
                Fv6.A1S(ji8.A00, HrE.A00(settableFutureA05, 42), settableFutureA00);
                1JE.A0G(new A7P(obj3, obj2, jp7, qJa2, function1, obj4, str2, str3, 0), settableFutureA05, 7Bs.A12(jp7.A01));
            } catch (Exception e2) {
                0sS.A0H(7Bq.A00(367), 7Bq.A00(366), e2);
                jp7.A02.remove(obj2);
                function1.invoke(51k.A07);
            }
        } catch (Throwable th) {
            jp7.A02.remove(obj2);
            throw th;
        }
    }
}
