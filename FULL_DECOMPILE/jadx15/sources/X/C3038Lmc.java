package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lmc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3038Lmc extends 1NX {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC6955Nak A02;
    public 19I A03;
    public List A04;
    public List A05;
    public Function0 A06;

    public 1Jx render(2Gk r24) {
        20X r13 = Fv3.A0S(r24, 0);
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A00;
        arrayListA0z.add(new FDSButton(null, null, num, num, num, "Override All", C6610NOh.A03(this, 85), false, true, false));
        return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
