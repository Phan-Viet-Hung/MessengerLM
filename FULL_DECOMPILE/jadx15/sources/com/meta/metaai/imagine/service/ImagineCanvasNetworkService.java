package com.meta.metaai.imagine.service;

import X.001;
import X.04M;
import X.072;
import X.18k;
import X.18l;
import X.1HI;
import X.1bk;
import X.1dx;
import X.4HV;
import X.5Bx;
import X.5tF;
import X.7Br;
import X.7Bs;
import X.7Hy;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.AbstractC5295Mlp;
import X.AbstractC5342Mmm;
import X.C3916M4g;
import X.C4840McX;
import X.C4896MdR;
import X.C5340Mmk;
import X.C5679Mtn;
import X.C5690Mty;
import X.C6436NGe;
import X.C6564NMm;
import X.HqB;
import X.HqD;
import X.InterfaceC6707NSb;
import X.InterfaceC6815NWk;
import X.InterfaceC6816NWl;
import X.InterfaceC6817NWm;
import X.InterfaceC6874NYr;
import X.InterfaceC6892NZj;
import X.InterfaceC6928NaJ;
import X.JvL;
import X.KHi;
import X.M4F;
import X.MTF;
import X.MZv;
import X.NGa;
import X.NGb;
import X.NIA;
import X.NW2;
import X.NWA;
import X.NWB;
import X.QJb;
import X.aVt;
import X.afs;
import X.b0N;
import X.bsq;
import X.csz;
import X.gcC;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineError;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineCanvasNetworkService {
    public static final b0N A09 = aVt.A00;
    public static final bsq A0A = new bsq(100, true);
    public final int A00;
    public final Context A01;
    public final InterfaceC6707NSb A02;
    public final MZv A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    static {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030 A[PHI: r1
      0x0030: PHI (r1v1 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:3:0x0010, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    public ImagineCanvasNetworkService(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineSource imagineSource, String str, String str2, boolean z, boolean z2) {
        String strA01;
        this.A01 = context;
        this.A02 = interfaceC6707NSb;
        this.A06 = str2;
        this.A07 = z;
        this.A08 = z2;
        boolean z3 = false;
        if (imagineSource == ImagineSource.A0f) {
            z3 = true;
            if (str != null) {
                strA01 = str;
            } else {
                strA01 = AbstractC5295Mlp.A01(imagineSource);
            }
        } else {
            strA01 = AbstractC5295Mlp.A01(imagineSource);
        }
        this.A04 = strA01;
        this.A05 = z3 ? null : str;
        this.A03 = new MZv(context, interfaceC6707NSb);
        this.A00 = C5340Mmk.A00();
        csz.A0n(interfaceC6707NSb);
        C3916M4g c3916M4g = C3916M4g.A00;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final Object A00(Bitmap bitmap, 5Bx r9) {
        boolean z;
        C6436NGe c6436NGeA00;
        if (r9 instanceof C6436NGe) {
            z = ((C6436NGe) r9).$t == 12;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r9;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r9, 12);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r9, 12);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r5 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA01);
                long jA01 = HqB.A01(this.A00);
                NIA niaA01 = NIA.A01(bitmap, this, null, 82);
                c6436NGeA00.A01 = null;
                c6436NGeA00.A00 = 1;
                objA01 = 7Hy.A01(c6436NGeA00, niaA01, jA01);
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
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x0124  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b  */
    public final Object A01(C4840McX c4840McX, ImageAspectRatio imageAspectRatio, 5Bx r20) throws Exception {
        NGb nGb;
        Object objA01;
        InterfaceC6928NaJ interfaceC6928NaJAFz;
        C4840McX c4840McXA00;
        C6564NMm c6564NMmA05;
        InterfaceC6892NZj interfaceC6892NZjDcg;
        ImmutableList immutableListCu4;
        InterfaceC6874NYr interfaceC6874NYr;
        C4840McX c4840McX2 = c4840McX;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        if (r20 instanceof NGb) {
            nGb = (NGb) r20;
            if (nGb.$t == 8) {
                int i = nGb.A01;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGb.A01 = i - Integer.MIN_VALUE;
                } else {
                    nGb = new NGb(this, r20, 8);
                }
            } else {
                nGb = new NGb(this, r20, 8);
            }
        } else {
            nGb = new NGb(this, r20, 8);
        }
        Object objA02 = nGb.A05;
        1HI r6 = 1HI.A02;
        int i2 = nGb.A01;
        if (i2 == 0) {
            04M.A01(objA02);
            072 r1 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "actor_id");
            072.A00(r1, (Object) null, "client_mutation_id");
            072.A00(r1, (Object) null, "previous_image_id");
            072.A00(r1, (Object) null, "previous_media_id_source");
            072.A00(r1, c4840McX2.A04, "previous_image_id");
            072.A00(r1, 18l.A0f(), "client_mutation_id");
            if (!c4840McX2.A0F) {
                072.A00(r1, "INTENTS_EDIT", "previous_media_id_source");
            }
            C5679Mtn c5679MtnA00 = MTF.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = c5679MtnA00.A01;
            GraphQlQueryParamSet.A00(r1, graphQlQueryParamSet, "params");
            graphQlQueryParamSet.A06("surface", this.A04);
            graphQlQueryParamSet.A06("surface_string_override", this.A05);
            1bk r2 = AbstractC1604L6x.A0A(this);
            AbstractC1604L6x.A0s(r2, this);
            graphQlQueryParamSet.A01(r2, "entrypoint_params");
            1dx r3 = C5679Mtn.A00(c5679MtnA00);
            r3.setNetworkTimeoutSeconds(this.A00);
            5tF r0 = this.A03.A00(c4840McX2.A06);
            nGb.A02 = c4840McX2;
            nGb.A03 = imageAspectRatio2;
            nGb.A04 = null;
            nGb.A00 = 0;
            nGb.A01 = 1;
            objA02 = 8Fl.A01(r0, r3, nGb);
            if (objA02 == r6) {
                return r6;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            imageAspectRatio2 = (ImageAspectRatio) nGb.A03;
            c4840McX2 = (C4840McX) nGb.A02;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NW2 nw2 = (NW2) HqD.A0n(afsVar);
            if (nw2 == null || (interfaceC6892NZjDcg = nw2.Dcg()) == null || (immutableListCu4 = interfaceC6892NZjDcg.Cu4()) == null || (interfaceC6874NYr = (InterfaceC6874NYr) QJb.A0y(immutableListCu4)) == null) {
                interfaceC6928NaJAFz = null;
            } else {
                interfaceC6928NaJAFz = interfaceC6874NYr.AFz();
                InterfaceC6815NWk interfaceC6815NWkAG0 = interfaceC6874NYr.AG0();
                if (interfaceC6815NWkAG0 != null) {
                    c4840McXA00 = AbstractC5342Mmm.A00(interfaceC6815NWkAG0, imageAspectRatio2, c4840McX2.A06, null, null, null, c4840McX2.A0E);
                }
                if ((interfaceC6928NaJAFz != null ? interfaceC6928NaJAFz.Bdu() : null) == gcC.A03) {
                    objA01 = new ImagineError.QuotaExhausted(interfaceC6928NaJAFz.DQv(), null, null, null, null, null);
                } else {
                    c6564NMmA05 = C6564NMm.A05(43);
                    if (c4840McXA00 == null) {
                        return AbstractC1600L6t.A0e(c4840McXA00);
                    }
                    objA01 = c6564NMmA05.invoke();
                }
            }
            c4840McXA00 = null;
            if ((interfaceC6928NaJAFz != null ? interfaceC6928NaJAFz.Bdu() : null) == gcC.A03) {
                objA01 = new ImagineError.QuotaExhausted(interfaceC6928NaJAFz.DQv(), null, null, null, null, null);
            } else {
                c6564NMmA05 = C6564NMm.A05(43);
                if (c4840McXA00 == null) {
                    return AbstractC1600L6t.A0e(c4840McXA00);
                }
                objA01 = c6564NMmA05.invoke();
            }
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public final Object A02(String str, String str2, 5Bx r10) {
        boolean z;
        NGa nGa;
        InterfaceC6816NWl interfaceC6816NWlDcy;
        if (r10 instanceof NGa) {
            z = ((NGa) r10).$t == 7;
        }
        if (z) {
            nGa = (NGa) r10;
            int i = nGa.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                nGa.A00 = i - Integer.MIN_VALUE;
            } else {
                nGa = new NGa(this, r10, 7);
            }
        } else {
            nGa = new NGa(this, r10, 7);
        }
        Object objA01 = nGa.A05;
        1HI r6 = 1HI.A02;
        int i2 = nGa.A00;
        boolean z2 = true;
        if (i2 == 0) {
            04M.A01(objA01);
            072 r3 = 7Br.A0K(GraphQlCallInput.A02, str, 4HV.A00(1607));
            072.A00(r3, str2, "thread_key");
            try {
                Object objA13 = AbstractC1602L6v.A13(C4896MdR.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineSendMediaToChatMutation.BuilderForParams");
                C5690Mty c5690Mty = (C5690Mty) objA13;
                GraphQlQueryParamSet.A00(r3, c5690Mty.A01, "params");
                1dx r1 = C5690Mty.A00(c5690Mty);
                5tF r0 = this.A03.A00;
                NGa.A01(nGa, 1);
                objA01 = 8Fl.A01(r0, r1, nGa);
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
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof 8Jm) {
            InterfaceC6817NWm interfaceC6817NWm = (InterfaceC6817NWm) HqD.A0n(afsVar);
            if (interfaceC6817NWm == null || (interfaceC6816NWlDcy = interfaceC6817NWm.Dcy()) == null || !interfaceC6816NWlDcy.DBa()) {
            }
            return Boolean.valueOf(z2);
        }
        if (!(afsVar instanceof M4F)) {
            throw 18k.A1A();
        }
        z2 = false;
        return Boolean.valueOf(z2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:57:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public final Object A03(String str, List list, 5Bx r10) throws Exception {
        boolean z;
        NGa nGa;
        ImmutableList immutableListDcw;
        if (r10 instanceof NGa) {
            z = ((NGa) r10).$t == 6;
        }
        if (z) {
            nGa = (NGa) r10;
            int i = nGa.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                nGa.A00 = i - Integer.MIN_VALUE;
            } else {
                nGa = new NGa(this, r10, 6);
            }
        } else {
            nGa = new NGa(this, r10, 6);
        }
        Object objA01 = nGa.A05;
        1HI r6 = 1HI.A02;
        int i2 = nGa.A00;
        boolean z2 = true;
        if (i2 == 0) {
            04M.A01(objA01);
            1bk r3 = new 1bk(list, str, 225);
            try {
                Object objA0n = 7Bs.A0n("create", JvL.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineBulkSendMediaToChatMutation.BuilderForParams");
                KHi kHi = (KHi) objA0n;
                kHi.A01.A01(r3, "params");
                1dx r1 = KHi.A00(kHi);
                5tF r0 = this.A03.A00;
                NGa.A01(nGa, 1);
                objA01 = 8Fl.A01(r0, r1, nGa);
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
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        boolean z3 = false;
        if (afsVar instanceof 8Jm) {
            NWB nwb = (NWB) HqD.A0n(afsVar);
            if (nwb != null && (immutableListDcw = nwb.Dcw()) != null) {
                if (!(immutableListDcw instanceof Collection) || !immutableListDcw.isEmpty()) {
                    Iterator it = immutableListDcw.iterator();
                    do {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                    } while (!((NWA) it.next()).DBa());
                } else {
                    z2 = false;
                    break;
                }
                z3 = z2;
            }
        } else if (!(afsVar instanceof M4F)) {
            throw 18k.A1A();
        }
        return Boolean.valueOf(z3);
    }
}
