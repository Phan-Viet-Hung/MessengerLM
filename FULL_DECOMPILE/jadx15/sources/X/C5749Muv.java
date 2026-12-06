package X;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: X.Muv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5749Muv implements fk3 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ d2x A01;
    public final /* synthetic */ Hq8 A02;
    public final /* synthetic */ C4331MLc A03;
    public final /* synthetic */ AbstractC4687MZq A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ fum A06;

    public C5749Muv(Context context, d2x d2xVar, Hq8 hq8, C4331MLc c4331MLc, AbstractC4687MZq abstractC4687MZq, List list, fum fumVar) {
        this.A03 = c4331MLc;
        this.A05 = list;
        this.A02 = hq8;
        this.A06 = fumVar;
        this.A04 = abstractC4687MZq;
        this.A01 = d2xVar;
        this.A00 = context;
    }

    public final boolean Env(fr0 fr0Var) {
        Object objA13;
        csz.A0q(fr0Var, 0);
        C4331MLc c4331MLc = this.A03;
        int iIndexOf = c4331MLc.A02.indexOf(fr0Var);
        if (iIndexOf >= 0 && (objA13 = QJb.A13(this.A05, iIndexOf)) != null) {
            if (c4331MLc.A05) {
                this.A06.invoke(Integer.valueOf(iIndexOf), objA13);
                return true;
            }
            AbstractC4687MZq abstractC4687MZq = this.A04;
            d2x d2xVar = this.A01;
            String strValueOf = String.valueOf(iIndexOf + 1);
            Context context = this.A00;
            C4331MLc c4331MLc2 = (C4331MLc) abstractC4687MZq.A00.get(d2xVar);
            if (c4331MLc2 != null) {
                1G9.A07(new C6451NHy(context, fr0Var, abstractC4687MZq, strValueOf, null, 7), c4331MLc2.A04);
            }
        }
        return false;
    }
}
