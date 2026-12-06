package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mxq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5929Mxq implements 52v {
    public final /* synthetic */ 2np A00;
    public final /* synthetic */ 2np A01;
    public final /* synthetic */ 2np A02;
    public final /* synthetic */ 2np A03;
    public final /* synthetic */ 62i A04;
    public final /* synthetic */ List A05;

    public C5929Mxq(2np r1, 2np r2, 2np r3, 2np r4, 62i r5, List list) {
        this.A01 = r1;
        this.A02 = r2;
        this.A03 = r3;
        this.A05 = list;
        this.A00 = r4;
        this.A04 = r5;
    }

    public /* synthetic */ 2bA ARi(1RF r4, Object obj, Object obj2) {
        csz.A0o(r4);
        csz.A0q(r4, 0);
        if (Fv7.A1a(this.A01) && !Fv7.A1a(this.A02) && Fv3.A0u(this.A03) == null) {
            int iA00 = AbstractC4932Me2.A00((String) Fv3.A0u(this.A00), this.A05);
            if (iA00 >= 0) {
                this.A04.A02(iA00, 0);
            }
        }
        return AbstractC1600L6t.A0a(L7B.A06(102));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
