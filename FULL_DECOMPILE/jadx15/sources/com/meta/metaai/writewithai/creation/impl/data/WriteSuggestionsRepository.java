package com.meta.metaai.writewithai.creation.impl.data;

import X.001;
import X.04M;
import X.04P;
import X.072;
import X.0iv;
import X.18k;
import X.1DJ;
import X.1G9;
import X.1GE;
import X.1HI;
import X.1bk;
import X.1cu;
import X.1dx;
import X.39B;
import X.3CK;
import X.3D3;
import X.5Bx;
import X.6Ca;
import X.7Mr;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.C4437MPm;
import X.C4739Mar;
import X.C4768MbL;
import X.C4803Mbu;
import X.C4846Mcd;
import X.C4914Mdj;
import X.C5114MhE;
import X.C5324MmT;
import X.C5702MuA;
import X.C6230N7i;
import X.C6434NGc;
import X.C6436NGe;
import X.InterfaceC6707NSb;
import X.InterfaceC6719NSn;
import X.InterfaceC6911Na2;
import X.InterfaceC6969Nay;
import X.M4F;
import X.MBD;
import X.MU1;
import X.NGL;
import X.NGa;
import X.NHT;
import X.NHo;
import X.NI6;
import X.NIK;
import X.NIL;
import X.NY1;
import X.NY2;
import X.NY3;
import X.NY4;
import X.QJa;
import X.Scg;
import X.aVo;
import X.afs;
import X.csz;
import X.fvE;
import X.hrK;
import X.hrL;
import android.app.Application;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class WriteSuggestionsRepository {
    public Application A00;
    public 0iv A01;
    public InterfaceC6707NSb A02;
    public C5324MmT A03;
    public WriteWithAINetworkService A04;

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    public static final Object A00(WriteSuggestionsRepository writeSuggestionsRepository, InterfaceC6719NSn interfaceC6719NSn, C4846Mcd c4846Mcd, C4846Mcd c4846Mcd2, String str, 5Bx r11) throws Exception {
        NGa nGa;
        Object obj;
        Object obj2;
        if (r11 instanceof NGa) {
            nGa = (NGa) r11;
            if (nGa.$t == 11) {
                int i = nGa.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGa.A00 = i - Integer.MIN_VALUE;
                } else {
                    nGa = new NGa(writeSuggestionsRepository, r11, 11);
                }
            } else {
                nGa = new NGa(writeSuggestionsRepository, r11, 11);
            }
        } else {
            nGa = new NGa(writeSuggestionsRepository, r11, 11);
        }
        Object objA04 = nGa.A05;
        1HI r3 = 1HI.A02;
        int i2 = nGa.A00;
        if (i2 == 0) {
            04M.A01(objA04);
            WriteWithAINetworkService writeWithAINetworkService = writeSuggestionsRepository.A04;
            nGa.A01 = c4846Mcd;
            nGa.A02 = null;
            nGa.A03 = null;
            nGa.A04 = c4846Mcd2;
            nGa.A00 = 1;
            objA04 = writeWithAINetworkService.A04(interfaceC6719NSn, c4846Mcd, str, nGa);
            obj2 = c4846Mcd;
            obj = c4846Mcd2;
            if (objA04 == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            Object obj3 = nGa.A04;
            Object obj4 = nGa.A01;
            04M.A01(objA04);
            obj2 = obj4;
            obj = obj3;
        }
        return new hrK(7, obj2, AbstractC1601L6u.A0h(new NIL(writeSuggestionsRepository, null, 23), objA04), obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    public static final 1HI A01(WriteSuggestionsRepository writeSuggestionsRepository, 5Bx r15) {
        NGL ngl;
        if (r15 instanceof NGL) {
            ngl = (NGL) r15;
            if (ngl.$t == 3) {
                int i = ngl.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngl.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngl = new NGL(writeSuggestionsRepository, r15, 3);
                }
            } else {
                ngl = new NGL(writeSuggestionsRepository, r15, 3);
            }
        } else {
            ngl = new NGL(writeSuggestionsRepository, r15, 3);
        }
        Object objA00 = ngl.A03;
        1HI r7 = 1HI.A02;
        int i2 = ngl.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            return null;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                04M.A01(objA00);
                if (objA00 != null) {
                    InterfaceC6707NSb interfaceC6707NSb = writeSuggestionsRepository.A02;
                    csz.A0q(interfaceC6707NSb, 1);
                    1DJ.A06(interfaceC6707NSb, 131279);
                    throw 001.A0U("getMediaUrl");
                }
            } else if (i2 == 3) {
                04M.A01(objA00);
                if (objA00 != null) {
                    throw 001.A0U("getStoryReference");
                }
            } else {
                if (i2 != 4) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
                if (objA00 != null) {
                    throw 001.A0U("getMediaUrl");
                }
            }
            return null;
        }
        Collection collection = (Collection) ngl.A09;
        Iterator it = (Iterator) ngl.A06;
        Collection collection2 = (Collection) ngl.A05;
        Object obj = ngl.A04;
        Object obj2 = ngl.A01;
        04M.A01(objA00);
        do {
            if (objA00 == null) {
                objA00 = "";
            }
            collection.add(objA00);
            collection = collection2;
            if (!it.hasNext()) {
                throw 001.A0U("getMediaType");
            }
            String str = (String) it.next();
            aVo avo = aVo.A00;
            ngl.A01 = obj2;
            ngl.A02 = null;
            ngl.A04 = obj;
            ngl.A05 = collection2;
            ngl.A06 = it;
            ngl.A07 = null;
            ngl.A08 = null;
            ngl.A09 = collection2;
            ngl.A00 = 1;
            3CK r0 = 1GE.A00;
            objA00 = 1G9.A00(ngl, 7Mr.A01, new NI6(avo, writeSuggestionsRepository, str, null, 5));
        } while (objA00 != r7);
        return r7;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x014b  */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0157  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0182  */
    /* JADX WARN: Code duplicated, block: B:81:0x0185 A[PHI: r5
      0x0185: PHI (r5v13 java.util.ArrayList) = (r5v10 java.util.ArrayList), (r5v15 java.util.ArrayList) binds: [B:70:0x014d, B:90:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x018e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0192  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ae  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x004b, please report this as an issue */
    public final Object A02(InterfaceC6719NSn interfaceC6719NSn, C4846Mcd c4846Mcd, String str, 5Bx r16) throws Exception {
        C6434NGc c6434NGc;
        8Jm r5;
        InterfaceC6969Nay interfaceC6969NayDfV;
        String strCHb;
        String id;
        C5324MmT c5324MmT;
        ArrayList arrayListA02;
        String strBdh;
        String strCHc;
        String strDLA;
        String strCHb2;
        String strCHc2;
        String strBdh2;
        String strCHb3;
        NY1 ny1CuF;
        NY1 ny1CuF2;
        ImmutableList<String> immutableListDC9;
        ImmutableList immutableListDC10;
        NY2 ny2DQP;
        if (r16 instanceof C6434NGc) {
            c6434NGc = (C6434NGc) r16;
            if (c6434NGc.$t == 7) {
                int i = c6434NGc.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6434NGc.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6434NGc = new C6434NGc(this, r16, 7);
                }
            } else {
                c6434NGc = new C6434NGc(this, r16, 7);
            }
        } else {
            c6434NGc = new C6434NGc(this, r16, 7);
        }
        Object objA01 = c6434NGc.A06;
        1HI r4 = 1HI.A02;
        int i2 = c6434NGc.A00;
        boolean zBDf = true;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC6719NSn = (InterfaceC6719NSn) c6434NGc.A03;
                str = (String) c6434NGc.A02;
                c4846Mcd = (C4846Mcd) c6434NGc.A01;
                04M.A01(objA01);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
            }
            r5 = (afs) objA01;
            if (r5 instanceof 8Jm) {
                interfaceC6969NayDfV = ((NY3) r5.A00).DfV();
                strCHb = null;
                if (interfaceC6969NayDfV != null || (ny2DQP = interfaceC6969NayDfV.DQP()) == null) {
                    id = null;
                } else {
                    id = ny2DQP.getId();
                }
                c5324MmT = this.A03;
                if (interfaceC6969NayDfV != null) {
                    C5324MmT.A02(c5324MmT, "query_end");
                    strCHb2 = interfaceC6969NayDfV.CHb();
                    if (strCHb2 == null) {
                        strCHb2 = "unknown";
                    }
                    C5324MmT.A04(c5324MmT, "request_id", strCHb2);
                    strCHc2 = interfaceC6969NayDfV.CHc();
                    if (strCHc2 == null) {
                        strCHc2 = "unknown";
                    }
                    C5324MmT.A04(c5324MmT, "response_id", strCHc2);
                    C5324MmT.A02(c5324MmT, "query_first_chunk_received");
                    strBdh2 = interfaceC6969NayDfV.Bdh();
                    if (strBdh2 != null) {
                        C5324MmT.A04(c5324MmT, "error_message", strBdh2);
                        C5324MmT.A00(c5324MmT);
                        C5324MmT.A05(c5324MmT, "error_message", strBdh2);
                        C5324MmT.A01(c5324MmT);
                    }
                    C5324MmT.A03(c5324MmT, "query_end");
                    strCHb3 = interfaceC6969NayDfV.CHb();
                    if (strCHb3 == null) {
                        strCHb3 = "unknown";
                    }
                    C5324MmT.A05(c5324MmT, "request_id", strCHb3);
                    String strCHc3 = interfaceC6969NayDfV.CHc();
                    C5324MmT.A05(c5324MmT, "response_id", strCHc3 != null ? strCHc3 : "unknown");
                    C5324MmT.A03(c5324MmT, "query_first_chunk_received");
                    ny1CuF = interfaceC6969NayDfV.CuF();
                    if (ny1CuF != null || (immutableListDC10 = ny1CuF.DC9()) == null || immutableListDC10.isEmpty()) {
                        C5324MmT.A04(c5324MmT, "error_message", "empty_response");
                        C5324MmT.A05(c5324MmT, "error_message", "empty_response");
                        C5324MmT.A00(c5324MmT);
                        C5324MmT.A01(c5324MmT);
                    }
                    ny1CuF2 = interfaceC6969NayDfV.CuF();
                    if (ny1CuF2 != null || (immutableListDC9 = ny1CuF2.DC9()) == null) {
                        arrayListA02 = QJa.A00;
                        if (interfaceC6969NayDfV == null) {
                            strBdh = null;
                        }
                    } else {
                        arrayListA02 = 39B.A02(immutableListDC9);
                        for (String str2 : immutableListDC9) {
                            csz.A0p(str2);
                            arrayListA02.add(new C4768MbL(str2, id));
                        }
                    }
                    strBdh = interfaceC6969NayDfV.Bdh();
                    zBDf = interfaceC6969NayDfV.BDf();
                } else {
                    arrayListA02 = QJa.A00;
                    if (interfaceC6969NayDfV == null) {
                        strBdh = null;
                    } else {
                        strBdh = interfaceC6969NayDfV.Bdh();
                        zBDf = interfaceC6969NayDfV.BDf();
                    }
                }
                C5114MhE c5114MhE = new C5114MhE(strBdh, zBDf);
                if (interfaceC6969NayDfV != null) {
                    strCHb = interfaceC6969NayDfV.CHb();
                    strCHc = interfaceC6969NayDfV.CHc();
                    strDLA = interfaceC6969NayDfV.DLA();
                } else {
                    strCHc = null;
                    strDLA = null;
                }
                C4803Mbu c4803Mbu = new C4803Mbu();
                c4803Mbu.A04 = arrayListA02;
                c4803Mbu.A00 = c5114MhE;
                c4803Mbu.A01 = strCHb;
                c4803Mbu.A02 = strCHc;
                c4803Mbu.A03 = strDLA;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r5 = AbstractC1600L6t.A0e(c4803Mbu);
            } else if (!(r5 instanceof M4F)) {
                throw 18k.A1A();
            }
            if (r5 instanceof 8Jm) {
                return r5.A00;
            }
            if (r5 instanceof M4F) {
                throw 18k.A1A();
            }
            QJa qJa = QJa.A00;
            C5114MhE c5114MhE2 = new C5114MhE(null, true);
            C4803Mbu c4803Mbu2 = new C4803Mbu();
            c4803Mbu2.A04 = qJa;
            c4803Mbu2.A00 = c5114MhE2;
            c4803Mbu2.A01 = null;
            c4803Mbu2.A02 = null;
            c4803Mbu2.A03 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c4803Mbu2;
        }
        04M.A01(objA01);
        this.A03.A06();
        c6434NGc.A01 = c4846Mcd;
        c6434NGc.A02 = str;
        c6434NGc.A03 = interfaceC6719NSn;
        c6434NGc.A04 = null;
        c6434NGc.A00 = 1;
        objA01 = A01(this, c6434NGc);
        if (objA01 == r4) {
            return r4;
        }
        C4846Mcd c4846Mcd2 = (C4846Mcd) objA01;
        WriteWithAINetworkService writeWithAINetworkService = this.A04;
        C4846Mcd c4846Mcd3 = c4846Mcd2;
        if (c4846Mcd2 == null) {
            c4846Mcd3 = c4846Mcd;
        }
        c6434NGc.A01 = null;
        c6434NGc.A02 = null;
        c6434NGc.A03 = null;
        c6434NGc.A04 = null;
        c6434NGc.A05 = c4846Mcd2;
        c6434NGc.A00 = 2;
        objA01 = writeWithAINetworkService.A03(interfaceC6719NSn, c4846Mcd3, str, c6434NGc);
        if (objA01 == r4) {
            return r4;
        }
        r5 = (afs) objA01;
        if (r5 instanceof 8Jm) {
            interfaceC6969NayDfV = ((NY3) r5.A00).DfV();
            strCHb = null;
            if (interfaceC6969NayDfV != null) {
                id = null;
            } else {
                id = null;
            }
            c5324MmT = this.A03;
            if (interfaceC6969NayDfV != null) {
                C5324MmT.A02(c5324MmT, "query_end");
                strCHb2 = interfaceC6969NayDfV.CHb();
                if (strCHb2 == null) {
                    strCHb2 = "unknown";
                }
                C5324MmT.A04(c5324MmT, "request_id", strCHb2);
                strCHc2 = interfaceC6969NayDfV.CHc();
                if (strCHc2 == null) {
                    strCHc2 = "unknown";
                }
                C5324MmT.A04(c5324MmT, "response_id", strCHc2);
                C5324MmT.A02(c5324MmT, "query_first_chunk_received");
                strBdh2 = interfaceC6969NayDfV.Bdh();
                if (strBdh2 != null) {
                    C5324MmT.A04(c5324MmT, "error_message", strBdh2);
                    C5324MmT.A00(c5324MmT);
                    C5324MmT.A05(c5324MmT, "error_message", strBdh2);
                    C5324MmT.A01(c5324MmT);
                }
                C5324MmT.A03(c5324MmT, "query_end");
                strCHb3 = interfaceC6969NayDfV.CHb();
                if (strCHb3 == null) {
                    strCHb3 = "unknown";
                }
                C5324MmT.A05(c5324MmT, "request_id", strCHb3);
                String strCHc4 = interfaceC6969NayDfV.CHc();
                C5324MmT.A05(c5324MmT, "response_id", strCHc4 != null ? strCHc4 : "unknown");
                C5324MmT.A03(c5324MmT, "query_first_chunk_received");
                ny1CuF = interfaceC6969NayDfV.CuF();
                if (ny1CuF != null) {
                    C5324MmT.A04(c5324MmT, "error_message", "empty_response");
                    C5324MmT.A05(c5324MmT, "error_message", "empty_response");
                    C5324MmT.A00(c5324MmT);
                    C5324MmT.A01(c5324MmT);
                } else {
                    C5324MmT.A04(c5324MmT, "error_message", "empty_response");
                    C5324MmT.A05(c5324MmT, "error_message", "empty_response");
                    C5324MmT.A00(c5324MmT);
                    C5324MmT.A01(c5324MmT);
                }
                ny1CuF2 = interfaceC6969NayDfV.CuF();
                if (ny1CuF2 != null) {
                    arrayListA02 = QJa.A00;
                    if (interfaceC6969NayDfV == null) {
                        strBdh = null;
                    } else {
                        strBdh = interfaceC6969NayDfV.Bdh();
                        zBDf = interfaceC6969NayDfV.BDf();
                    }
                } else {
                    arrayListA02 = QJa.A00;
                    if (interfaceC6969NayDfV == null) {
                        strBdh = null;
                    } else {
                        strBdh = interfaceC6969NayDfV.Bdh();
                        zBDf = interfaceC6969NayDfV.BDf();
                    }
                }
            } else {
                arrayListA02 = QJa.A00;
                if (interfaceC6969NayDfV == null) {
                    strBdh = null;
                } else {
                    strBdh = interfaceC6969NayDfV.Bdh();
                    zBDf = interfaceC6969NayDfV.BDf();
                }
            }
            C5114MhE c5114MhE3 = new C5114MhE(strBdh, zBDf);
            if (interfaceC6969NayDfV != null) {
                strCHb = interfaceC6969NayDfV.CHb();
                strCHc = interfaceC6969NayDfV.CHc();
                strDLA = interfaceC6969NayDfV.DLA();
            } else {
                strCHc = null;
                strDLA = null;
            }
            C4803Mbu c4803Mbu3 = new C4803Mbu();
            c4803Mbu3.A04 = arrayListA02;
            c4803Mbu3.A00 = c5114MhE3;
            c4803Mbu3.A01 = strCHb;
            c4803Mbu3.A02 = strCHc;
            c4803Mbu3.A03 = strDLA;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r5 = AbstractC1600L6t.A0e(c4803Mbu3);
        } else if (!(r5 instanceof M4F)) {
            throw 18k.A1A();
        }
        if (r5 instanceof 8Jm) {
            return r5.A00;
        }
        if (r5 instanceof M4F) {
            throw 18k.A1A();
        }
        QJa qJa2 = QJa.A00;
        C5114MhE c5114MhE4 = new C5114MhE(null, true);
        C4803Mbu c4803Mbu4 = new C4803Mbu();
        c4803Mbu4.A04 = qJa2;
        c4803Mbu4.A00 = c5114MhE4;
        c4803Mbu4.A01 = null;
        c4803Mbu4.A02 = null;
        c4803Mbu4.A03 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4803Mbu4;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d2  */
    public final Object A03(InterfaceC6719NSn interfaceC6719NSn, C4846Mcd c4846Mcd, String str, 5Bx r19) throws Exception {
        C6434NGc c6434NGc;
        InterfaceC6719NSn interfaceC6719NSn2 = interfaceC6719NSn;
        String str2 = str;
        C4846Mcd c4846Mcd2 = c4846Mcd;
        if (r19 instanceof C6434NGc) {
            c6434NGc = (C6434NGc) r19;
            if (c6434NGc.$t == 8) {
                int i = c6434NGc.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6434NGc.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6434NGc = new C6434NGc(this, r19, 8);
                }
            } else {
                c6434NGc = new C6434NGc(this, r19, 8);
            }
        } else {
            c6434NGc = new C6434NGc(this, r19, 8);
        }
        Object objA01 = c6434NGc.A06;
        1HI r5 = 1HI.A02;
        int i2 = c6434NGc.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC6719NSn2 = (InterfaceC6719NSn) c6434NGc.A03;
                str2 = (String) c6434NGc.A02;
                c4846Mcd2 = (C4846Mcd) c6434NGc.A01;
                04M.A01(objA01);
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
            }
            return AbstractC1601L6u.A0g(new NHo(this, (5Bx) null, 32), NIK.A00(this, new fvE(new NHT(this, null, 9), new 6Ca(new NHT(this, null, 8), (Scg) objA01, 1), 76), 18));
        }
        04M.A01(objA01);
        c6434NGc.A01 = c4846Mcd2;
        c6434NGc.A02 = str2;
        c6434NGc.A03 = interfaceC6719NSn2;
        c6434NGc.A04 = null;
        c6434NGc.A00 = 1;
        objA01 = A01(this, c6434NGc);
        if (objA01 == r5) {
            return r5;
        }
        C4846Mcd c4846Mcd3 = (C4846Mcd) objA01;
        if (c4846Mcd2.A0L) {
            C6434NGc.A01(c6434NGc, 2);
            objA01 = A00(this, interfaceC6719NSn2, c4846Mcd2, c4846Mcd3, str2, c6434NGc);
            if (objA01 == r5) {
                return r5;
            }
        } else {
            C6434NGc.A01(c6434NGc, 3);
            WriteWithAINetworkService writeWithAINetworkService = this.A04;
            csz.A0q(str2, 1);
            csz.A0f(interfaceC6719NSn2);
            04P r8 = GraphQlCallInput.A02;
            072 r7 = null;
            C4437MPm c4437MPm = c4846Mcd2.A02;
            1bk r1 = WriteWithAINetworkService.A00(interfaceC6719NSn2, c4437MPm);
            if (r1 != null) {
                r7 = r8.A02();
                AbstractC1600L6t.A1Q(r7, r1, "context");
            }
            String str3 = c4437MPm.A02;
            if (r7 == null) {
                r7 = r8.A02();
            }
            072.A00(r7, str3, "initial_content");
            072.A00(r7, Integer.valueOf(c4846Mcd2.A00), "output_quantity");
            C4846Mcd.A00(r7, interfaceC6719NSn2, c4846Mcd2, str2);
            try {
                Object objA13 = AbstractC1602L6v.A13(C4914Mdj.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAISuggestionsStreamMutation.BuilderForInput");
                C5702MuA c5702MuA = (C5702MuA) objA13;
                GraphQlQueryParamSet.A00(r7, c5702MuA.A01, "input");
                1dx r2 = C5702MuA.A00(c5702MuA);
                r2.A06(0L);
                if (c4846Mcd2.A0I) {
                    ((3D3) r2).A07 = 1cu.A03;
                }
                objA01 = new hrK(8, c4846Mcd2, AbstractC1601L6u.A0h(new NIL(this, null, 24), new hrL(MU1.A00(writeWithAINetworkService.A02, r2), 21)), c4846Mcd3);
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        }
        return AbstractC1601L6u.A0g(new NHo(this, (5Bx) null, 32), NIK.A00(this, new fvE(new NHT(this, null, 9), new 6Ca(new NHT(this, null, 8), (Scg) objA01, 1), 76), 18));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    public final Object A04(C4846Mcd c4846Mcd, 5Bx r9) throws Exception {
        C6436NGe c6436NGeA00;
        if (r9 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r9;
            if (c6436NGeA00.$t == 30) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r9, 30);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r9, 30);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r9, 30);
        }
        Object objA05 = c6436NGeA00.A02;
        1HI r2 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA05);
            WriteWithAINetworkService writeWithAINetworkService = this.A04;
            C6436NGe.A02(c6436NGeA00);
            objA05 = writeWithAINetworkService.A05(c4846Mcd, c6436NGeA00);
            if (objA05 == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA05);
        }
        8Jm r3 = (afs) objA05;
        if (r3 instanceof 8Jm) {
            ImmutableList<InterfaceC6911Na2> immutableListDh7 = ((NY4) r3.A00).Dh7();
            ArrayList arrayListA02 = 39B.A02(immutableListDh7);
            for (InterfaceC6911Na2 interfaceC6911Na2 : immutableListDh7) {
                String promptText = interfaceC6911Na2.getPromptText();
                if (promptText == null) {
                    promptText = "";
                }
                String strCcM = interfaceC6911Na2.CcM();
                String strCcK = interfaceC6911Na2.CcK();
                MBD mbd = MBD.SUGGESTED_PROMPT;
                C6230N7i c6230N7i = new C6230N7i();
                c6230N7i.A03 = promptText;
                c6230N7i.A01 = strCcM;
                c6230N7i.A02 = strCcK;
                c6230N7i.A00 = mbd;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA02.add(c6230N7i);
            }
            C4739Mar c4739Mar = new C4739Mar();
            c4739Mar.A00 = arrayListA02;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r3 = AbstractC1600L6t.A0e(c4739Mar);
        } else if (!(r3 instanceof M4F)) {
            throw 18k.A1A();
        }
        if (r3 instanceof 8Jm) {
            return r3.A00;
        }
        if (!(r3 instanceof M4F)) {
            throw 18k.A1A();
        }
        QJa qJa = QJa.A00;
        C4739Mar c4739Mar2 = new C4739Mar();
        c4739Mar2.A00 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4739Mar2;
    }
}
