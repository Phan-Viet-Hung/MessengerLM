package X;

import android.net.Uri;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.NDb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6377NDb implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -1590255424) {
            return null;
        }
        C1881LJi c1881LJi = new C1881LJi(lm3.A00);
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(c1881LJi.A0F(fv3.A00(41)));
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        L76 l76A05 = c1881LJi.A05(C1880LJh.class, "profile_image");
        C5152Mhr c5152MhrA01 = AbstractC4948MeI.A01(l76A05 != null ? LMP.A02(l76A05) : null, null);
        String strA0F = c1881LJi.A0F("actor_name");
        String strA0E = c1881LJi.A0E("subtitle");
        String strA0E2 = c1881LJi.A0E("comment_text");
        JSONObject jSONObject = c1881LJi.A00;
        return C5307Mm5.A02(new N6A(uriA04, 4HW.A0n("likes_count", jSONObject), 4HW.A0n("replies_count", jSONObject), strA0F, strA0E, strA0E2, c5152MhrA01, c1881LJi.A0G("is_verified")));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N6A) ? null : 300;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6A) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
