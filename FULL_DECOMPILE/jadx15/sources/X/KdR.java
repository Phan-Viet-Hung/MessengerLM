package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdR implements Scg {
    public final int $t;
    public final Object A00;

    public KdR(Scg scg, int i) {
        this.$t = i;
        this.A00 = scg;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f4 A[RETURN] */
    public Object collect(Sen sen, 5Bx r8) {
        KeK keK;
        Object obj;
        1HI r5;
        Scg scg;
        int i;
        KdY fs4;
        switch (this.$t) {
            case 0:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 0) {
                        int i2 = keK.A00;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i2 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 0);
                        }
                    } else {
                        keK = new KeK(this, r8, 0);
                    }
                } else {
                    keK = new KeK(this, r8, 0);
                }
                obj = keK.A04;
                r5 = 1HI.A02;
                int i3 = keK.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                i = 21;
                fs4 = new KdY(sen, i);
                KeK.A01(keK);
                if (scg.collect(fs4, keK) == r5) {
                    return r5;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 1) {
                        int i4 = keK.A00;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i4 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 1);
                        }
                    } else {
                        keK = new KeK(this, r8, 1);
                    }
                } else {
                    keK = new KeK(this, r8, 1);
                }
                obj = keK.A04;
                r5 = 1HI.A02;
                int i5 = keK.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                fs4 = new fS4(sen, 1);
                KeK.A01(keK);
                if (scg.collect(fs4, keK) == r5) {
                    return r5;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 2) {
                        int i6 = keK.A00;
                        if ((i6 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i6 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 2);
                        }
                    } else {
                        keK = new KeK(this, r8, 2);
                    }
                } else {
                    keK = new KeK(this, r8, 2);
                }
                obj = keK.A04;
                r5 = 1HI.A02;
                int i7 = keK.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                i = 24;
                fs4 = new KdY(sen, i);
                KeK.A01(keK);
                if (scg.collect(fs4, keK) == r5) {
                    return r5;
                }
                return Unit.INSTANCE;
            default:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 15) {
                        int i8 = keK.A00;
                        if ((i8 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i8 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 15);
                        }
                    } else {
                        keK = new KeK(this, r8, 15);
                    }
                } else {
                    keK = new KeK(this, r8, 15);
                }
                obj = keK.A04;
                r5 = 1HI.A02;
                int i9 = keK.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                i = 72;
                fs4 = new KdY(sen, i);
                KeK.A01(keK);
                if (scg.collect(fs4, keK) == r5) {
                    return r5;
                }
                return Unit.INSTANCE;
        }
    }
}
