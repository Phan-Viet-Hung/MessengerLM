package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3116Lns extends 1NX {
    public emx A00;
    public Integer A01;
    public String A02;
    public String A03;
    public List A04;
    public java.util.Map A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        if (this.A04.isEmpty()) {
            eVd.A01(this.A00.A0X, "MultiEntriesDropdown should never be created for an empty list of entries");
        }
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        long j = C3526LuV.A06;
        arrayListA0z.add(new C3526LuV(this.A00, C6616NOn.A00(2Jv.A09(2QL.A0Q(2H1.A02(r3), (1S9) null, 7Bs.A0d(), ANR.A0i(), (Float) null), "android.widget.Spinner"), r15, this, 5), C6569NMr.A03(r15, this, 5), false, false, false));
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
