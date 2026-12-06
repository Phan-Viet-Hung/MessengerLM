package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NCe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6355NCe implements Scg {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C6355NCe(C5117MhH c5117MhH, String str, String str2, Scg scg) {
        this.$t = 0;
        this.A01 = scg;
        this.A00 = c5117MhH;
        this.A02 = str;
        this.A03 = str2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x0111  */
    /* JADX WARN: Code duplicated, block: B:76:0x0141 A[RETURN] */
    public Object collect(Sen sen, 5Bx r12) {
        C6437NGf c6437NGfA00;
        Object obj;
        1HI r1;
        int i;
        Scg scg;
        String str;
        Object obj2;
        String str2;
        int i2;
        C6361NCk c6361NCk;
        switch (this.$t) {
            case 0:
                if (r12 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r12;
                    if (c6437NGfA00.$t == 9) {
                        int i3 = c6437NGfA00.A00;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i3 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r12, 9);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r12, 9);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r12, 9);
                }
                obj = c6437NGfA00.A04;
                r1 = 1HI.A02;
                int i4 = c6437NGfA00.A00;
                i = 1;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A01;
                obj2 = this.A00;
                str = this.A02;
                str2 = this.A03;
                i2 = 2;
                c6361NCk = new C6361NCk(obj2, sen, str2, str, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6361NCk, c6437NGfA00) == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (r12 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r12;
                    if (c6437NGfA00.$t == 22) {
                        int i5 = c6437NGfA00.A00;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i5 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r12, 22);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r12, 22);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r12, 22);
                }
                obj = c6437NGfA00.A04;
                r1 = 1HI.A02;
                int i6 = c6437NGfA00.A00;
                i = 1;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A01;
                str = this.A02;
                obj2 = this.A00;
                str2 = this.A03;
                i2 = 3;
                c6361NCk = new C6361NCk(obj2, sen, str2, str, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6361NCk, c6437NGfA00) == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (r12 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r12;
                    if (c6437NGfA00.$t == 23) {
                        int i7 = c6437NGfA00.A00;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i7 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r12, 23);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r12, 23);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r12, 23);
                }
                obj = c6437NGfA00.A04;
                r1 = 1HI.A02;
                int i8 = c6437NGfA00.A00;
                i = 1;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A01;
                str = this.A02;
                obj2 = this.A00;
                str2 = this.A03;
                i2 = 4;
                c6361NCk = new C6361NCk(obj2, sen, str2, str, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6361NCk, c6437NGfA00) == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case 3:
                if (r12 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r12;
                    if (c6437NGfA00.$t == 24) {
                        int i9 = c6437NGfA00.A00;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i9 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r12, 24);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r12, 24);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r12, 24);
                }
                obj = c6437NGfA00.A04;
                r1 = 1HI.A02;
                int i10 = c6437NGfA00.A00;
                i = 1;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A01;
                str = this.A02;
                obj2 = this.A00;
                str2 = this.A03;
                i2 = 5;
                c6361NCk = new C6361NCk(obj2, sen, str2, str, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6361NCk, c6437NGfA00) == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            default:
                if (r12 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r12;
                    if (c6437NGfA00.$t == 29) {
                        int i11 = c6437NGfA00.A00;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i11 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r12, 29);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r12, 29);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r12, 29);
                }
                obj = c6437NGfA00.A04;
                r1 = 1HI.A02;
                int i12 = c6437NGfA00.A00;
                i = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A01;
                str = this.A02;
                obj2 = this.A00;
                str2 = this.A03;
                i2 = 6;
                c6361NCk = new C6361NCk(obj2, sen, str2, str, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6361NCk, c6437NGfA00) == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
        }
    }

    public C6355NCe(ImageAspectRatio imageAspectRatio, String str, String str2, Scg scg, int i) {
        this.$t = i;
        this.A01 = scg;
        this.A02 = str;
        this.A00 = imageAspectRatio;
        this.A03 = str2;
    }
}
