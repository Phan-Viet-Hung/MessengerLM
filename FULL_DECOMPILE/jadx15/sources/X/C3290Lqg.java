package X;

/* JADX INFO: renamed from: X.Lqg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3290Lqg extends 1NX {
    public final CharSequence A00;
    public final 1Rt A01;
    public final /* synthetic */ C2820Lj6 A02;

    public C3290Lqg(1Rt r1, C2820Lj6 c2820Lj6, CharSequence charSequence) {
        this.A02 = c2820Lj6;
        this.A00 = charSequence;
        this.A01 = r1;
    }

    public 1Jx render(2Gk r6) {
        boolean zA00 = 1VG.A00(Fv3.A0N(r6).A0B);
        r6.A09(-1219899434, 0);
        try {
            CharSequence charSequence = this.A00;
            C2820Lj6 c2820Lj6 = this.A02;
            return (1Jx) c2820Lj6.A01.invoke(r6, (CharSequence) 2Gp.A00(r6, new C6524NKy(29, this, c2820Lj6, zA00), new Object[]{charSequence, c2820Lj6.A02, Boolean.valueOf(zA00)}), this.A01);
        } finally {
            r6.A07();
        }
    }
}
