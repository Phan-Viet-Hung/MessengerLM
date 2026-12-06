package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.AbstractCollection;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYG implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public KYG(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.$t = i;
        this.A02 = obj4;
        this.A03 = obj2;
        this.A04 = obj3;
        this.A00 = obj5;
        this.A01 = obj;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                csz.A0n(th);
                0sS.A0F("MontageShareUtil", 002.A0N("resolve thread key error:", th));
                ((3Bl) this.A03).set((Object) null);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                0sS.A0F("ThreadCutoverViewOpenHelper", "failed to resolve one to one thread key");
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                0sS.A0E("ThreadCutoverViewOpenHelper", "failed to resolve one to one thread key");
                break;
            case 3:
                break;
            default:
                ((5wj) this.A02).A00();
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws 0S4 {
        1Cz r4;
        Runnable runnableC0385Kcg;
        ThreadKey threadKey;
        Long lValueOf;
        ThreadThemeInfo threadThemeInfo;
        ThreadThemeInfo threadThemeInfo2;
        switch (this.$t) {
            case 0:
                PAv pAv = (PAv) this.A04;
                csz.A0a(pAv.A03.getValue());
                if (!Hsi.A02((Iq1) obj)) {
                    HqA.A1N(this.A03, (Object) null);
                    return;
                }
                7FG r2 = (7FG) ANS.A0j(this.A01);
                ImmutableSet immutableSetA04 = ImmutableSet.A04(this.A02, this.A00);
                csz.A0a(immutableSetA04);
                19I.A0I(pAv.A02, HrE.A00(this.A03, 2), r2.A08(immutableSetA04, (String) null));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                ThreadKey threadKey2 = (ThreadKey) obj;
                if (threadKey2 == null) {
                    return;
                }
                ThreadSummary threadSummary = (ThreadSummary) this.A02;
                if (threadSummary != null && (threadKey = threadSummary.A0e) != null) {
                    D2K d2k = (D2K) 18k.A0q((0V3) this.A00);
                    FbUserSession fbUserSession = (FbUserSession) this.A03;
                    JuT juT = (JuT) this.A04;
                    Context context = juT.A00;
                    if (d2k.A08(context, fbUserSession, threadKey2, threadKey)) {
                        AXy aXy = (AXy) 195.A02(165792);
                        AXu aXu = (AXu) 190.A03(165793);
                        AY2 ay2A03 = aXy.A03(threadKey);
                        csz.A0a(juT.A08.getValue());
                        ThreadSummary threadSummaryA06 = ((7FG) 1DJ.A06(fbUserSession, 98752)).A06(threadKey2);
                        if (ay2A03 == null || threadSummaryA06 == null) {
                            0sS.A0F("ThreadCutoverViewOpenHelper", "failed to update bubble shortcut");
                            return;
                        } else {
                            aXu.A02(context, fbUserSession, ay2A03, threadSummaryA06);
                            return;
                        }
                    }
                }
                JuT juT2 = (JuT) this.A04;
                Uri uriA0E = juT2.A07.A0E(threadKey2);
                r4 = 19I.A06(juT2.A05);
                runnableC0385Kcg = new KcG(uriA0E, (Bundle) this.A01, (FbUserSession) this.A03, juT2);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ThreadKey threadKey3 = (ThreadKey) obj;
                if (threadKey3 != null) {
                    ((1G5) this.A03).element = ((JuT) this.A04).A07.A0E(threadKey3);
                }
                ((JuT) this.A04).A01(JuT.A00((Uri) ((1G5) this.A03).element, (ThreadViewParams) this.A02), (Bundle) this.A00);
                return;
            case 3:
                List list = (List) obj;
                if (list == null) {
                    return;
                }
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    AbstractCollection abstractCollection = (AbstractCollection) list.get(i);
                    if (abstractCollection != null) {
                        18l.A1S(((C0280KYe) ((List) this.A00).get(i)).A03.A0p.id, (java.util.Map) this.A03, abstractCollection.size());
                    }
                }
                I1A i1a = (I1A) this.A04;
                r4 = i1a.A01;
                if (r4 == null) {
                    csz.A0x("threadUtil");
                    throw 0S4.createAndThrow();
                }
                runnableC0385Kcg = new RunnableC0385Kcg((JMK) this.A01, (ThreadKey) this.A02, i1a, (List) this.A00, (java.util.Map) this.A03);
                break;
            default:
                GCU gcu = (GCU) obj;
                5wj r3 = (5wj) this.A02;
                ImmutableList immutableList = null;
                if (gcu == null || (threadThemeInfo2 = gcu.A00) == null) {
                    lValueOf = null;
                    if (gcu == null) {
                        threadThemeInfo = null;
                    }
                    r3.A02((0YG) this.A01, (ThreadKey) this.A03, (Capabilities) this.A00, (4s1) this.A04, threadThemeInfo, immutableList, lValueOf);
                    return;
                }
                lValueOf = Long.valueOf(threadThemeInfo2.A0S);
                threadThemeInfo = gcu.A00;
                immutableList = gcu.A01;
                r3.A02((0YG) this.A01, (ThreadKey) this.A03, (Capabilities) this.A00, (4s1) this.A04, threadThemeInfo, immutableList, lValueOf);
                return;
        }
        r4.A05(runnableC0385Kcg);
    }
}
