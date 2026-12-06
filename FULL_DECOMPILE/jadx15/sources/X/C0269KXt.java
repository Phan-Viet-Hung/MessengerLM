package X;

import android.content.Context;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.TrustedListenableFutureTask;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KXt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0269KXt implements 5Fa {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C0269KXt(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ ListenableFuture ABm(Object obj) throws 0Up {
        switch (this.$t) {
            case 0:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                D2K d2k = (D2K) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                csz.A0p(context);
                if (threadSummary != null) {
                    return D2K.A01(context, fbUserSession, d2k, threadSummary);
                }
                throw 001.A0Q("ThreadSummary is null or empty");
            case TonePalette.NEUTRAL /* 1 */:
                8DD r9 = (8DD) obj;
                K0p k0p = (K0p) this.A02;
                8Bb r4 = (8Bb) k0p.A03.DRE();
                JQA jqa = (JQA) this.A01;
                if (18k.A1Y(18l.A0M(jqa.A01), 72345129213642839L)) {
                    18l.A1N(k0p.A02);
                    csz.A0p(r9);
                    boolean z = this.A00 instanceof Is9;
                    8DC r6 = new 8DC(r9);
                    if (z) {
                        List listSingletonList = Collections.singletonList("Audience");
                        Set setA13 = r6.A01;
                        if (setA13 == null) {
                            setA13 = 001.A13();
                            r6.A01 = setA13;
                        }
                        setA13.add("actions.intent.SEND_MESSAGE");
                        if (!listSingletonList.isEmpty()) {
                            java.util.Map mapA12 = r6.A00;
                            if (mapA12 == null) {
                                mapA12 = 001.A12();
                                r6.A00 = mapA12;
                            }
                            if (mapA12.get("actions.intent.SEND_MESSAGE") == null) {
                                r6.A00.put("actions.intent.SEND_MESSAGE", 001.A12());
                            }
                            ((java.util.Map) r6.A00.get("actions.intent.SEND_MESSAGE")).put("message.recipient.@type", listSingletonList);
                        }
                    } else {
                        Set setA14 = r6.A01;
                        if (setA14 == null) {
                            setA14 = 001.A13();
                            r6.A01 = setA14;
                        }
                        setA14.add("actions.intent.SEND_MESSAGE");
                    }
                    r9 = r6.A00();
                }
                csz.A0p(r9);
                KdA kdA = new KdA(0, r9, jqa, r4);
                Executor executor = r4.A0C;
                TrustedListenableFutureTask trustedListenableFutureTask = new TrustedListenableFutureTask(kdA);
                executor.execute(trustedListenableFutureTask);
                return trustedListenableFutureTask;
            default:
                J1B j1b = (JHk) obj;
                if (!(j1b instanceof J1C)) {
                    if (j1b == null) {
                        j1b = new J1B();
                        j1b.A00 = "no data";
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    return new 24G(j1b);
                }
                switch (((J1C) j1b).A00.A04.ordinal()) {
                    case 0:
                        j1b = new J1B();
                        j1b.A00 = "Unknown invite link type";
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        break;
                    case TonePalette.NEUTRAL /* 1 */:
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return ((KL7) this.A02).A01.Ap1((Uri) this.A01, (FbUserSession) this.A00, null);
                    default:
                        throw 18k.A1A();
                }
                return 1JE.A0B(j1b);
        }
    }
}
