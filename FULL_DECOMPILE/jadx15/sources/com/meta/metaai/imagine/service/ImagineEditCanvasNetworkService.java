package com.meta.metaai.imagine.service;

import X.001;
import X.002;
import X.04M;
import X.072;
import X.0sS;
import X.18k;
import X.18l;
import X.18r;
import X.1HI;
import X.1bk;
import X.1dJ;
import X.1dx;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7Br;
import X.7Bs;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1605L6y;
import X.AbstractC5295Mlp;
import X.AbstractC5342Mmm;
import X.C4887MdI;
import X.C5340Mmk;
import X.C5667Mtb;
import X.C5679Mtn;
import X.C5684Mts;
import X.C5689Mtx;
import X.C6434NGc;
import X.C6435NGd;
import X.C6564NMm;
import X.HqD;
import X.InterfaceC6707NSb;
import X.InterfaceC6812NWh;
import X.InterfaceC6813NWi;
import X.InterfaceC6815NWk;
import X.InterfaceC6874NYr;
import X.InterfaceC6878NYv;
import X.InterfaceC6879NYw;
import X.InterfaceC6892NZj;
import X.InterfaceC6926NaH;
import X.InterfaceC6928NaJ;
import X.InterfaceC6944NaZ;
import X.JFl;
import X.M4F;
import X.MTF;
import X.MTI;
import X.MTN;
import X.NGZ;
import X.NW1;
import X.NW2;
import X.NWH;
import X.NWI;
import X.NWJ;
import X.NWK;
import X.NZ3;
import X.Pyy;
import X.QJb;
import X.QZ5;
import X.Yor;
import X.afs;
import X.csz;
import X.gcC;
import android.content.Context;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineEditCanvasNetworkService {
    public final int A00;
    public final 5tF A01;
    public final ImagineSource A02;
    public final ImagineSharedNetworkService A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final Context A09;
    public final InterfaceC6707NSb A0A;

    public ImagineEditCanvasNetworkService(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineSource imagineSource, String str, String str2, String str3, String str4, String str5) {
        csz.A0f(imagineSource);
        csz.A0h(str2);
        this.A09 = context;
        this.A0A = interfaceC6707NSb;
        this.A02 = imagineSource;
        this.A07 = str;
        this.A08 = str2;
        this.A06 = str3;
        this.A05 = str4;
        this.A04 = str5;
        this.A01 = 1dJ.A00(interfaceC6707NSb);
        ImagineSharedNetworkService imagineSharedNetworkService = new ImagineSharedNetworkService();
        imagineSharedNetworkService.A00 = context;
        imagineSharedNetworkService.A02 = interfaceC6707NSb;
        imagineSharedNetworkService.A03 = imagineSource;
        imagineSharedNetworkService.A04 = str;
        imagineSharedNetworkService.A01 = 1dJ.A00(interfaceC6707NSb);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = imagineSharedNetworkService;
        this.A00 = C5340Mmk.A00();
    }

    private final String A00(boolean z) {
        if (!z) {
            return "INTENTS_EDIT";
        }
        Set setA0O = 18r.A0O(new ImagineSource[]{ImagineSource.A0B, ImagineSource.A0D, ImagineSource.A0F, ImagineSource.A0Z, ImagineSource.A0O});
        ImagineSource imagineSource = this.A02;
        if (setA0O.contains(imagineSource)) {
            return "USER_UPLOADED_IMG_MSG";
        }
        if (18r.A0O(new ImagineSource[]{ImagineSource.A0E, ImagineSource.A0A, ImagineSource.A0C, ImagineSource.A0a, ImagineSource.A0Y, ImagineSource.A0J, ImagineSource.A08, ImagineSource.A0N}).contains(imagineSource)) {
            return "GENERATED_IMAGE_MSG";
        }
        return null;
    }

    public static final void A01(1bk r2, ImagineEditCanvasNetworkService imagineEditCanvasNetworkService) {
        String str = imagineEditCanvasNetworkService.A05;
        if (str != null) {
            r2.A0F("social_ai_creation_session_id", str);
        }
        String str2 = imagineEditCanvasNetworkService.A04;
        if (str2 != null) {
            r2.A0F("photo_id", str2);
        }
    }

    public static void A02(GraphQlCallInput graphQlCallInput, GraphQlQueryParamSet graphQlQueryParamSet, ImagineEditCanvasNetworkService imagineEditCanvasNetworkService) {
        graphQlQueryParamSet.A06("surface", AbstractC5295Mlp.A00(imagineEditCanvasNetworkService.A02).toString());
        graphQlQueryParamSet.A06("surface_string_override", imagineEditCanvasNetworkService.A07);
        graphQlQueryParamSet.A01(graphQlCallInput, "entrypoint_params");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x014b  */
    /* JADX WARN: Code duplicated, block: B:70:0x014e  */
    public final Object A03(ImageAspectRatio imageAspectRatio, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, 5Bx r27) throws Exception {
        C6435NGd c6435NGd;
        1bk r12;
        String strA0p;
        int i;
        072 r9;
        String str;
        String str2;
        MediaEditE2eeParams mediaEditE2eeParams;
        Long l;
        Object objA01;
        String message;
        ImmutableList immutableListCu4;
        NZ3 nz3;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        ImmutableList immutableListCu5;
        NZ3 nz4;
        ImagineGeneratedMedia imagineGeneratedMedia3 = imagineGeneratedMedia;
        if (r27 instanceof C6435NGd) {
            c6435NGd = (C6435NGd) r27;
            if (c6435NGd.$t == 1) {
                int i2 = c6435NGd.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c6435NGd.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    c6435NGd = new C6435NGd(this, r27, 1);
                }
            } else {
                c6435NGd = new C6435NGd(this, r27, 1);
            }
        } else {
            c6435NGd = new C6435NGd(this, r27, 1);
        }
        Object objA02 = c6435NGd.A07;
        1HI r6 = 1HI.A02;
        int i3 = c6435NGd.A01;
        String str3 = null;
        if (i3 == 0) {
            04M.A01(objA02);
            if (imagineGeneratedMedia2 != null) {
                MediaEditE2eeParams mediaEditE2eeParams2 = imagineGeneratedMedia2.A03;
                if (mediaEditE2eeParams2 != null) {
                    r12 = AbstractC1600L6t.A0N(221);
                    MediaEditE2eeAttachment mediaEditE2eeAttachment = mediaEditE2eeParams2.A00;
                    r12.A0F("attachment_message_otid", mediaEditE2eeAttachment.A03);
                    Long l2 = mediaEditE2eeAttachment.A02;
                    AbstractC1605L6y.A0A(r12, mediaEditE2eeAttachment, l2 != null ? 18l.A0p(l2) : null);
                } else {
                    r12 = null;
                }
            } else {
                r12 = null;
            }
            if (imagineGeneratedMedia2 == null || (mediaEditE2eeParams = imagineGeneratedMedia2.A03) == null || (l = mediaEditE2eeParams.A01) == null) {
                strA0p = null;
            } else {
                strA0p = 18l.A0p(l);
                i = 1;
                if (r12 == null) {
                }
                r9 = 7Br.A0K(GraphQlCallInput.A02, imagineGeneratedMedia3.A08, "media_id");
                072.A00(r9, (Object) null, "orientation");
                072.A00(r9, (Object) null, "previous_media_id");
                072.A00(r9, (Object) null, "server_thread_key");
                if (i == 0 || imagineGeneratedMedia2 == null) {
                    str = null;
                } else {
                    str = imagineGeneratedMedia2.A08;
                }
                072.A00(r9, str, "previous_media_id");
                str2 = null;
                if (i != 0) {
                    str2 = strA0p;
                }
                072.A00(r9, str2, "server_thread_key");
                if (i != 0 && r12 != null) {
                    AbstractC1600L6t.A1Q(r9, r12, "previous_media_e2ee_attachment");
                }
                072.A00(r9, AbstractC5342Mmm.A07(imageAspectRatio), "orientation");
                1bk r10 = AbstractC1601L6u.A0M();
                r10.A0F("surface_session_id", this.A08);
                r10.A0F("surface", "CANVAS");
                A01(r10, this);
                C5689Mtx c5689MtxA00 = MTN.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = c5689MtxA00.A01;
                GraphQlQueryParamSet.A00(r9, graphQlQueryParamSet, "params");
                A02(r10, graphQlQueryParamSet, this);
                1dx r1 = C5689Mtx.A00(c5689MtxA00);
                r1.setNetworkTimeoutSeconds(this.A00);
                5tF r0 = this.A01;
                c6435NGd.A02 = imagineGeneratedMedia3;
                c6435NGd.A03 = null;
                C6435NGd.A01(c6435NGd, i);
                objA02 = 8Fl.A01(r0, r1, c6435NGd);
                if (objA02 == r6) {
                    return r6;
                }
            }
            i = 0;
            r9 = 7Br.A0K(GraphQlCallInput.A02, imagineGeneratedMedia3.A08, "media_id");
            072.A00(r9, (Object) null, "orientation");
            072.A00(r9, (Object) null, "previous_media_id");
            072.A00(r9, (Object) null, "server_thread_key");
            if (i == 0) {
                str = null;
            } else {
                str = null;
            }
            072.A00(r9, str, "previous_media_id");
            str2 = null;
            if (i != 0) {
                str2 = strA0p;
            }
            072.A00(r9, str2, "server_thread_key");
            if (i != 0) {
                AbstractC1600L6t.A1Q(r9, r12, "previous_media_e2ee_attachment");
            }
            072.A00(r9, AbstractC5342Mmm.A07(imageAspectRatio), "orientation");
            1bk r11 = AbstractC1601L6u.A0M();
            r11.A0F("surface_session_id", this.A08);
            r11.A0F("surface", "CANVAS");
            A01(r11, this);
            C5689Mtx c5689MtxA01 = MTN.A00();
            GraphQlQueryParamSet graphQlQueryParamSet2 = c5689MtxA01.A01;
            GraphQlQueryParamSet.A00(r9, graphQlQueryParamSet2, "params");
            A02(r11, graphQlQueryParamSet2, this);
            1dx r2 = C5689Mtx.A00(c5689MtxA01);
            r2.setNetworkTimeoutSeconds(this.A00);
            5tF r3 = this.A01;
            c6435NGd.A02 = imagineGeneratedMedia3;
            c6435NGd.A03 = null;
            C6435NGd.A01(c6435NGd, i);
            objA02 = 8Fl.A01(r3, r2, c6435NGd);
            if (objA02 == r6) {
                return r6;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            imagineGeneratedMedia3 = (ImagineGeneratedMedia) c6435NGd.A02;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            InterfaceC6813NWi interfaceC6813NWi = (InterfaceC6813NWi) HqD.A0n(afsVar);
            if (interfaceC6813NWi != null) {
                InterfaceC6812NWh interfaceC6812NWhDcz = interfaceC6813NWi.Dcz();
                InterfaceC6928NaJ interfaceC6928NaJAFz = (interfaceC6812NWhDcz == null || (immutableListCu5 = interfaceC6812NWhDcz.Cu4()) == null || (nz4 = (NZ3) QJb.A0y(immutableListCu5)) == null) ? null : nz4.AFz();
                InterfaceC6812NWh interfaceC6812NWhDcz2 = interfaceC6813NWi.Dcz();
                if (interfaceC6812NWhDcz2 != null && (immutableListCu4 = interfaceC6812NWhDcz2.Cu4()) != null && (nz3 = (NZ3) QJb.A0y(immutableListCu4)) != null && (interfaceC6815NWkAG0 = nz3.AG0()) != null) {
                    ImagineGeneratedMedia imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(imagineGeneratedMedia3.A01, interfaceC6815NWkAG0, null, null, imagineGeneratedMedia3.A09, null, null, null, null, imagineGeneratedMedia3.A0K);
                    if (imagineGeneratedMediaA05 != null) {
                        return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
                    }
                }
                if (interfaceC6928NaJAFz != null && (message = interfaceC6928NaJAFz.getMessage()) != null) {
                    if (message.length() == 0) {
                        message = interfaceC6928NaJAFz.DQv();
                    }
                    str3 = message;
                }
            }
            objA01 = new ImagineError.Unknown(str3, true);
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:50:0x011d  */
    public final Object A04(ImageAspectRatio imageAspectRatio, ImagineGeneratedMedia imagineGeneratedMedia, 5Bx r22) throws Exception {
        C6434NGc c6434NGc;
        Object objA01;
        ImmutableList immutableListCu4;
        InterfaceC6874NYr interfaceC6874NYr;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        NW1 nw1DQI;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        if (r22 instanceof C6434NGc) {
            c6434NGc = (C6434NGc) r22;
            if (c6434NGc.$t == 1) {
                int i = c6434NGc.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6434NGc.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6434NGc = new C6434NGc(this, r22, 1);
                }
            } else {
                c6434NGc = new C6434NGc(this, r22, 1);
            }
        } else {
            c6434NGc = new C6434NGc(this, r22, 1);
        }
        Object objA02 = c6434NGc.A06;
        1HI r5 = 1HI.A02;
        int i2 = c6434NGc.A00;
        if (i2 == 0) {
            04M.A01(objA02);
            072 r10 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "actor_id");
            072.A00(r10, (Object) null, "client_mutation_id");
            072.A00(r10, (Object) null, "previous_image_id");
            072.A00(r10, (Object) null, "previous_media_id_source");
            072.A00(r10, imagineGeneratedMedia2.A08, "previous_image_id");
            072.A00(r10, 18l.A0f(), "client_mutation_id");
            String strA00 = A00(imagineGeneratedMedia2.A0L);
            if (strA00 != null) {
                072.A00(r10, strA00, "previous_media_id_source");
            }
            1bk r9 = AbstractC1601L6u.A0M();
            r9.A0F("surface_session_id", this.A08);
            r9.A0F("surface", "CANVAS");
            A01(r9, this);
            C5679Mtn c5679MtnA00 = MTF.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = c5679MtnA00.A01;
            GraphQlQueryParamSet.A00(r10, graphQlQueryParamSet, "params");
            A02(r9, graphQlQueryParamSet, this);
            1dx r1 = C5679Mtn.A00(c5679MtnA00);
            r1.setNetworkTimeoutSeconds(this.A00);
            5tF r0 = this.A01;
            c6434NGc.A01 = imagineGeneratedMedia2;
            c6434NGc.A02 = imageAspectRatio2;
            c6434NGc.A03 = null;
            c6434NGc.A04 = null;
            c6434NGc.A05 = null;
            c6434NGc.A00 = 1;
            objA02 = 8Fl.A01(r0, r1, c6434NGc);
            if (objA02 == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            imageAspectRatio2 = (ImageAspectRatio) c6434NGc.A02;
            imagineGeneratedMedia2 = (ImagineGeneratedMedia) c6434NGc.A01;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NW2 nw2 = (NW2) HqD.A0n(afsVar);
            ImagineGeneratedMedia imagineGeneratedMediaA05 = null;
            if (nw2 != null) {
                InterfaceC6892NZj interfaceC6892NZjDcg = nw2.Dcg();
                String strDLA = interfaceC6892NZjDcg != null ? interfaceC6892NZjDcg.DLA() : null;
                InterfaceC6892NZj interfaceC6892NZjDcg2 = nw2.Dcg();
                String id = (interfaceC6892NZjDcg2 == null || (nw1DQI = interfaceC6892NZjDcg2.DQI()) == null) ? null : nw1DQI.getId();
                InterfaceC6892NZj interfaceC6892NZjDcg3 = nw2.Dcg();
                if (interfaceC6892NZjDcg3 != null && (immutableListCu4 = interfaceC6892NZjDcg3.Cu4()) != null && (interfaceC6874NYr = (InterfaceC6874NYr) QJb.A0y(immutableListCu4)) != null && (interfaceC6815NWkAG0 = interfaceC6874NYr.AG0()) != null) {
                    imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(imagineGeneratedMedia2.A01, interfaceC6815NWkAG0, imageAspectRatio2, null, imagineGeneratedMedia2.A09, null, strDLA, id, null, null);
                }
            }
            C6564NMm c6564NMmA05 = C6564NMm.A05(44);
            if (imagineGeneratedMediaA05 != null) {
                return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
            }
            objA01 = c6564NMmA05.invoke();
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:100:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:103:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:115:0x0201  */
    /* JADX WARN: Code duplicated, block: B:116:0x0203  */
    /* JADX WARN: Code duplicated, block: B:117:0x0205  */
    /* JADX WARN: Code duplicated, block: B:124:0x021b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0231  */
    /* JADX WARN: Code duplicated, block: B:128:0x023b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0240  */
    /* JADX WARN: Code duplicated, block: B:130:0x0242 A[PHI: r4
      0x0242: PHI (r4v8 X.NaJ) = (r4v7 X.NaJ), (r4v10 X.NaJ) binds: [B:47:0x00a7, B:96:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x0117  */
    /* JADX WARN: Code duplicated, block: B:73:0x0121  */
    /* JADX WARN: Code duplicated, block: B:76:0x012b  */
    /* JADX WARN: Code duplicated, block: B:81:0x015b  */
    /* JADX WARN: Code duplicated, block: B:84:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x019d  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b3  */
    public final Object A05(ImagineGeneratedMedia imagineGeneratedMedia, String str, String str2, List list, 5Bx r24) throws Exception {
        Pyy pyy;
        1bk r4;
        String strA0p;
        int i;
        QZ5 qz5;
        String str3;
        String str4;
        1bk r1;
        String strA00;
        String str5;
        String str6;
        Object objA01;
        InterfaceC6928NaJ interfaceC6928NaJAFz;
        gcC gccBdu;
        gcC gccBdu2;
        InterfaceC6944NaZ interfaceC6944NaZDOq;
        String strDJW;
        String strB9r;
        String strBBZ;
        String strBUJ;
        JFl jFlB7X;
        InterfaceC6926NaH interfaceC6926NaHDcl;
        NWI nwiCnS;
        gcC gccBdu3;
        ImmutableList immutableListCu4;
        InterfaceC6879NYw interfaceC6879NYw;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        NWJ nwjDQK;
        InterfaceC6926NaH interfaceC6926NaHDcl2;
        ImmutableList immutableListCu5;
        InterfaceC6879NYw interfaceC6879NYw2;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        if (r24 instanceof Pyy) {
            pyy = (Pyy) r24;
            if (pyy.$t == 5) {
                int i2 = pyy.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    pyy.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    pyy = new Pyy(this, r24, 5);
                }
            } else {
                pyy = new Pyy(this, r24, 5);
            }
        } else {
            pyy = new Pyy(this, r24, 5);
        }
        Object objA02 = pyy.A0B;
        1HI r6 = 1HI.A02;
        int i3 = pyy.A01;
        boolean zAyz = true;
        String strName = null;
        if (i3 == 0) {
            04M.A01(objA02);
            MediaEditE2eeParams mediaEditE2eeParams = imagineGeneratedMedia2.A03;
            if (mediaEditE2eeParams != null) {
                r4 = AbstractC1600L6t.A0N(221);
                MediaEditE2eeAttachment mediaEditE2eeAttachment = mediaEditE2eeParams.A00;
                r4.A0F("attachment_message_otid", mediaEditE2eeAttachment.A03);
                Long l = mediaEditE2eeAttachment.A02;
                AbstractC1605L6y.A0A(r4, mediaEditE2eeAttachment, l != null ? 18l.A0p(l) : null);
                Long l2 = mediaEditE2eeParams.A01;
                if (l2 != null) {
                    strA0p = 18l.A0p(l2);
                    i = 1;
                    if (r4 == null) {
                    }
                    qz5 = new QZ5(87);
                    qz5.A0K(str, "prompt");
                    if (i != 0) {
                        str3 = null;
                    } else {
                        str3 = imagineGeneratedMedia2.A08;
                    }
                    qz5.A0F("previous_image_id", str3);
                    qz5.A0F("client_mutation_id", 18l.A0f());
                    str4 = null;
                    if (i != 0) {
                        str4 = strA0p;
                    }
                    qz5.A0F("server_thread_key", str4);
                    r1 = null;
                    if (i != 0) {
                        r1 = r4;
                    }
                    qz5.A0H(r1, "e2ee_attachment");
                    strA00 = A00(imagineGeneratedMedia2.A0L);
                    if (strA00 != null) {
                        qz5.A0F("previous_media_id_source", strA00);
                    }
                    if (list != null) {
                        qz5.A0G("prompt_piece_ent_ids", list);
                    }
                    if (str2 != null && !str2.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
                        qz5.A0F(Yor.A00(28), str2);
                    }
                    1bk r10 = AbstractC1601L6u.A0M();
                    r10.A0F("surface_session_id", this.A08);
                    r10.A0F("surface", "CANVAS");
                    str5 = this.A06;
                    if ("long_press_menu".equals(str5)) {
                        str6 = "EDIT_WITH_AI_LONG_PRESS";
                    } else if ("three_dot_menu".equals(str5)) {
                        str6 = "EDIT_WITH_AI_THREE_DOT_MENU";
                    } else {
                        str6 = null;
                    }
                    r10.A0F("sub_entrypoint", str6);
                    A01(r10, this);
                    C5684Mts c5684MtsA00 = MTI.A00();
                    GraphQlQueryParamSet graphQlQueryParamSet = c5684MtsA00.A01;
                    graphQlQueryParamSet.A01(qz5, "params");
                    A02(r10, graphQlQueryParamSet, this);
                    1dx r2 = C5684Mts.A00(c5684MtsA00);
                    r2.setNetworkTimeoutSeconds(this.A00);
                    5tF r0 = this.A01;
                    pyy.A02 = imagineGeneratedMedia2;
                    pyy.A03 = null;
                    pyy.A04 = null;
                    pyy.A05 = null;
                    pyy.A06 = null;
                    pyy.A07 = null;
                    pyy.A08 = null;
                    pyy.A09 = null;
                    pyy.A0A = null;
                    pyy.A00 = i;
                    pyy.A01 = 1;
                    objA02 = 8Fl.A01(r0, r2, pyy);
                    if (objA02 == r6) {
                        return r6;
                    }
                }
                i = 0;
                qz5 = new QZ5(87);
                qz5.A0K(str, "prompt");
                if (i != 0) {
                    str3 = null;
                } else {
                    str3 = imagineGeneratedMedia2.A08;
                }
                qz5.A0F("previous_image_id", str3);
                qz5.A0F("client_mutation_id", 18l.A0f());
                str4 = null;
                if (i != 0) {
                    str4 = strA0p;
                }
                qz5.A0F("server_thread_key", str4);
                r1 = null;
                if (i != 0) {
                    r1 = r4;
                }
                qz5.A0H(r1, "e2ee_attachment");
                strA00 = A00(imagineGeneratedMedia2.A0L);
                if (strA00 != null) {
                    qz5.A0F("previous_media_id_source", strA00);
                }
                if (list != null) {
                    qz5.A0G("prompt_piece_ent_ids", list);
                }
                if (str2 != null) {
                    qz5.A0F(Yor.A00(28), str2);
                }
                1bk r11 = AbstractC1601L6u.A0M();
                r11.A0F("surface_session_id", this.A08);
                r11.A0F("surface", "CANVAS");
                str5 = this.A06;
                if ("long_press_menu".equals(str5)) {
                    str6 = "EDIT_WITH_AI_LONG_PRESS";
                } else if ("three_dot_menu".equals(str5)) {
                    str6 = "EDIT_WITH_AI_THREE_DOT_MENU";
                } else {
                    str6 = null;
                }
                r11.A0F("sub_entrypoint", str6);
                A01(r11, this);
                C5684Mts c5684MtsA01 = MTI.A00();
                GraphQlQueryParamSet graphQlQueryParamSet2 = c5684MtsA01.A01;
                graphQlQueryParamSet2.A01(qz5, "params");
                A02(r11, graphQlQueryParamSet2, this);
                1dx r3 = C5684Mts.A00(c5684MtsA01);
                r3.setNetworkTimeoutSeconds(this.A00);
                5tF r5 = this.A01;
                pyy.A02 = imagineGeneratedMedia2;
                pyy.A03 = null;
                pyy.A04 = null;
                pyy.A05 = null;
                pyy.A06 = null;
                pyy.A07 = null;
                pyy.A08 = null;
                pyy.A09 = null;
                pyy.A0A = null;
                pyy.A00 = i;
                pyy.A01 = 1;
                objA02 = 8Fl.A01(r5, r3, pyy);
                if (objA02 == r6) {
                    return r6;
                }
            } else {
                r4 = null;
            }
            strA0p = null;
            i = 0;
            qz5 = new QZ5(87);
            qz5.A0K(str, "prompt");
            if (i != 0) {
                str3 = null;
            } else {
                str3 = imagineGeneratedMedia2.A08;
            }
            qz5.A0F("previous_image_id", str3);
            qz5.A0F("client_mutation_id", 18l.A0f());
            str4 = null;
            if (i != 0) {
                str4 = strA0p;
            }
            qz5.A0F("server_thread_key", str4);
            r1 = null;
            if (i != 0) {
                r1 = r4;
            }
            qz5.A0H(r1, "e2ee_attachment");
            strA00 = A00(imagineGeneratedMedia2.A0L);
            if (strA00 != null) {
                qz5.A0F("previous_media_id_source", strA00);
            }
            if (list != null) {
                qz5.A0G("prompt_piece_ent_ids", list);
            }
            if (str2 != null) {
                qz5.A0F(Yor.A00(28), str2);
            }
            1bk r12 = AbstractC1601L6u.A0M();
            r12.A0F("surface_session_id", this.A08);
            r12.A0F("surface", "CANVAS");
            str5 = this.A06;
            if ("long_press_menu".equals(str5)) {
                str6 = "EDIT_WITH_AI_LONG_PRESS";
            } else if ("three_dot_menu".equals(str5)) {
                str6 = "EDIT_WITH_AI_THREE_DOT_MENU";
            } else {
                str6 = null;
            }
            r12.A0F("sub_entrypoint", str6);
            A01(r12, this);
            C5684Mts c5684MtsA02 = MTI.A00();
            GraphQlQueryParamSet graphQlQueryParamSet3 = c5684MtsA02.A01;
            graphQlQueryParamSet3.A01(qz5, "params");
            A02(r12, graphQlQueryParamSet3, this);
            1dx r7 = C5684Mts.A00(c5684MtsA02);
            r7.setNetworkTimeoutSeconds(this.A00);
            5tF r8 = this.A01;
            pyy.A02 = imagineGeneratedMedia2;
            pyy.A03 = null;
            pyy.A04 = null;
            pyy.A05 = null;
            pyy.A06 = null;
            pyy.A07 = null;
            pyy.A08 = null;
            pyy.A09 = null;
            pyy.A0A = null;
            pyy.A00 = i;
            pyy.A01 = 1;
            objA02 = 8Fl.A01(r8, r7, pyy);
            if (objA02 == r6) {
                return r6;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            imagineGeneratedMedia2 = (ImagineGeneratedMedia) pyy.A02;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NWK nwk = (NWK) HqD.A0n(afsVar);
            if (nwk == null || (interfaceC6926NaHDcl2 = nwk.Dcl()) == null || (immutableListCu5 = interfaceC6926NaHDcl2.Cu4()) == null || (interfaceC6879NYw2 = (InterfaceC6879NYw) QJb.A0y(immutableListCu5)) == null) {
                interfaceC6928NaJAFz = null;
                if (nwk == null) {
                    gccBdu = null;
                }
                if (gccBdu == gcC.A02) {
                    objA01 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                } else {
                    if (interfaceC6928NaJAFz != null) {
                        gccBdu2 = interfaceC6928NaJAFz.Bdu();
                    } else {
                        gccBdu2 = null;
                    }
                    if (gccBdu2 == gcC.A04) {
                        if (nwk != null || (interfaceC6926NaHDcl = nwk.Dcl()) == null || (nwiCnS = interfaceC6926NaHDcl.CnS()) == null) {
                            interfaceC6944NaZDOq = null;
                        } else {
                            interfaceC6944NaZDOq = nwiCnS.DOq();
                        }
                        String strDQv = interfaceC6928NaJAFz.DQv();
                        if (interfaceC6944NaZDOq != null) {
                            strDJW = interfaceC6944NaZDOq.DJW();
                            strB9r = interfaceC6944NaZDOq.B9r();
                            strBBZ = interfaceC6944NaZDOq.BBZ();
                            strBUJ = interfaceC6944NaZDOq.BUJ();
                            jFlB7X = interfaceC6944NaZDOq.B7X();
                            if (jFlB7X != null) {
                                strName = jFlB7X.name();
                            }
                        } else {
                            strDJW = null;
                            strB9r = null;
                            strBBZ = null;
                            strBUJ = null;
                        }
                        objA01 = new ImagineError.QuotaExhausted(strDQv, strDJW, strB9r, strBBZ, strBUJ, strName);
                    } else {
                        if (interfaceC6928NaJAFz != null) {
                            gccBdu3 = interfaceC6928NaJAFz.Bdu();
                        } else {
                            gccBdu3 = null;
                        }
                        if (gccBdu3 != gcC.A03) {
                            if (interfaceC6928NaJAFz != null) {
                                strName = interfaceC6928NaJAFz.DQv();
                                zAyz = interfaceC6928NaJAFz.Ayz();
                            }
                            objA01 = new ImagineError.Unknown(strName, zAyz);
                        } else {
                            if (nwk != null) {
                                interfaceC6944NaZDOq = null;
                            } else {
                                interfaceC6944NaZDOq = null;
                            }
                            String strDQv2 = interfaceC6928NaJAFz.DQv();
                            if (interfaceC6944NaZDOq != null) {
                                strDJW = interfaceC6944NaZDOq.DJW();
                                strB9r = interfaceC6944NaZDOq.B9r();
                                strBBZ = interfaceC6944NaZDOq.BBZ();
                                strBUJ = interfaceC6944NaZDOq.BUJ();
                                jFlB7X = interfaceC6944NaZDOq.B7X();
                                if (jFlB7X != null) {
                                    strName = jFlB7X.name();
                                }
                            } else {
                                strDJW = null;
                                strB9r = null;
                                strBBZ = null;
                                strBUJ = null;
                            }
                            objA01 = new ImagineError.QuotaExhausted(strDQv2, strDJW, strB9r, strBBZ, strBUJ, strName);
                        }
                    }
                }
            } else {
                interfaceC6928NaJAFz = interfaceC6879NYw2.AFz();
            }
            InterfaceC6926NaH interfaceC6926NaHDcl3 = nwk.Dcl();
            String strDLA = interfaceC6926NaHDcl3 != null ? interfaceC6926NaHDcl3.DLA() : null;
            InterfaceC6926NaH interfaceC6926NaHDcl4 = nwk.Dcl();
            String id = (interfaceC6926NaHDcl4 == null || (nwjDQK = interfaceC6926NaHDcl4.DQK()) == null) ? null : nwjDQK.getId();
            InterfaceC6926NaH interfaceC6926NaHDcl5 = nwk.Dcl();
            if (interfaceC6926NaHDcl5 != null && (immutableListCu4 = interfaceC6926NaHDcl5.Cu4()) != null && (interfaceC6879NYw = (InterfaceC6879NYw) QJb.A0y(immutableListCu4)) != null && (interfaceC6815NWkAG0 = interfaceC6879NYw.AG0()) != null) {
                ImagineGeneratedMedia imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(imagineGeneratedMedia2.A01, interfaceC6815NWkAG0, null, null, imagineGeneratedMedia2.A09, null, strDLA, id, null, imagineGeneratedMedia2.A0K);
                if (imagineGeneratedMediaA05 != null) {
                    return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
                }
            }
            if (interfaceC6928NaJAFz != null) {
                gccBdu = interfaceC6928NaJAFz.Bdu();
            } else {
                gccBdu = null;
            }
            if (gccBdu == gcC.A02) {
                objA01 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
            } else {
                if (interfaceC6928NaJAFz != null) {
                    gccBdu2 = interfaceC6928NaJAFz.Bdu();
                } else {
                    gccBdu2 = null;
                }
                if (gccBdu2 == gcC.A04) {
                    if (nwk != null) {
                        interfaceC6944NaZDOq = null;
                    } else {
                        interfaceC6944NaZDOq = null;
                    }
                    String strDQv3 = interfaceC6928NaJAFz.DQv();
                    if (interfaceC6944NaZDOq != null) {
                        strDJW = interfaceC6944NaZDOq.DJW();
                        strB9r = interfaceC6944NaZDOq.B9r();
                        strBBZ = interfaceC6944NaZDOq.BBZ();
                        strBUJ = interfaceC6944NaZDOq.BUJ();
                        jFlB7X = interfaceC6944NaZDOq.B7X();
                        if (jFlB7X != null) {
                            strName = jFlB7X.name();
                        }
                    } else {
                        strDJW = null;
                        strB9r = null;
                        strBBZ = null;
                        strBUJ = null;
                    }
                    objA01 = new ImagineError.QuotaExhausted(strDQv3, strDJW, strB9r, strBBZ, strBUJ, strName);
                } else {
                    if (interfaceC6928NaJAFz != null) {
                        gccBdu3 = interfaceC6928NaJAFz.Bdu();
                    } else {
                        gccBdu3 = null;
                    }
                    if (gccBdu3 != gcC.A03) {
                        if (interfaceC6928NaJAFz != null) {
                            strName = interfaceC6928NaJAFz.DQv();
                            zAyz = interfaceC6928NaJAFz.Ayz();
                        }
                        objA01 = new ImagineError.Unknown(strName, zAyz);
                    } else {
                        if (nwk != null) {
                            interfaceC6944NaZDOq = null;
                        } else {
                            interfaceC6944NaZDOq = null;
                        }
                        String strDQv4 = interfaceC6928NaJAFz.DQv();
                        if (interfaceC6944NaZDOq != null) {
                            strDJW = interfaceC6944NaZDOq.DJW();
                            strB9r = interfaceC6944NaZDOq.B9r();
                            strBBZ = interfaceC6944NaZDOq.BBZ();
                            strBUJ = interfaceC6944NaZDOq.BUJ();
                            jFlB7X = interfaceC6944NaZDOq.B7X();
                            if (jFlB7X != null) {
                                strName = jFlB7X.name();
                            }
                        } else {
                            strDJW = null;
                            strB9r = null;
                            strBBZ = null;
                            strBUJ = null;
                        }
                        objA01 = new ImagineError.QuotaExhausted(strDQv4, strDJW, strB9r, strBBZ, strBUJ, strName);
                    }
                }
            }
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final Object A06(String str, 5Bx r9) {
        boolean z;
        NGZ ngz;
        InterfaceC6878NYv interfaceC6878NYvDci;
        if (r9 instanceof NGZ) {
            z = ((NGZ) r9).$t == 13;
        }
        if (z) {
            ngz = (NGZ) r9;
            int i = ngz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngz.A00 = i - Integer.MIN_VALUE;
            } else {
                ngz = new NGZ(this, r9, 13);
            }
        } else {
            ngz = new NGZ(this, r9, 13);
        }
        Object objA01 = ngz.A03;
        1HI r6 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            try {
                Object objA0n = 7Bs.A0n("create", C4887MdI.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineDownloadMediaQuery.BuilderForMediaId");
                C5667Mtb c5667Mtb = (C5667Mtb) objA0n;
                csz.A0n(str);
                c5667Mtb.A01.A06("media_id", str);
                5Mf r1 = c5667Mtb.ASe();
                r1.setNetworkTimeoutSeconds(this.A00);
                5tF r0 = this.A01;
                ngz.A01 = str;
                ngz.A02 = null;
                ngz.A00 = 1;
                objA01 = 8Fl.A01(r0, r1, ngz);
                if (objA01 == r6) {
                    return r6;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            str = (String) ngz.A01;
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (!(afsVar instanceof 8Jm)) {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            0sS.A0E("ImagineEditCanvas", 002.A0J(((M4F) afsVar).A00, ", error=", 001.A0w("fetchMediaUrl failed: mediaId=", str)));
            return null;
        }
        NWH nwh = (NWH) HqD.A0n(afsVar);
        if (nwh == null || (interfaceC6878NYvDci = nwh.Dci()) == null || !interfaceC6878NYvDci.DBa()) {
            return null;
        }
        return interfaceC6878NYvDci.DP6();
    }
}
