package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZg {
    public FbUserSession A00;
    public 19I A01;

    public static final MigColorScheme A00() {
        return 18m.A0H();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x0207  */
    /* JADX WARN: Code duplicated, block: B:117:0x022c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0235  */
    /* JADX WARN: Code duplicated, block: B:121:0x0250  */
    /* JADX WARN: Code duplicated, block: B:123:0x0262  */
    /* JADX WARN: Code duplicated, block: B:124:0x026b  */
    /* JADX WARN: Code duplicated, block: B:125:0x026d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0276  */
    /* JADX WARN: Code duplicated, block: B:127:0x027f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0142  */
    /* JADX WARN: Code duplicated, block: B:77:0x0156  */
    /* JADX WARN: Code duplicated, block: B:83:0x0174  */
    /* JADX WARN: Code duplicated, block: B:85:0x0184  */
    public Drawable A01(Context context, int i, int i2) {
        Drawable drawableA00;
        Drawable drawableA02;
        int iCzP;
        if (i == 9) {
            drawableA00 = InterfaceC6752NTz.A00(context, (InterfaceC6752NTz) 19I.A0F(this.A01), ady.AGv);
            if (drawableA00 == null) {
                throw 001.A0Q("Required value was null.");
            }
        } else {
            if (i != 11) {
                if (i == 14) {
                    drawableA00 = InterfaceC6752NTz.A00(context, (InterfaceC6752NTz) 19I.A0F(this.A01), ady.AIi);
                    if (drawableA00 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                } else if (i == 20) {
                    drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.A76, EnumC4248MHx.SIZE_24, EnumC4250MHz.OUTLINE);
                    if (drawableA00 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                } else if (i == 22) {
                    drawableA00 = InterfaceC6752NTz.A00(context, (InterfaceC6752NTz) 19I.A0F(this.A01), ady.AIi);
                    if (drawableA00 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                } else if (i == 33) {
                    drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.AGv, EnumC4248MHx.SIZE_20, EnumC4250MHz.FILLED);
                    if (drawableA00 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                } else if (i == 55) {
                    drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.AKE, EnumC4248MHx.SIZE_16, EnumC4250MHz.FILLED);
                    if (drawableA00 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                } else if (i == 44) {
                    drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.A8U, EnumC4248MHx.SIZE_16, EnumC4250MHz.FILLED);
                    if (drawableA00 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                } else if (i == 45) {
                    drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.A78, EnumC4248MHx.SIZE_16, EnumC4250MHz.FILLED);
                    if (drawableA00 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                } else if (i == 47) {
                    drawableA02 = context.getDrawable(2132542661);
                    if (drawableA02 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                } else if (i != 48) {
                    switch (i) {
                        case 0:
                            drawableA00 = InterfaceC6752NTz.A00(context, (InterfaceC6752NTz) 19I.A0F(this.A01), ady.A5t);
                            if (drawableA00 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            break;
                        case TonePalette.NEUTRAL /* 1 */:
                            drawableA00 = InterfaceC6752NTz.A00(context, (InterfaceC6752NTz) 19I.A0F(this.A01), ady.A2o);
                            if (drawableA00 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.AGv, EnumC4248MHx.SIZE_12, EnumC4250MHz.FILLED);
                            if (drawableA00 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            break;
                        case 3:
                            drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.AGv, EnumC4248MHx.SIZE_16, EnumC4250MHz.FILLED);
                            if (drawableA00 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            break;
                        case 4:
                            drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.AGv, EnumC4248MHx.SIZE_20, EnumC4250MHz.FILLED);
                            if (drawableA00 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            break;
                        case 5:
                            drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.A64, EnumC4248MHx.SIZE_20, EnumC4250MHz.FILLED);
                            if (drawableA00 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            break;
                        case 6:
                            drawableA00 = ((InterfaceC6752NTz) 19I.A0F(this.A01)).At8(context, ady.A60, EnumC4248MHx.SIZE_20, EnumC4250MHz.FILLED);
                            if (drawableA00 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            break;
                        case 7:
                            drawableA00 = InterfaceC6752NTz.A00(context, (InterfaceC6752NTz) 19I.A0F(this.A01), ady.A78);
                            if (drawableA00 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            break;
                        default:
                            throw 0SF.A05("Invalid icon type: ", i);
                    }
                } else {
                    drawableA02 = context.getDrawable(2132541667);
                    if (drawableA02 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                }
                return drawableA02;
            }
            drawableA00 = InterfaceC6752NTz.A00(context, (InterfaceC6752NTz) 19I.A0F(this.A01), ady.A0k);
            if (drawableA00 == null) {
                throw 001.A0Q("Required value was null.");
            }
        }
        if (i2 == 23) {
            iCzP = 18m.A0H().CzP();
        } else if (i2 == 32) {
            iCzP = 18m.A0H().AtX();
        } else if (i2 != 56) {
            switch (i2) {
                case 0:
                    iCzP = 18m.A0H().ChL();
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    iCzP = 18m.A0H().Cyd();
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    iCzP = 18m.A0H().DCs();
                    break;
                case 3:
                    iCzP = 18m.A0H().DFA();
                    break;
                case 4:
                    iCzP = 0;
                    break;
                case 5:
                    iCzP = 18m.A0H().B9f();
                    break;
                case 6:
                    iCzP = 18m.A0H().Bdp();
                    break;
                case 7:
                    iCzP = 18m.A0H().ChM();
                    break;
                case 8:
                    iCzP = 18m.A0H().Ccl();
                    break;
                case 9:
                    iCzP = 18m.A0H().Ch2();
                    break;
                case 10:
                    iCzP = 18m.A0H().Ch5();
                    break;
                case 11:
                    iCzP = 18m.A0H().CzP();
                    break;
                case 12:
                    iCzP = 18m.A0H().C4J();
                    break;
                case 13:
                    iCzP = 18m.A0H().Bxc();
                    break;
                default:
                    switch (i2) {
                        case 15:
                        case 19:
                            iCzP = 18m.A0H().C41();
                            break;
                        case 16:
                        case 18:
                            iCzP = 18m.A0H().AtX();
                            break;
                        case 17:
                            iCzP = 18m.A0H().BXA();
                            break;
                        case 20:
                            iCzP = 0;
                            break;
                        case 21:
                            iCzP = 18m.A0H().BpM();
                            break;
                        default:
                            switch (i2) {
                                case 25:
                                    iCzP = 18m.A0H().DFA();
                                    break;
                                case 26:
                                    iCzP = 18m.A0H().ChD();
                                    break;
                                case 27:
                                case 28:
                                    iCzP = 18m.A0H().ChL();
                                    break;
                                case 29:
                                    iCzP = 18m.A0H().B9f();
                                    break;
                                default:
                                    switch (i2) {
                                        case 34:
                                            iCzP = 18m.A0H().Cyd();
                                            break;
                                        case 35:
                                            iCzP = 18m.A0H().Ccl();
                                            break;
                                        case 36:
                                            iCzP = 18m.A0H().Ch2();
                                            break;
                                        default:
                                            switch (i2) {
                                                case 43:
                                                    iCzP = 18m.A0H().Cyd();
                                                    break;
                                                case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                                                    iCzP = 18m.A0H().AtX();
                                                    break;
                                                case 45:
                                                    iCzP = 18m.A0H().DL7();
                                                    break;
                                                case 46:
                                                    iCzP = 18m.A0H().AzA();
                                                    break;
                                                default:
                                                    throw 0SF.A05("Invalid color type: ", i2);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            iCzP = 18m.A0H().Cyd();
        }
        drawableA02 = 2KU.A02(18l.A0A(context), drawableA00, iCzP);
        if (drawableA02 == null) {
            throw 001.A0P();
        }
        return drawableA02;
    }
}
