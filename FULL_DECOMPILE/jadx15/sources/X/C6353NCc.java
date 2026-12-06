package X;

import kotlin.Unit;

/* JADX INFO: renamed from: X.NCc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6353NCc implements Scg {
    public final int $t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public C6353NCc(String str, String str2, Scg scg, int i) {
        this.$t = i;
        this.A00 = scg;
        this.A01 = str;
        this.A02 = str2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[RETURN] */
    public Object collect(Sen sen, 5Bx r10) {
        C6437NGf c6437NGfA00;
        Object obj;
        1HI r7;
        int i;
        Scg scg;
        String str;
        String str2;
        int i2;
        C6360NCj c6360NCj;
        if (this.$t != 0) {
            if (r10 instanceof C6437NGf) {
                c6437NGfA00 = (C6437NGf) r10;
                if (c6437NGfA00.$t == 41) {
                    int i3 = c6437NGfA00.A00;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c6437NGfA00.A00 = i3 - Integer.MIN_VALUE;
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r10, 41);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r10, 41);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r10, 41);
            }
            obj = c6437NGfA00.A04;
            r7 = 1HI.A02;
            int i4 = c6437NGfA00.A00;
            i = 1;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            } else {
                04M.A01(obj);
                scg = (Scg) this.A00;
                str = this.A01;
                str2 = this.A02;
                i2 = 4;
                c6360NCj = new C6360NCj(str2, str, i2, sen);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6360NCj, c6437NGfA00) == r7) {
                    return r7;
                }
            }
        } else {
            if (r10 instanceof C6437NGf) {
                c6437NGfA00 = (C6437NGf) r10;
                if (c6437NGfA00.$t == 25) {
                    int i5 = c6437NGfA00.A00;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c6437NGfA00.A00 = i5 - Integer.MIN_VALUE;
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r10, 25);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r10, 25);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r10, 25);
            }
            obj = c6437NGfA00.A04;
            r7 = 1HI.A02;
            int i6 = c6437NGfA00.A00;
            i = 1;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            } else {
                04M.A01(obj);
                scg = (Scg) this.A00;
                str = this.A01;
                str2 = this.A02;
                i2 = 3;
                c6360NCj = new C6360NCj(str2, str, i2, sen);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6360NCj, c6437NGfA00) == r7) {
                    return r7;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
