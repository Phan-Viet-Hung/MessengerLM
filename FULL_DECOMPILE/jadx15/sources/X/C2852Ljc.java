package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.meta.arenafoa.takes.model.ArenaTake;

/* JADX INFO: renamed from: X.Ljc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2852Ljc extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;
    public MigColorScheme A02;
    public ArenaTake A03;

    public 1Jx render(2Gk r26) {
        csz.A0q(r26, 0);
        r26.A09(-1069199285, 0);
        try {
            ArenaTake arenaTake = this.A03;
            PicSquare picSquare = (PicSquare) C1629L7w.A01(r26, this, new Object[]{arenaTake.A0P}, 154);
            UserKey userKeyA01 = UserKey.A01(arenaTake.A0N);
            String str = arenaTake.A0O;
            2sW r8 = 2sV.A08;
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A02;
            1Rt r6 = this.A01;
            2qm r10 = 2qm.A09;
            return new 3HB(fbUserSession, (5nA) null, r6, (5bq) null, r8, (2sZ) null, r10, r10, 2sY.A05, migColorScheme, userKeyA01, picSquare, (5WY) null, (Long) null, str, (String) null, (int[]) null, 0, false, false, false);
        } finally {
            r26.A07();
        }
    }
}
