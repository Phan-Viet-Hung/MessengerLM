package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;

/* JADX INFO: renamed from: X.MvZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5789MvZ implements Hlr {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ Note A03;
    public final /* synthetic */ GDF A04;
    public final /* synthetic */ C2409LbW A05;
    public final /* synthetic */ C5017MfQ A06;

    public C5789MvZ(Context context, FbUserSession fbUserSession, Note note, GDF gdf, C2409LbW c2409LbW, C5017MfQ c5017MfQ, int i) {
        this.A06 = c5017MfQ;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = note;
        this.A04 = gdf;
        this.A05 = c2409LbW;
        this.A00 = i;
    }

    public final void EtO(Ho4 ho4) {
        String str;
        csz.A0q(ho4, 0);
        C5017MfQ c5017MfQ = this.A06;
        Context context = this.A01;
        FbUserSession fbUserSession = this.A02;
        int id = ho4.getId();
        Note note = this.A03;
        GDF gdf = this.A04;
        C2409LbW c2409LbW = this.A05;
        int i = this.A00;
        if (id == 76) {
            C5017MfQ.A00(fbUserSession, note, gdf, i, true);
            str = "POSITIVE";
        } else {
            if (id != 77) {
                return;
            }
            C5017MfQ.A00(fbUserSession, note, gdf, i, false);
            str = "NEGATIVE";
        }
        QNr.A01(context, fbUserSession, new WIy(context, 1), new QNs("com.bloks.www.fb.ai_comments.feedback.frx.controller", 4NS.A0M(new 02y[]{02y.A00("suggestion_id", c2409LbW.A01), 02y.A00("suggestion_text", c2409LbW.A02), 02y.A00("location", 7Bq.A00(518)), 02y.A00(4HV.A00(29), str)}), false), (QNr) 195.A02(165185), 4NS.A0N());
        HBn hBn = c5017MfQ.A00;
        if (hBn != null) {
            hBn.A01();
        }
        c5017MfQ.A00 = null;
    }
}
