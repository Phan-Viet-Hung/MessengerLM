package X;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lhr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2743Lhr extends 1NX {
    public Handler A00;
    public 09m A01;
    public FtS A02;

    public 1Jx render(2Gk r32) {
        ady adyVar;
        csz.A0q(r32, 0);
        r32.A09(1385912477, 0);
        try {
            Function1 function1A02 = C6610NOh.A02(r32, this, 70);
            2JS r21 = 2JS.A04;
            1Rt r1 = Fv4.A0Q(1Rt.A02, 70);
            FtS ftS = this.A02;
            Context context = r32.A0D.A0B;
            1Rt r17 = 20Y.A0T(20Y.A0S(r1, ftS.BXe(context)), new C6616NOn(this, function1A02, 10));
            ArrayList arrayListA0z = 001.A0z();
            if (ftS instanceof F7H) {
                adyVar = ady.AHf;
            } else if (ftS instanceof F7L) {
                adyVar = ady.A5r;
            } else if (ftS instanceof F7M) {
                adyVar = ady.A5t;
            } else if (ftS instanceof F7U) {
                adyVar = ady.ACz;
            } else if (ftS instanceof F7R) {
                adyVar = ady.AHn;
            } else {
                adyVar = ftS instanceof F7N ? ady.AIS : ady.A8J;
            }
            MDS mds = MDS.A03;
            arrayListA0z.add(new LHK(adyVar, EnumC4250MHz.OUTLINE, mds, EnumC4104MBy.SECONDARY, (C1836LHj) AbstractC1610L7d.A08(C1836LHj.A00, Fv6.A0t()), new C5087Mgl(ftS.BXe(context), new C6616NOn(this, function1A02, 11)), 0Rv.A00, !ftS.isEnabled()));
            arrayListA0z.add(new FDSText(ftS.isEnabled() ? 1js.A1h : 1js.A0i, null, 5Hc.A08, null, new C2496Ld7(TextUtils.TruncateAt.END, null, null, null, null, null, 1, 524215, 0L, false, false), ftS.BXe(context)));
            return new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
