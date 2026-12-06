package com.meta.metaai.dropin.repository;

import X.001;
import X.002;
import X.04M;
import X.04P;
import X.072;
import X.0sS;
import X.18k;
import X.18n;
import X.1HI;
import X.1bk;
import X.1dx;
import X.4Lh;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7Bq;
import X.7Br;
import X.7Hy;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC5322MmR;
import X.C3925M4p;
import X.C3926M4q;
import X.C5668Mtc;
import X.C6436NGe;
import X.C6451NHy;
import X.HqD;
import X.InterfaceC6707NSb;
import X.InterfaceC6803NVy;
import X.InterfaceC6804NVz;
import X.InterfaceC6872NYp;
import X.InterfaceC6873NYq;
import X.InterfaceC6891NZi;
import X.Juw;
import X.KHX;
import X.LIJ;
import X.LIK;
import X.LIL;
import X.LIM;
import X.LIN;
import X.LIO;
import X.LIP;
import X.LIQ;
import X.LIR;
import X.LIS;
import X.LIT;
import X.LIU;
import X.LIV;
import X.LIW;
import X.LIX;
import X.LIY;
import X.LIZ;
import X.M4F;
import X.MNR;
import X.MNS;
import X.MTM;
import X.MZv;
import X.NGO;
import X.NGZ;
import X.NW0;
import X.NWX;
import X.QJb;
import X.afs;
import X.bsq;
import X.cnf;
import X.csz;
import X.gcC;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DropInRepository {
    public Context A00;
    public InterfaceC6707NSb A01;
    public bsq A02;
    public MZv A03;

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static final Object A00(DropInRepository dropInRepository, String str, 5Bx r8) {
        boolean z;
        C6436NGe c6436NGeA00;
        if (r8 instanceof C6436NGe) {
            z = ((C6436NGe) r8).$t == 9;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r8;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(dropInRepository, r8, 9);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(dropInRepository, r8, 9);
        }
        Object objA05 = c6436NGeA00.A02;
        1HI r4 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA05);
                Context context = dropInRepository.A00;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C6436NGe.A02(c6436NGeA00);
                objA05 = AbstractC5322MmR.A05(context, str, c6436NGeA00, jCurrentTimeMillis);
                if (objA05 == r4) {
                    return r4;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA05);
            }
            Bitmap bitmap = (Bitmap) objA05;
            if (bitmap == null) {
                0sS.A0E("DropInRepository", "loadBitmapFromRemoteUrl: FAILED - BitmapUtil.dataUriToBitmap returned null");
                return bitmap;
            }
            bitmap.getWidth();
            bitmap.getHeight();
            return bitmap;
        } catch (Exception e) {
            7Br.A1W("loadBitmapFromRemoteUrl: FAILED - Exception: ", e.getMessage(), e, "DropInRepository");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static final Object A01(DropInRepository dropInRepository, String str, 5Bx r9) {
        boolean z;
        C6436NGe c6436NGeA00;
        if (r9 instanceof C6436NGe) {
            z = ((C6436NGe) r9).$t == 10;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r9;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(dropInRepository, r9, 10);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(dropInRepository, r9, 10);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r5 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA01);
                C6451NHy c6451NHy = new C6451NHy(dropInRepository, str, null, 3);
                c6436NGeA00.A01 = null;
                c6436NGeA00.A00 = 1;
                objA01 = 7Hy.A01(c6436NGeA00, c6451NHy, 60000L);
                if (objA01 == r5) {
                    return r5;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
            }
            return (String) objA01;
        } catch (4Lh e) {
            0sS.A0H("DropInRepository", "uploadImage: FAILED - Timeout after 60000ms", e);
            return null;
        } catch (Exception e2) {
            7Br.A1W("uploadImage: FAILED - Exception during upload: ", e2.getMessage(), e2, "DropInRepository");
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:62:0x0164  */
    /* JADX WARN: Code duplicated, block: B:63:0x016d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0189  */
    /* JADX WARN: Code duplicated, block: B:70:0x026c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x026d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0274  */
    public final Object A02(String str, String str2, String str3, 5Bx r56) throws Exception {
        NGO ngo;
        boolean zA1V;
        MNR mnr;
        String message;
        Object obj;
        afs afsVar;
        NW0 nw0;
        InterfaceC6804NVz interfaceC6804NVzDd1;
        ImmutableList immutableListCu4;
        InterfaceC6873NYq interfaceC6873NYq;
        String str4 = str2;
        String str5 = str3;
        String str6 = str;
        if (r56 instanceof NGO) {
            ngo = (NGO) r56;
            int i = ngo.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngo.label = i - Integer.MIN_VALUE;
            } else {
                ngo = new NGO(this, r56);
            }
        } else {
            ngo = new NGO(this, r56);
        }
        Object objA03 = ngo.result;
        1HI r7 = 1HI.A02;
        int i2 = ngo.label;
        boolean z = false;
        if (i2 != 0) {
            if (i2 == 1) {
                str5 = (String) ngo.L$2;
                str4 = (String) ngo.L$1;
                str6 = (String) ngo.L$0;
                04M.A01(objA03);
            } else {
                if (i2 == 2) {
                    zA1V = ngo.Z$0;
                    str5 = (String) ngo.L$2;
                    str4 = (String) ngo.L$1;
                    04M.A01(objA03);
                    if (objA03 == null) {
                        0sS.A0E("DropInRepository", "generateDropIn: FAILED - Image upload returned null");
                        message = "Failed to upload source image. Please try again.";
                    } else {
                        1bk r11 = new 1bk(Collections.singletonList(new 1bk(str4, 223)), 222);
                        1bk r13 = new 1bk((LIJ) null, (LIK) null, (LIL) null, (LIM) null, (LIN) null, (LIO) null, (LIP) null, (LIQ) null, (LIR) null, (LIS) null, (LIT) null, (LIU) null, (LIV) null, (LIW) null, (LIX) null, (LIY) null, (LIZ) null, (1bk) null, (Boolean) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (DefaultConstructorMarker) null, -1, 3, 228);
                        r13.A0H(r11, "drop_in_params");
                        04P r12 = GraphQlCallInput.A02;
                        csz.A0q(str5, 0);
                        072 r14 = 7Br.A0K(r12, str5, "prompt");
                        072.A00(r14, "SILVERSTONE", "surface_type");
                        072.A00(r14, "DROP_IN", "intent");
                        072.A00(r14, "vertical", "orientation");
                        072.A00(r14, 7Br.A0v(1), "num_images");
                        072.A00(r14, objA03, "source_handle");
                        AbstractC1600L6t.A1Q(r14, r13, 7Bq.A00(48));
                        try {
                            Object objA13 = AbstractC1602L6v.A13(Juw.class);
                            csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.DropInImagineGenerateMutation.BuilderForParams");
                            KHX khx = (KHX) objA13;
                            GraphQlQueryParamSet.A00(r14, khx.A01, "params");
                            1dx r1 = KHX.A00(khx);
                            5tF r0 = this.A03.A00(str5);
                            ngo.L$0 = null;
                            ngo.L$1 = null;
                            ngo.L$2 = null;
                            ngo.L$3 = null;
                            ngo.L$4 = null;
                            ngo.L$5 = null;
                            ngo.L$6 = null;
                            ngo.L$7 = null;
                            ngo.L$8 = null;
                            ngo.L$9 = null;
                            ngo.Z$0 = zA1V;
                            ngo.label = 3;
                            objA03 = 8Fl.A01(r0, r1, ngo);
                            if (objA03 == r7) {
                                return r7;
                            }
                        } catch (Exception e) {
                            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                                throw 001.A0Y(e);
                            }
                            throw e;
                        }
                    }
                    mnr = new MNR();
                    mnr.A00 = message;
                    mnr.A01 = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C3925M4p c3925M4p = new C3925M4p();
                    c3925M4p.A00 = mnr;
                    obj = c3925M4p;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return obj;
                }
                if (i2 != 3) {
                    throw 18k.A0i();
                }
                04M.A01(objA03);
            }
            afsVar = (afs) objA03;
            if (afsVar instanceof 8Jm) {
                nw0 = (NW0) HqD.A0n(afsVar);
                if (nw0 != null || (interfaceC6804NVzDd1 = nw0.Dd1()) == null || (immutableListCu4 = interfaceC6804NVzDd1.Cu4()) == null || (interfaceC6873NYq = (InterfaceC6873NYq) QJb.A0y(immutableListCu4)) == null) {
                    0sS.A0F("DropInRepository", "generateDropIn: FAILED - No success or error result in response");
                    message = "An unexpected error occurred. Please try again.";
                } else {
                    InterfaceC6803NVy interfaceC6803NVyALK = interfaceC6873NYq.ALK();
                    InterfaceC6891NZi interfaceC6891NZiALI = interfaceC6873NYq.ALI();
                    if (interfaceC6803NVyALK != null) {
                        InterfaceC6872NYp interfaceC6872NYpBxC = interfaceC6803NVyALK.BxC();
                        if (interfaceC6872NYpBxC != null) {
                            String uri = interfaceC6872NYpBxC.getUri();
                            String strBwa = interfaceC6872NYpBxC.Bwa();
                            if (uri != null) {
                                MNS mns = new MNS();
                                mns.A01 = uri;
                                mns.A00 = strBwa;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C3926M4q c3926M4q = new C3926M4q();
                                c3926M4q.A00 = mns;
                                obj = c3926M4q;
                            }
                        }
                        0sS.A0F("DropInRepository", "generateDropIn: SUCCESS but no URI returned");
                        message = "Generation completed but no image was returned.";
                    } else {
                        if (interfaceC6891NZiALI != null) {
                            boolean zA1W = 001.A1W(interfaceC6891NZiALI.Bdu(), gcC.A02);
                            String strDQv = interfaceC6891NZiALI.DQv();
                            if (strDQv == null) {
                                strDQv = "Generation failed. Please try again.";
                            }
                            gcC gccBdu = interfaceC6891NZiALI.Bdu();
                            boolean zAyz = interfaceC6891NZiALI.Ayz();
                            StringBuilder sbA0t = 001.A0t(gccBdu, "generateDropIn: FAILED - errorType=");
                            sbA0t.append(", isNoProfile=");
                            sbA0t.append(zA1W);
                            sbA0t.append(", message=");
                            sbA0t.append(strDQv);
                            0sS.A0F("DropInRepository", 18n.A0Y(", allowRetry=", sbA0t, zAyz));
                            if (zA1W) {
                                strDQv = "No MeMu profile found. Please set up your AI selfie first.";
                            } else if (interfaceC6891NZiALI.Ayz()) {
                                z = true;
                            }
                            MNR mnr2 = new MNR();
                            mnr2.A00 = strDQv;
                            mnr2.A01 = z;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C3925M4p c3925M4p2 = new C3925M4p();
                            c3925M4p2.A00 = mnr2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c3925M4p2;
                        }
                        0sS.A0F("DropInRepository", "generateDropIn: FAILED - No success or error result in response");
                        message = "An unexpected error occurred. Please try again.";
                    }
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            }
            if (afsVar instanceof M4F) {
                throw 18k.A1A();
            }
            Throwable th = (Throwable) ((M4F) afsVar).A00;
            7Br.A1W("generateDropIn: GraphQL FAILED - ", th.getMessage(), th, "DropInRepository");
            message = th.getMessage();
            if (message == null) {
                message = "Network error. Please try again.";
            }
            mnr = new MNR();
            mnr.A00 = message;
            mnr.A01 = true;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C3925M4p c3925M4p3 = new C3925M4p();
            c3925M4p3.A00 = mnr;
            obj = c3925M4p3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return obj;
        }
        04M.A01(objA03);
        ngo.L$0 = str6;
        ngo.L$1 = str4;
        ngo.L$2 = str5;
        ngo.label = 1;
        objA03 = A03(ngo);
        if (objA03 == r7) {
            return r7;
        }
        zA1V = 001.A1V(objA03);
        if (zA1V) {
            ngo.L$0 = null;
            ngo.L$1 = str4;
            ngo.L$2 = str5;
            ngo.Z$0 = zA1V;
            ngo.label = 2;
            objA03 = A01(this, str6, ngo);
            if (objA03 == r7) {
                return r7;
            }
            if (objA03 == null) {
                0sS.A0E("DropInRepository", "generateDropIn: FAILED - Image upload returned null");
                message = "Failed to upload source image. Please try again.";
            } else {
                1bk r15 = new 1bk(Collections.singletonList(new 1bk(str4, 223)), 222);
                1bk r16 = new 1bk((LIJ) null, (LIK) null, (LIL) null, (LIM) null, (LIN) null, (LIO) null, (LIP) null, (LIQ) null, (LIR) null, (LIS) null, (LIT) null, (LIU) null, (LIV) null, (LIW) null, (LIX) null, (LIY) null, (LIZ) null, (1bk) null, (Boolean) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (DefaultConstructorMarker) null, -1, 3, 228);
                r16.A0H(r15, "drop_in_params");
                04P r17 = GraphQlCallInput.A02;
                csz.A0q(str5, 0);
                072 r18 = 7Br.A0K(r17, str5, "prompt");
                072.A00(r18, "SILVERSTONE", "surface_type");
                072.A00(r18, "DROP_IN", "intent");
                072.A00(r18, "vertical", "orientation");
                072.A00(r18, 7Br.A0v(1), "num_images");
                072.A00(r18, objA03, "source_handle");
                AbstractC1600L6t.A1Q(r18, r16, 7Bq.A00(48));
                Object objA14 = AbstractC1602L6v.A13(Juw.class);
                csz.A0t(objA14, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.DropInImagineGenerateMutation.BuilderForParams");
                KHX khx2 = (KHX) objA14;
                GraphQlQueryParamSet.A00(r18, khx2.A01, "params");
                1dx r2 = KHX.A00(khx2);
                5tF r3 = this.A03.A00(str5);
                ngo.L$0 = null;
                ngo.L$1 = null;
                ngo.L$2 = null;
                ngo.L$3 = null;
                ngo.L$4 = null;
                ngo.L$5 = null;
                ngo.L$6 = null;
                ngo.L$7 = null;
                ngo.L$8 = null;
                ngo.L$9 = null;
                ngo.Z$0 = zA1V;
                ngo.label = 3;
                objA03 = 8Fl.A01(r3, r2, ngo);
                if (objA03 == r7) {
                    return r7;
                }
                afsVar = (afs) objA03;
                if (afsVar instanceof 8Jm) {
                    nw0 = (NW0) HqD.A0n(afsVar);
                    if (nw0 != null) {
                        0sS.A0F("DropInRepository", "generateDropIn: FAILED - No success or error result in response");
                        message = "An unexpected error occurred. Please try again.";
                    } else {
                        0sS.A0F("DropInRepository", "generateDropIn: FAILED - No success or error result in response");
                        message = "An unexpected error occurred. Please try again.";
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return obj;
                }
                if (afsVar instanceof M4F) {
                    throw 18k.A1A();
                }
                Throwable th2 = (Throwable) ((M4F) afsVar).A00;
                7Br.A1W("generateDropIn: GraphQL FAILED - ", th2.getMessage(), th2, "DropInRepository");
                message = th2.getMessage();
                if (message == null) {
                    message = "Network error. Please try again.";
                }
            }
            mnr = new MNR();
            mnr.A00 = message;
            mnr.A01 = true;
        } else {
            0sS.A0E("DropInRepository", "generateDropIn: FAILED - User does not have a MeMu profile");
            mnr = new MNR();
            mnr.A00 = "User does not have a MeMu profile. Please set up your MeMu profile first.";
            mnr.A01 = false;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3925M4p c3925M4p4 = new C3925M4p();
        c3925M4p4.A00 = mnr;
        obj = c3925M4p4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    public final Object A03(5Bx r10) throws Exception {
        NGZ ngz;
        cnf cnfVarDdo;
        if (r10 instanceof NGZ) {
            ngz = (NGZ) r10;
            if (ngz.$t == 10) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r10, 10);
                }
            } else {
                ngz = new NGZ(this, r10, 10);
            }
        } else {
            ngz = new NGZ(this, r10, 10);
        }
        Object objA01 = ngz.A03;
        1HI r7 = 1HI.A02;
        int i2 = ngz.A00;
        boolean zBqY = false;
        if (i2 == 0) {
            04M.A01(objA01);
            C5668Mtc c5668MtcA00 = MTM.A00();
            c5668MtcA00.A01.A04("fetch_onboarding_config", false);
            5Mf r2 = c5668MtcA00.ASe();
            5tF r0 = this.A03.A00("");
            NGZ.A01(ngz, 1);
            objA01 = 8Fl.A01(r0, r2, ngz);
            if (objA01 == r7) {
                return r7;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof 8Jm) {
            NWX nwx = (NWX) HqD.A0n(afsVar);
            if (nwx != null && (cnfVarDdo = nwx.Ddo()) != null) {
                zBqY = cnfVarDdo.BqY();
            }
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            0sS.A0E("DropInRepository", 002.A0N("checkHasMeMusProfile: FAILED to check MeMu profile - ", ((M4F) afsVar).A00));
        }
        return Boolean.valueOf(zBqY);
    }
}
