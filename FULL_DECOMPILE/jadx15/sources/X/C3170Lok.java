package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3170Lok extends 1NX {
    public float A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public C5326MmW A03;
    public C2447LcE A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public Function1 A09;
    public fum A0A;
    public fum A0B;
    public fum A0C;
    public boolean A0D;
    public boolean A0E;

    public 1Jx render(2Gk r56) {
        Integer numValueOf;
        csz.A0q(r56, 0);
        C2447LcE c2447LcE = this.A04;
        User user = c2447LcE.A00;
        List list = c2447LcE.A01;
        MigColorScheme migColorSchemeA0H = this.A02;
        if (migColorSchemeA0H == null) {
            migColorSchemeA0H = 18m.A0H();
        }
        r56.A09(-21359348, 0);
        try {
            62i r19 = AbstractC1601L6u.A0b(r56);
            r56.A09(-21359347, 0);
            WEv wEv = (WEv) L7B.A04(r56, new Object[]{Unit.INSTANCE}, 107);
            r56.A07();
            r56.A09(-21359346, 0);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) L7B.A02(r56, 106).getValue();
            r56.A09(-21359345, 0);
            2np r13 = Fv3.A0Q(r56, C1664L9f.A03(list, this, 69));
            r56.A09(-21359344, 0);
            2np r18 = L7B.A01(r56, 104);
            r56.A09(-21359343, 0);
            2np r21 = L7B.A01(r56, 103);
            r56.A09(-21359342, 0);
            2np r9 = L7B.A01(r56, 105);
            r56.A09(-21359341, 0);
            2np r17 = L7B.A01(r56, 108);
            r56.A09(-21359340, 0);
            Function0 function0A11 = Fv3.A11(r56, L7G.A03(this, 3));
            r56.A09(-21359339, 0);
            Function0 function0A12 = Fv3.A11(r56, L7G.A03(this, 4));
            boolean zA1T = 001.A1T(this.A06);
            r56.A09(-662139709, 0);
            C5525MrI c5525MrI = (C5525MrI) 2Gp.A00(r56, new C6524NKy(14, function0A11, function0A12, zA1T), new Object[]{Boolean.valueOf(zA1T)});
            r56.A07();
            L8U l8uA00 = L8U.A00(r13, list, this, concurrentHashMap, 35);
            L8U l8uA01 = L8U.A00(r19, l8uA00, r9, list, 36);
            r56.A09(-662139708, 0);
            Function0 function0A13 = Fv3.A11(r56, new C6571NMt(r18, r9, r17, 67));
            L7Q l7q = new L7Q(3, r9, function0A11, list, l8uA01, l8uA00, r17, r18, this);
            r56.A09(-662139707, 0);
            Function1 function1A0r = Fv4.A0r(r56, new C6592NNp(4, r19, l8uA00, list, function0A11, r13, function0A12, r9, this, r17));
            r56.A09(-662139706, 0);
            Function1 function1A01 = C6616NOn.A01(r56, r13, list, 164);
            C1633L8a c1633L8a = new C1633L8a(9, r13, list, r18, r21, concurrentHashMap, l8uA01, this, r17);
            r56.A09(-662139705, 0);
            String str = this.A05;
            2Vw.A00(r56, new NMU(8, r13, r17, l8uA01, r18, r21, this), new Object[]{str});
            r56.A07();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) AbstractC1601L6u.A0y(r56, 20y.A00);
            Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
            r56.A09(-662139704, 0);
            C1664L9f.A04(r56, list, lifecycle, new Object[]{lifecycle, list}, 68);
            r56.A07();
            csz.A0q(list, 0);
            if (list.size() < 2) {
                numValueOf = null;
            } else {
                int iA00 = AbstractC4932Me2.A00(str, list);
                if (iA00 < 0) {
                    iA00 = 0;
                }
                numValueOf = Integer.valueOf(iA00);
            }
            return AbstractC1600L6t.A0T(new NPM(r21, r18, r17, r13, r19, migColorSchemeA0H, c5525MrI, wEv, this, user, numValueOf, list, concurrentHashMap, function0A11, function0A13, c1633L8a, function0A12, l7q, function1A0r, function1A01));
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
