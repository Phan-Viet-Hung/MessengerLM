package X;

/* JADX INFO: renamed from: X.MgU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5072MgU {
    public final CharSequence A00;
    public final Integer A01;

    public C5072MgU(CharSequence charSequence, Integer num) {
        csz.A0n(charSequence);
        this.A00 = charSequence;
        this.A01 = num;
    }

    public static C5072MgU A00(5aO r3, int i) {
        return new C5072MgU(2ZT.A0I(r3, i), null);
    }

    public final LI4 A01() {
        LI4 li4 = new LI4();
        li4.A02 = this.A00;
        Integer num = this.A01;
        li4.A00 = num != null ? num.intValue() : Integer.MAX_VALUE;
        li4.A03 = false;
        return li4;
    }
}
