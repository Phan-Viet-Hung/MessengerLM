package X;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2829LjF extends 1NX {
    public List A00;
    public Function1 A01;
    public Function1 A02;

    public 1Jx render(2Gk r48) {
        csz.A0q(r48, 0);
        List list = this.A00;
        if (list.isEmpty()) {
            return null;
        }
        r48.A09(1279556065, 0);
        try {
            02y r0 = (02y) C6568NMq.A00(r48, this, new Object[0], 77);
            r48.A07();
            int iA0E = AbstractC1602L6v.A0E(r0);
            int iA0D = AbstractC1602L6v.A0D(r0);
            int size = list.size();
            if (size > 4) {
                size = 4;
            }
            int iA05 = AbstractC1600L6t.A05((size * 1.0f) / 2.0f);
            r48.A09(1279556066, 0);
            HlV hlV = (HlV) 2Gp.A00(r48, C1655L8w.A01(73), new Object[0]);
            r48.A07();
            r48.A09(1279556067, 0);
            Drawable drawableA07 = Fv6.A07(r48, C6568NMq.A01(r48, this, 78), new Object[0]);
            int iFzs = r48.Fzs(2J6.A0E());
            AUN aun = new AUN();
            aun.A01 = iFzs;
            aun.A00 = size;
            aun.A02 = iA05;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            1Rt r17 = Fv6.A0K(1Rt.A02, (iA0E * iA05) + ((iA05 - 1) * 12) + 6);
            6C6 r12 = 8et.A0U;
            1PS r1 = r48.A0D;
            04s r2 = r1.A03.A01;
            boolean z = r2.A0O;
            XTE xte = r2.A06;
            boolean z2 = r2.A0g;
            Integer num = 0Rv.A00;
            C5727MuZ c5727MuZ = new C5727MuZ(r1);
            C5727MuZ.A02(c5727MuZ, QJb.A1a(list.subList(0, size)), C6607NOe.A02(56), new NP0(drawableA07, size, this, iA0D, iA0E, 7));
            return new 8er(r12, aun, (5yA) null, (9S6) null, (2Cj) null, r17, (2rI) null, (5pK) null, new GdL(r1, xte, hlV, 0, iA05, 0, z, z2), c5727MuZ.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
        } catch (Throwable th) {
            r48.A07();
            throw th;
        }
    }
}
