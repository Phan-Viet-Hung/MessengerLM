package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.MvS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5782MvS implements Sdn {
    public FbUserSession A00;
    public 19I A01;
    public 19I A02;
    public 19I A03;
    public java.util.Map A04;
    public java.util.Map A05;
    public Set A06;
    public AtomicLong A07;
    public volatile String A08;

    public static final void A00(C5782MvS c5782MvS) throws JSONException {
        1Dh r5 = ((1RK) 19I.A0F(c5782MvS.A03)).A00("quicksnap_preview_ranking_state");
        JSONObject jSONObjectA1B = 001.A1B();
        JSONObject jSONObjectA1B2 = 001.A1B();
        Iterator itA17 = 001.A17(c5782MvS.A04);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            String strA0p = 001.A0p(entryA1A);
            int iA00 = 001.A00(entryA1A.getValue());
            JSONObject jSONObjectA1B3 = 001.A1B();
            jSONObjectA1B3.put("count", iA00);
            jSONObjectA1B3.put("timestamp", 18n.A05(18k.A0m(strA0p, c5782MvS.A05)));
            jSONObjectA1B2.put(strA0p, jSONObjectA1B3);
        }
        jSONObjectA1B.put(ANQ.A00(36), jSONObjectA1B2);
        JSONObject jSONObjectA1B4 = 001.A1B();
        Iterator it = c5782MvS.A06.iterator();
        while (it.hasNext()) {
            jSONObjectA1B4.put(001.A0n(it), true);
        }
        jSONObjectA1B.put("tapped", jSONObjectA1B4);
        5jn r1 = 19I.A0B(c5782MvS.A02);
        r1.FOy(r5, jSONObjectA1B.toString());
        r1.commit();
    }

    public final void A01(String str) throws JSONException {
        boolean zAdd = this.A06.add(str);
        this.A08 = null;
        if (zAdd) {
            this.A07.incrementAndGet();
        }
        A00(this);
    }

    public int BxU(String str) {
        Number numberA0m = 18k.A0m(str, this.A04);
        if (numberA0m != null) {
            return numberA0m.intValue();
        }
        return 0;
    }

    public boolean E25(String str) {
        return !this.A04.containsKey(str);
    }

    public boolean E5y(String str) {
        csz.A0n(str);
        return this.A06.contains(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5782MvS) {
            return csz.areEqual(this.A00, ((C5782MvS) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
