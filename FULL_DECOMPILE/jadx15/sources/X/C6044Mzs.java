package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Mzs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6044Mzs implements InterfaceC7000NbT {
    public Integer A00;
    public Integer A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) throws 0Up {
        Integer num;
        3IL r1;
        boolean zA1S = 18m.A1S(context, ns1);
        if (!(ns1 instanceof C2526LeA)) {
            throw new RuntimeException(002.A0N("Unrecognized theme config: ", 18k.A1D(ns1.getClass())));
        }
        Integer num2 = this.A01;
        Integer num3 = this.A00;
        int iIntValue = num2.intValue();
        if (iIntValue == 0) {
            num = 0Rv.A0C;
        } else if (iIntValue == zA1S) {
            num = 0Rv.A0Y;
        } else if (iIntValue == 2) {
            num = 0Rv.A00;
        } else if (iIntValue == 3) {
            num = 0Rv.A0Y;
        } else {
            if (iIntValue != 4) {
                throw 18k.A1A();
            }
            num = 0Rv.A0j;
        }
        int iIntValue2 = num3.intValue();
        if (iIntValue2 == 0) {
            r1 = 3IL.A0W;
        } else if (iIntValue2 == zA1S) {
            r1 = 3IL.A0i;
        } else {
            if (iIntValue2 != 2) {
                throw 18k.A1A();
            }
            r1 = 3IL.A09;
        }
        return new C6045Mzt(r1, num).FZM(context, ns1);
    }
}
