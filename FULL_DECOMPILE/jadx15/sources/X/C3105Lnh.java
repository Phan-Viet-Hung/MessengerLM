package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lnh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3105Lnh extends 1NX {
    public long A00;
    public long A01;
    public FbUserSession A02;
    public PlayerOrigin A03;
    public 9Sz A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public 1Jx render(2Gk r23) {
        csz.A0q(r23, 0);
        r23.A09(-1170595758, 0);
        try {
            2np r5 = L75.A00(r23, 139);
            r23.A09(-1170595757, 0);
            String str = this.A07;
            String str2 = this.A06;
            2Vw.A00(r23, new C1664L9f(r5, this, 19), new Object[]{str, str2, Long.valueOf(this.A01), Long.valueOf(this.A00)});
            r23.A07();
            r23.A09(-1170595756, 0);
            Function1 function1A01 = C6616NOn.A01(r23, r5, this, 123);
            AZb aZbA05 = Tk1.A07.A05(this.A02, (Integer) null, str, str2, this.A05, 30000);
            1Rt r4 = 2QR.A06(1Rt.A02, function1A01, 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            9Sz r2 = this.A04;
            arrayListA0z.add(new Tk1(7tU.A08, (7tW) null, this.A03, aZbA05, r2, false, this.A08));
            return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r23.A07();
            throw th;
        }
    }
}
