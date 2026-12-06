package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdT implements Sen {
    public final /* synthetic */ String A00;
    public final /* synthetic */ Sen A01;

    public KdT(String str, Sen sen) {
        this.A00 = str;
        this.A01 = sen;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c  */
    /* JADX WARN: Code duplicated, block: B:83:0x014f  */
    /* JADX WARN: Code duplicated, block: B:88:0x015b  */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r17) throws 0Up {
        JFc jFcD7Q;
        Integer num;
        int iIntValue;
        InterfaceC0622Kmn interfaceC0622Kmn;
        Irw irx;
        JFd jFdBR3;
        Integer num2;
        JFd jFdBR4;
        Integer num3;
        InterfaceC1233Kwq interfaceC1233KwqDg2;
        KHP khp = (KHP) obj;
        Object objCue = khp.A00.Cue();
        if (objCue != null || khp.A01 != null) {
            Throwable th = khp.A01;
            if (th != null) {
                0sS.A0H("OpaliteService", 0SF.A0b("live query failed for thread=", this.A00), th);
            } else {
                InterfaceC1234Kwr interfaceC1234Kwr = (InterfaceC1234Kwr) ((4YK) objCue);
                Iow iow = null;
                InterfaceC1561L5c interfaceC1561L5cAv1 = (interfaceC1234Kwr == null || (interfaceC1233KwqDg2 = interfaceC1234Kwr.Dg2()) == null) ? null : interfaceC1233KwqDg2.Av1();
                Sen sen = this.A01;
                if (interfaceC1561L5cAv1 != null) {
                    String id = interfaceC1561L5cAv1.getId();
                    if (id != null && (jFcD7Q = interfaceC1561L5cAv1.D7Q()) != null) {
                        int iOrdinal = jFcD7Q.ordinal();
                        if (iOrdinal == 2) {
                            num = 0Rv.A00;
                        } else if (iOrdinal == 3) {
                            num = 0Rv.A01;
                        } else if (iOrdinal == 1) {
                            num = 0Rv.A0C;
                        }
                        L3D l3dCZP = interfaceC1561L5cAv1.CZP();
                        if (l3dCZP == null) {
                            iIntValue = num.intValue();
                            if (iIntValue == 1) {
                                0sS.A0E("OpaliteService", 0SF.A0b("READY action object missing/unrecognized payload; dropping id=", id));
                            } else {
                                if (iIntValue == 0 && iIntValue != 2) {
                                    throw 18k.A1A();
                                }
                                interfaceC0622Kmn = KMy.A00;
                                JFb jFbBFI = interfaceC1561L5cAv1.BFI();
                                String strName = jFbBFI != null ? jFbBFI.name() : null;
                                iow = new Iow();
                                iow.A03 = id;
                                iow.A01 = num;
                                iow.A02 = strName;
                                iow.A00 = interfaceC0622Kmn;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        } else {
                            InterfaceC1232Kwp interfaceC1232KwpAMD = l3dCZP.AMD();
                            if (interfaceC1232KwpAMD != null) {
                                InterfaceC1560L5b interfaceC1560L5bCcJ = interfaceC1232KwpAMD.CcJ();
                                if (interfaceC1560L5bCcJ != null) {
                                    String strDJW = interfaceC1560L5bCcJ.DJW();
                                    if (strDJW != null && (jFdBR4 = interfaceC1560L5bCcJ.BR3()) != null) {
                                        int iOrdinal2 = jFdBR4.ordinal();
                                        if (iOrdinal2 == 2) {
                                            num3 = 0Rv.A00;
                                        } else if (iOrdinal2 == 1) {
                                            num3 = 0Rv.A01;
                                        }
                                        JFe jFeBu4 = interfaceC1560L5bCcJ.Bu4();
                                        String strName2 = jFeBu4 != null ? jFeBu4.name() : null;
                                        String strBQq = interfaceC1560L5bCcJ.BQq();
                                        Iox iox = new Iox();
                                        iox.A03 = strDJW;
                                        iox.A02 = strName2;
                                        iox.A00 = num3;
                                        iox.A01 = strBQq;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        irx = new Irw();
                                        irx.A00 = iox;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        interfaceC0622Kmn = (InterfaceC0622Kmn) irx;
                                        JFb jFbBFI2 = interfaceC1561L5cAv1.BFI();
                                        if (jFbBFI2 != null) {
                                        }
                                        iow = new Iow();
                                        iow.A03 = id;
                                        iow.A01 = num;
                                        iow.A02 = strName;
                                        iow.A00 = interfaceC0622Kmn;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                }
                                iIntValue = num.intValue();
                                if (iIntValue == 1) {
                                    if (iIntValue == 0) {
                                    }
                                    interfaceC0622Kmn = KMy.A00;
                                    JFb jFbBFI3 = interfaceC1561L5cAv1.BFI();
                                    if (jFbBFI3 != null) {
                                    }
                                    iow = new Iow();
                                    iow.A03 = id;
                                    iow.A01 = num;
                                    iow.A02 = strName;
                                    iow.A00 = interfaceC0622Kmn;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    0sS.A0E("OpaliteService", 0SF.A0b("READY action object missing/unrecognized payload; dropping id=", id));
                                }
                            } else {
                                L3C l3cAMC = l3dCZP.AMC();
                                if (l3cAMC != null) {
                                    ImmutableList<InterfaceC1559L5a> immutableListCcN = l3cAMC.CcN();
                                    ArrayList arrayListA0z = 001.A0z();
                                    for (InterfaceC1559L5a interfaceC1559L5a : immutableListCcN) {
                                        String strDJW2 = interfaceC1559L5a.DJW();
                                        if (strDJW2 != null && (jFdBR3 = interfaceC1559L5a.BR3()) != null) {
                                            int iOrdinal3 = jFdBR3.ordinal();
                                            if (iOrdinal3 == 2) {
                                                num2 = 0Rv.A00;
                                            } else if (iOrdinal3 == 1) {
                                                num2 = 0Rv.A01;
                                            }
                                            JFe jFeBu5 = interfaceC1559L5a.Bu4();
                                            String strName3 = jFeBu5 != null ? jFeBu5.name() : null;
                                            String strBQq2 = interfaceC1559L5a.BQq();
                                            Iox iox2 = new Iox();
                                            iox2.A03 = strDJW2;
                                            iox2.A02 = strName3;
                                            iox2.A00 = num2;
                                            iox2.A01 = strBQq2;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0z.add(iox2);
                                        }
                                    }
                                    if (!arrayListA0z.isEmpty()) {
                                        String strC8T = l3cAMC.C8T();
                                        irx = new Irx();
                                        ((Irx) irx).A00 = strC8T;
                                        ((Irx) irx).A01 = arrayListA0z;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        interfaceC0622Kmn = (InterfaceC0622Kmn) irx;
                                        JFb jFbBFI4 = interfaceC1561L5cAv1.BFI();
                                        if (jFbBFI4 != null) {
                                        }
                                        iow = new Iow();
                                        iow.A03 = id;
                                        iow.A01 = num;
                                        iow.A02 = strName;
                                        iow.A00 = interfaceC0622Kmn;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                }
                                iIntValue = num.intValue();
                                if (iIntValue == 1) {
                                    if (iIntValue == 0) {
                                    }
                                    interfaceC0622Kmn = KMy.A00;
                                    JFb jFbBFI5 = interfaceC1561L5cAv1.BFI();
                                    if (jFbBFI5 != null) {
                                    }
                                    iow = new Iow();
                                    iow.A03 = id;
                                    iow.A01 = num;
                                    iow.A02 = strName;
                                    iow.A00 = interfaceC0622Kmn;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    0sS.A0E("OpaliteService", 0SF.A0b("READY action object missing/unrecognized payload; dropping id=", id));
                                }
                            }
                        }
                    }
                }
                Object objEmit = sen.emit(iow, r17);
                if (objEmit == 1HI.A02) {
                    return objEmit;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
