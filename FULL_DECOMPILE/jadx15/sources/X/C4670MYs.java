package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MYs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4670MYs {
    public FbUserSession A00;
    public 0qG A01;
    public ThreadKey A02;
    public 38A A03;
    public 5Hh A04;
    public 6Bf A05;
    public 9RY A06;
    public String A07;
    public Function0 A08;

    public static final boolean A00(C4670MYs c4670MYs) {
        String strCSh;
        if (!c4670MYs.A02.A1I()) {
            return false;
        }
        6Bf r1 = c4670MYs.A05;
        if (r1.getId().length() <= 0 || (strCSh = r1.CSh()) == null || strCSh.length() == 0 || r1.DuZ() || r1.Dnj(APX.A00)) {
            return false;
        }
        String str = r1.CD4().A0B;
        csz.A0a(str);
        return str.length() > 0;
    }
}
