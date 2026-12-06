package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NCd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6354NCd implements Scg {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C6354NCd(ImageAspectRatio imageAspectRatio, String str, String str2, String str3, Scg scg, int i) {
        this.$t = i;
        this.A01 = scg;
        this.A03 = str;
        this.A00 = imageAspectRatio;
        this.A02 = str2;
        this.A04 = str3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1 A[RETURN] */
    public Object collect(Sen sen, 5Bx r21) {
        C6437NGf c6437NGfA00;
        Object obj;
        1HI r1;
        int i;
        Scg scg;
        C6362NCl c6362NCl;
        if (this.$t != 0) {
            if (r21 instanceof C6437NGf) {
                c6437NGfA00 = (C6437NGf) r21;
                if (c6437NGfA00.$t == 31) {
                    int i2 = c6437NGfA00.A00;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c6437NGfA00.A00 = i2 - Integer.MIN_VALUE;
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r21, 31);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r21, 31);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r21, 31);
            }
            obj = c6437NGfA00.A04;
            r1 = 1HI.A02;
            int i3 = c6437NGfA00.A00;
            i = 1;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            } else {
                04M.A01(obj);
                scg = (Scg) this.A01;
                c6362NCl = new C6362NCl((ImageAspectRatio) this.A00, this.A03, this.A02, this.A04, sen, 1);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6362NCl, c6437NGfA00) == r1) {
                    return r1;
                }
            }
        } else {
            if (r21 instanceof C6437NGf) {
                c6437NGfA00 = (C6437NGf) r21;
                if (c6437NGfA00.$t == 30) {
                    int i4 = c6437NGfA00.A00;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c6437NGfA00.A00 = i4 - Integer.MIN_VALUE;
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r21, 30);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r21, 30);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r21, 30);
            }
            obj = c6437NGfA00.A04;
            r1 = 1HI.A02;
            int i5 = c6437NGfA00.A00;
            i = 1;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            } else {
                04M.A01(obj);
                scg = (Scg) this.A01;
                c6362NCl = new C6362NCl((ImageAspectRatio) this.A00, this.A03, this.A02, this.A04, sen, 0);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6362NCl, c6437NGfA00) == r1) {
                    return r1;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
