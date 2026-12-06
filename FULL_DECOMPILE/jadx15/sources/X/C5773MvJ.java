package X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MvJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5773MvJ implements 4FT {
    public long A00;
    public long A01;
    public FbUserSession A02;
    public LinkedHashMap A03;
    public boolean A04;

    public static final void A00(C5773MvJ c5773MvJ) {
        Function0 function0;
        if (!c5773MvJ.A04 || c5773MvJ.A00 == c5773MvJ.A01 || (function0 = (Function0) QJb.A0p(7Bs.A0z(c5773MvJ.A03))) == null) {
            return;
        }
        c5773MvJ.A00 = c5773MvJ.A01;
        function0.invoke();
    }

    public void Ejq() {
        this.A04 = false;
    }

    @NeverInline
    public void FGw(long j) {
        long j2 = this.A01;
        if (j >= j2) {
            if (j == j2 && this.A04) {
                return;
            }
            this.A01 = j;
            this.A04 = true;
            A00(this);
        }
    }
}
