package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;

/* JADX INFO: renamed from: X.MfQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5017MfQ {
    public HBn A00;

    public static final void A00(FbUserSession fbUserSession, Note note, GDF gdf, int i, boolean z) {
        4ax r13 = (4ax) 1DJ.A04(fbUserSession, 131103);
        8eU r8 = gdf.A03;
        Integer num = gdf.A0A;
        UAF uaf = gdf.A04;
        boolean z2 = gdf.A0C;
        long j = note.A05;
        long jA0H = AbstractC1602L6v.A0H(gdf);
        long j2 = note.A07;
        2qm r5 = gdf.A00();
        boolean z3 = gdf.A0B;
        csz.A0o(r8);
        2bL r9 = z2 ? 2bL.A05 : 2bL.A0O;
        2bM r10 = 2bM.A0D;
        4ax.A04(z ? 2lG.A1E : 2lG.A0j, r8, r9, r10, uaf, r13.A0D(r5, false), r13, Integer.valueOf(i), num, Long.valueOf(j), jA0H, j2, z3);
    }
}
