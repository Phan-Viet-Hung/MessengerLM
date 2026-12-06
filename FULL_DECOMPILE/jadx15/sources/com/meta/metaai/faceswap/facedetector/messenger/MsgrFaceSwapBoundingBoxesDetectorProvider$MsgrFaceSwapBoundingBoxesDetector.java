package com.meta.metaai.faceswap.facedetector.messenger;

import X.04M;
import X.072;
import X.0SF;
import X.0sS;
import X.18k;
import X.1HI;
import X.1cj;
import X.1ck;
import X.2Cy;
import X.2qk;
import X.39B;
import X.3D3;
import X.5Bx;
import X.5tF;
import X.7Br;
import X.8Jm;
import X.C2220LWj;
import X.C4421MOw;
import X.HqB;
import X.HqD;
import X.InterfaceC6711NSf;
import X.InterfaceC6800NVv;
import X.InterfaceC6890NZh;
import X.InterfaceC6923NaE;
import X.M4F;
import X.MU1;
import X.NKA;
import X.PyQ;
import X.YOp;
import X.afs;
import X.csz;
import X.iN6;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MsgrFaceSwapBoundingBoxesDetectorProvider$MsgrFaceSwapBoundingBoxesDetector implements InterfaceC6711NSf {
    public 5tF A00;

    /* JADX WARN: Code duplicated, block: B:28:0x00f0  */
    public static final Object A00(5tF r20, MsgrFaceSwapBoundingBoxesDetectorProvider$MsgrFaceSwapBoundingBoxesDetector msgrFaceSwapBoundingBoxesDetectorProvider$MsgrFaceSwapBoundingBoxesDetector, String str, 5Bx r23, int i, int i2) {
        PyQ pyQ;
        String strBdh;
        InterfaceC6890NZh interfaceC6890NZhDct;
        int i3 = i;
        int i4 = i2;
        if (r23 instanceof PyQ) {
            pyQ = (PyQ) r23;
            if (pyQ.$t == 1) {
                int i5 = pyQ.A02;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    pyQ.A02 = i5 - Integer.MIN_VALUE;
                } else {
                    pyQ = new PyQ(msgrFaceSwapBoundingBoxesDetectorProvider$MsgrFaceSwapBoundingBoxesDetector, r23, 1);
                }
            } else {
                pyQ = new PyQ(msgrFaceSwapBoundingBoxesDetectorProvider$MsgrFaceSwapBoundingBoxesDetector, r23, 1);
            }
        } else {
            pyQ = new PyQ(msgrFaceSwapBoundingBoxesDetectorProvider$MsgrFaceSwapBoundingBoxesDetector, r23, 1);
        }
        Object objA03 = pyQ.A04;
        1HI r2 = 1HI.A02;
        int i6 = pyQ.A02;
        if (i6 == 0) {
            04M.A01(objA03);
            csz.A0q(str, 0);
            072 r7 = GraphQlCallInput.A02.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r7, str, "source_media_ent_id");
            GraphQlQueryParamSet.A00(r7, graphQlQueryParamSetA0A, "params");
            1ck r8 = 7Br.A0O(graphQlQueryParamSetA0A, new 1cj(C2220LWj.class, "FaceSwapBoundingBoxes", (String) null, "fbandroid", NKA.A00, 1097855316, 0, 4274899445L, 4274899445L, false));
            ((3D3) r8).A03 = 900000L;
            r8.A06(86400000L);
            2Cy r0 = MU1.A00(r20, r8);
            pyQ.A03 = null;
            pyQ.A00 = i3;
            pyQ.A01 = i4;
            pyQ.A02 = 1;
            objA03 = 2qk.A03(pyQ, r0);
            if (objA03 == r2) {
                return r2;
            }
        } else {
            if (i6 != 1) {
                throw 18k.A0i();
            }
            i4 = pyQ.A01;
            i3 = pyQ.A00;
            04M.A01(objA03);
        }
        afs afsVar = (afs) objA03;
        if (!(afsVar instanceof 8Jm)) {
            0sS.A0F("MsgrFaceSwapBoundingBoxesDetector", afsVar instanceof M4F ? "Face detection API call failed" : "Face detection API returned no result");
            return null;
        }
        InterfaceC6800NVv interfaceC6800NVv = (InterfaceC6800NVv) HqD.A0n(afsVar);
        if (interfaceC6800NVv == null || (interfaceC6890NZhDct = interfaceC6800NVv.Dct()) == null) {
            strBdh = null;
        } else {
            if (interfaceC6890NZhDct.DBa()) {
                ImmutableList<InterfaceC6923NaE> immutableListBAY = interfaceC6890NZhDct.BAY();
                ArrayList arrayListA02 = 39B.A02(immutableListBAY);
                for (InterfaceC6923NaE interfaceC6923NaE : immutableListBAY) {
                    float fDZh = (float) interfaceC6923NaE.DZh();
                    float fDhs = (float) interfaceC6923NaE.Dhs();
                    float fDZh2 = (float) (interfaceC6923NaE.DZh() + interfaceC6923NaE.DYh());
                    float fDhs2 = (float) (interfaceC6923NaE.Dhs() + interfaceC6923NaE.Bru());
                    C4421MOw c4421MOw = new C4421MOw();
                    c4421MOw.A01 = fDZh;
                    c4421MOw.A03 = fDhs;
                    c4421MOw.A02 = fDZh2;
                    c4421MOw.A00 = fDhs2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(c4421MOw);
                }
                arrayListA02.size();
                iN6 in6 = new iN6();
                in6.A02 = arrayListA02;
                in6.A01 = i3;
                in6.A00 = i4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return in6;
            }
            strBdh = interfaceC6890NZhDct.Bdh();
        }
        0SF.A1X("Face detection API returned error: ", strBdh, "MsgrFaceSwapBoundingBoxesDetector");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    @Override // X.InterfaceC6711NSf
    public Object AhE(String str, 5Bx r13, int i, int i2) {
        YOp yOp;
        String str2;
        if (r13 instanceof YOp) {
            yOp = (YOp) r13;
            if (yOp.$t == 4) {
                int i3 = yOp.A02;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    yOp.A02 = i3 - Integer.MIN_VALUE;
                } else {
                    yOp = new YOp(this, r13, 4);
                }
            } else {
                yOp = new YOp(this, r13, 4);
            }
        } else {
            yOp = new YOp(this, r13, 4);
        }
        Object objA00 = yOp.A05;
        1HI r4 = 1HI.A02;
        int i4 = yOp.A02;
        try {
            if (i4 == 0) {
                04M.A01(objA00);
                5tF r5 = this.A00;
                if (r5 == null) {
                    str2 = "Face detector not initialized. Call initialize() first.";
                } else if (str.length() == 0) {
                    str2 = "Source media ID is empty, cannot detect faces";
                } else {
                    yOp.A03 = null;
                    yOp.A04 = null;
                    yOp.A00 = i;
                    yOp.A01 = i2;
                    yOp.A02 = 1;
                    objA00 = A00(r5, this, str, yOp, i, i2);
                    if (objA00 == r4) {
                        return r4;
                    }
                }
                0sS.A0F("MsgrFaceSwapBoundingBoxesDetector", str2);
                return null;
            }
            if (i4 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
            return (iN6) objA00;
        } catch (Exception e) {
            0SF.A1X("Face detection failed: ", e.getMessage(), "MsgrFaceSwapBoundingBoxesDetector");
            return null;
        }
    }
}
