package X;

/* JADX INFO: renamed from: X.Mgb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5078Mgb {
    public final CharSequence A00;
    public final Integer A01;
    public final Integer A02;

    public C5078Mgb(CharSequence charSequence, Integer num, Integer num2) {
        csz.A0n(charSequence);
        this.A00 = charSequence;
        this.A01 = num;
        this.A02 = num2;
    }

    public static C5078Mgb A00(CharSequence charSequence, Integer num, Integer num2) {
        return new C5078Mgb(charSequence, num, num2);
    }

    public final LI5 A01() {
        LI5 li5 = new LI5();
        li5.A02 = this.A00;
        Integer num = this.A01;
        ((MYP) li5).A00 = num != null ? num.intValue() : Integer.MAX_VALUE;
        li5.A03 = false;
        li5.A00 = this.A02.intValue() != 0 ? 0Rv.A01 : 0Rv.A00;
        return li5;
    }
}
