package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: X.Lid, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2791Lid extends 1NX {
    public Integer A00;
    public Integer A01;
    public boolean A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f4  */
    public 1Jx render(2Gk r9) throws 0Up {
        3IL r0;
        Integer numValueOf;
        int iIntValue;
        int i;
        Integer num;
        Drawable drawableA02;
        boolean zDwR;
        int iIntValue2;
        Integer num2;
        Integer num3;
        int iIntValue3;
        csz.A0q(r9, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r9);
        int iIntValue4 = this.A00.intValue();
        try {
            if (iIntValue4 != 0) {
                numValueOf = null;
                if (iIntValue4 != 1) {
                    if (iIntValue4 == 2) {
                        r0 = 3IL.A0W;
                    } else if (iIntValue4 != 3) {
                        throw 18k.A1A();
                    }
                }
                iIntValue = this.A00.intValue();
                i = 0;
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        zDwR = ns1A00.DwR();
                        iIntValue2 = this.A01.intValue();
                        if (zDwR) {
                            if (iIntValue2 != 0) {
                                num3 = 0Rv.A0C;
                            } else if (iIntValue2 != 1) {
                                num3 = 0Rv.A0Y;
                            } else if (iIntValue2 != 2) {
                                throw 18k.A1A();
                            }
                            if (2 - num3.intValue() != 0) {
                                i = 2132476044;
                            } else {
                                i = 2132476042;
                            }
                        } else {
                            if (iIntValue2 != 0) {
                                num2 = 0Rv.A01;
                            } else if (iIntValue2 != 1) {
                                num2 = 0Rv.A0N;
                            } else if (iIntValue2 != 2) {
                                throw 18k.A1A();
                            }
                            if (1 - num2.intValue() != 0) {
                                i = 2132476045;
                            } else {
                                i = 2132476043;
                            }
                        }
                    } else if (iIntValue != 2) {
                        num = 0Rv.A0j;
                    } else {
                        if (iIntValue == 3) {
                            throw 18k.A1A();
                        }
                        iIntValue3 = this.A01.intValue();
                        if (iIntValue3 != 0 && iIntValue3 != 1) {
                            if (iIntValue3 == 2) {
                                throw 18k.A1A();
                            }
                            num = 0Rv.A0u;
                        }
                    }
                    r9.A09(-1963607132, 0);
                    drawableA02 = AbstractC5189MiZ.A02(r9, new NMI(i, 18, r9, numValueOf), new Object[]{numValueOf, Integer.valueOf(i)});
                    r9.A07();
                    if (drawableA02 != null) {
                        return new C3678Lwy(drawableA02, ImageView.ScaleType.FIT_CENTER, Fv4.A0V(2Jv.A0A(1Rt.A02, this.A02), r9, 2132019888));
                    }
                    return null;
                }
                num = 0Rv.A00;
                switch (num.intValue()) {
                    case 0:
                        i = 2132541666;
                        break;
                    case 5:
                        i = 2132476046;
                        break;
                    default:
                        i = 2132476049;
                        break;
                }
                r9.A09(-1963607132, 0);
                drawableA02 = AbstractC5189MiZ.A02(r9, new NMI(i, 18, r9, numValueOf), new Object[]{numValueOf, Integer.valueOf(i)});
                r9.A07();
                if (drawableA02 != null) {
                    return new C3678Lwy(drawableA02, ImageView.ScaleType.FIT_CENTER, Fv4.A0V(2Jv.A0A(1Rt.A02, this.A02), r9, 2132019888));
                }
                return null;
            }
            r0 = 3IL.A0h;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    zDwR = ns1A00.DwR();
                    iIntValue2 = this.A01.intValue();
                    if (zDwR) {
                        if (iIntValue2 != 0) {
                            num3 = 0Rv.A0C;
                        } else if (iIntValue2 != 1) {
                            num3 = 0Rv.A0Y;
                        } else if (iIntValue2 != 2) {
                            throw 18k.A1A();
                        }
                        if (2 - num3.intValue() != 0) {
                            i = 2132476044;
                        } else {
                            i = 2132476042;
                        }
                    } else {
                        if (iIntValue2 != 0) {
                            num2 = 0Rv.A01;
                        } else if (iIntValue2 != 1) {
                            num2 = 0Rv.A0N;
                        } else if (iIntValue2 != 2) {
                            throw 18k.A1A();
                        }
                        if (1 - num2.intValue() != 0) {
                            i = 2132476045;
                        } else {
                            i = 2132476043;
                        }
                    }
                } else if (iIntValue != 2) {
                    num = 0Rv.A0j;
                } else {
                    if (iIntValue == 3) {
                        throw 18k.A1A();
                    }
                    iIntValue3 = this.A01.intValue();
                    if (iIntValue3 != 0) {
                        if (iIntValue3 == 2) {
                            throw 18k.A1A();
                        }
                        num = 0Rv.A0u;
                    }
                }
                r9.A09(-1963607132, 0);
                drawableA02 = AbstractC5189MiZ.A02(r9, new NMI(i, 18, r9, numValueOf), new Object[]{numValueOf, Integer.valueOf(i)});
                r9.A07();
                if (drawableA02 != null) {
                    return new C3678Lwy(drawableA02, ImageView.ScaleType.FIT_CENTER, Fv4.A0V(2Jv.A0A(1Rt.A02, this.A02), r9, 2132019888));
                }
                return null;
            }
            num = 0Rv.A00;
            drawableA02 = AbstractC5189MiZ.A02(r9, new NMI(i, 18, r9, numValueOf), new Object[]{numValueOf, Integer.valueOf(i)});
            r9.A07();
            if (drawableA02 != null) {
                return new C3678Lwy(drawableA02, ImageView.ScaleType.FIT_CENTER, Fv4.A0V(2Jv.A0A(1Rt.A02, this.A02), r9, 2132019888));
            }
            return null;
        } catch (Throwable th) {
            r9.A07();
            throw th;
        }
        numValueOf = Integer.valueOf(AbstractC5250Mkc.A01(r0, ns1A00));
        iIntValue = this.A00.intValue();
        i = 0;
        switch (num.intValue()) {
            case 0:
                i = 2132541666;
                break;
            case 5:
                i = 2132476046;
                break;
            default:
                i = 2132476049;
                break;
        }
        r9.A09(-1963607132, 0);
    }
}
