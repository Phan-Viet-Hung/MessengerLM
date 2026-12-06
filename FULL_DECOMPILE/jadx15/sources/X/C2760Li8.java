package X;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Li8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2760Li8 extends 1NX {
    public az0 A00;
    public Integer A01;
    public List A02;

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        r21.A09(266847928, 0);
        try {
            2Vu r5 = L75.A01(r21, 46);
            Object value = r5.getValue();
            r21.A09(266847929, 0);
            2np r7 = L75.A00(r21, 47);
            r21.A09(266847930, 0);
            2np r8 = L75.A00(r21, 48);
            r21.A09(266847931, 0);
            62i r4 = AbstractC1601L6u.A0b(r21);
            r21.A09(266847932, 0);
            2Vw.A00(r21, new cFC(1, r7, r4, this, r8), new Object[]{value, r8});
            r21.A07();
            r21.A09(266847933, 0);
            2Vw.A00(r21, new C6554NMc(8, r4, r5, this, r7, r8), new Object[]{Unit.INSTANCE});
            C4633MXh c4633MXh = (C4633MXh) Fv4.A0i(r21, r5);
            return AbstractC1600L6t.A0T(new Hk5(c4633MXh != null ? c4633MXh.A00 : 0, 1, L8U.A00(r5, r7, this, r8, 21), r4, this));
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
