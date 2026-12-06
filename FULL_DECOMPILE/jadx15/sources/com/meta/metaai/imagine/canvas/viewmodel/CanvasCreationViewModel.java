package com.meta.metaai.imagine.canvas.viewmodel;

import X.001;
import X.04M;
import X.04P;
import X.072;
import X.0V2;
import X.18k;
import X.19A;
import X.1G9;
import X.1HI;
import X.1bk;
import X.1wa;
import X.39B;
import X.4HW;
import X.5Bx;
import X.5Jf;
import X.5Mf;
import X.7Br;
import X.ANM;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1604L6x;
import X.C4778MbV;
import X.C4836McS;
import X.C4840McX;
import X.C5081Mge;
import X.C5108Mh8;
import X.C5243MkT;
import X.C5666Mta;
import X.C6085N1j;
import X.C6088N1m;
import X.C6089N1n;
import X.C6090N1o;
import X.C6091N1p;
import X.C6092N1q;
import X.C6093N1r;
import X.C6351NCa;
import X.C6367NCr;
import X.C6447NHu;
import X.C6567NMp;
import X.Dhg;
import X.EnumC4081MBb;
import X.Fuk;
import X.Fv2;
import X.Fv4;
import X.InterfaceC6707NSb;
import X.InterfaceC6751NTv;
import X.M52;
import X.MCF;
import X.MTH;
import X.MU1;
import X.MZv;
import X.N4O;
import X.NGT;
import X.NIA;
import X.NON;
import X.NRG;
import X.NTZ;
import X.Yoq;
import X.csz;
import X.fum;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CanvasCreationViewModel extends AndroidViewModel {
    public Application A00;
    public InterfaceC6707NSb A01;
    public NTZ A02;
    public C4840McX A03;
    public ImagineCanvasDataRepository A04;
    public ImagineCanvasParams A05;
    public EnumC4081MBb A06;
    public C5081Mge A07;
    public InterfaceC6751NTv A08;
    public List A09;
    public List A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public fum A0F;
    public ANM A0G;
    public 5Jf A0H;
    public 5Jf A0I;
    public Yoq A0J;
    public Yoq A0K;
    public Fuk A0L;
    public Fuk A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public String[] A0Q;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static final 1HI A00(CanvasCreationViewModel canvasCreationViewModel, 5Bx r6) throws 0V2 {
        NGT ngt;
        if (r6 instanceof NGT) {
            ngt = (NGT) r6;
            if (ngt.$t == 4) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(canvasCreationViewModel, r6, 4);
                }
            } else {
                ngt = new NGT(canvasCreationViewModel, r6, 4);
            }
        } else {
            ngt = new NGT(canvasCreationViewModel, r6, 4);
        }
        Object obj = ngt.A01;
        1HI r3 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(obj);
            Fuk fuk = canvasCreationViewModel.A04.A08;
            C6367NCr c6367NCrA00 = C6367NCr.A00(canvasCreationViewModel, 65);
            ngt.A00 = 1;
            if (fuk.collect(c6367NCrA00, ngt) == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        throw Dhg.A0r();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static final 1HI A01(CanvasCreationViewModel canvasCreationViewModel, 5Bx r6) throws 0V2 {
        NGT ngt;
        if (r6 instanceof NGT) {
            ngt = (NGT) r6;
            if (ngt.$t == 5) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(canvasCreationViewModel, r6, 5);
                }
            } else {
                ngt = new NGT(canvasCreationViewModel, r6, 5);
            }
        } else {
            ngt = new NGT(canvasCreationViewModel, r6, 5);
        }
        Object obj = ngt.A01;
        1HI r3 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(obj);
            Fuk fuk = canvasCreationViewModel.A04.A09;
            C6367NCr c6367NCrA00 = C6367NCr.A00(canvasCreationViewModel, 66);
            ngt.A00 = 1;
            if (fuk.collect(c6367NCrA00, ngt) == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        throw Dhg.A0r();
    }

    public static final void A02(C4840McX c4840McX, CanvasCreationViewModel canvasCreationViewModel) {
        Object value;
        M52 m52;
        if (c4840McX.A02 == MCF.VIDEO && (c4840McX = c4840McX.A01) == null) {
            return;
        }
        if (canvasCreationViewModel.A05.A0d) {
            canvasCreationViewModel.A04.A05();
        }
        Yoq yoq = canvasCreationViewModel.A0J;
        do {
            value = yoq.getValue();
            m52 = new M52();
            m52.A00 = c4840McX;
        } while (!AbstractC1600L6t.A1a(value, m52, yoq));
    }

    public static final void A03(CanvasCreationViewModel canvasCreationViewModel, String str) {
        canvasCreationViewModel.A0I.AUe((CancellationException) null);
        ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel.A04;
        Yoq yoq = imagineCanvasDataRepository.A06;
        while (!yoq.AYl(yoq.getValue(), N4O.A00)) {
        }
        ImagineCanvasNetworkService imagineCanvasNetworkService = imagineCanvasDataRepository.A04;
        04P r1 = GraphQlCallInput.A02;
        String str2 = imagineCanvasNetworkService.A04;
        csz.A0n(str2);
        072 r8 = 7Br.A0K(r1, str2, "surface");
        String str3 = imagineCanvasNetworkService.A05;
        if (str3 != null) {
            072.A00(r8, str3, "surface_string_override");
        }
        C5666Mta c5666MtaA00 = MTH.A00();
        String str4 = str;
        if (str == null) {
            str4 = "";
        }
        GraphQlQueryParamSet graphQlQueryParamSet = c5666MtaA00.A01;
        graphQlQueryParamSet.A06("prompt", str4);
        GraphQlQueryParamSet.A00(r8, graphQlQueryParamSet, "surface");
        graphQlQueryParamSet.A06("canvas_type", "CREATE");
        1bk r2 = AbstractC1604L6x.A0A(imagineCanvasNetworkService);
        AbstractC1604L6x.A0s(r2, imagineCanvasNetworkService);
        graphQlQueryParamSet.A01(r2, "entrypoint_params");
        5Mf r3 = c5666MtaA00.ASe();
        MZv mZv = imagineCanvasNetworkService.A03;
        if (str == null) {
            str = "";
        }
        canvasCreationViewModel.A0I = 1wa.A03(imagineCanvasDataRepository.A05, AbstractC1601L6u.A0g(new NIA(imagineCanvasDataRepository, null, 33), new C6351NCa(MU1.A00(mZv.A00(str), r3), 2)));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    public static final void A04(CanvasCreationViewModel canvasCreationViewModel, String str) {
        Object value;
        C4836McS c4836McS;
        C4778MbV c4778MbV;
        boolean z;
        Iterator it = canvasCreationViewModel.A09.iterator();
        while (it.hasNext()) {
            ((5Jf) it.next()).AUe((CancellationException) null);
        }
        canvasCreationViewModel.A09 = 001.A0z();
        String strA12 = 4HW.A12(str);
        EnumC4081MBb enumC4081MBb = canvasCreationViewModel.A06;
        InterfaceC6751NTv interfaceC6751NTv = canvasCreationViewModel.A08;
        if (interfaceC6751NTv.Dxz()) {
            Yoq yoq = canvasCreationViewModel.A0K;
            do {
                value = yoq.getValue();
                c4836McS = (C4836McS) value;
                c4778MbV = c4836McS.A01;
                boolean z2 = c4778MbV == null;
                if (!c4836McS.A08) {
                    z = z2;
                }
            } while (!yoq.AYl(value, C4836McS.A00(c4778MbV, null, c4836McS.A02, c4836McS.A03, c4836McS.A04, c4836McS.A05, c4836McS.A06, c4836McS.A08, z, false, c4836McS.A0B, true)));
        }
        interfaceC6751NTv.As0(C6567NMp.A08(141), new NON(canvasCreationViewModel, enumC4081MBb, strA12, 14), canvasCreationViewModel.A05.A01);
    }

    public static final boolean A05(CanvasCreationViewModel canvasCreationViewModel, String str) {
        if (str != null) {
            List list = canvasCreationViewModel.A0A;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((19A) it.next()).A0A(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void A06(NRG nrg) {
        C6085N1j c6085N1j;
        String str;
        if (nrg instanceof C6088N1m) {
            C6088N1m c6088N1m = (C6088N1m) nrg;
            int i = c6088N1m.A00;
            this.A07.A01(new C5108Mh8(Fv4.A0l(this.A00, Integer.valueOf(i), c6088N1m.A01, 2132029592), null));
            return;
        }
        if (nrg instanceof C6092N1q) {
            c6085N1j = (C6085N1j) this.A02;
            C6085N1j.A00(c6085N1j).put("current_screen", "results");
            str = "screen_impression";
        } else if (nrg instanceof C6089N1n) {
            NTZ ntz = this.A02;
            C6089N1n c6089N1n = (C6089N1n) nrg;
            String str2 = c6089N1n.A00;
            String str3 = c6089N1n.A02;
            String str4 = c6089N1n.A03;
            String str5 = c6089N1n.A01;
            c6085N1j = (C6085N1j) ntz;
            csz.A0q(str2, 0);
            Map mapA00 = C6085N1j.A00(c6085N1j);
            AbstractC1601L6u.A1W("current_screen", "results", str2, mapA00);
            AbstractC1600L6t.A1Y(str3, Fv2.A00(28), mapA00);
            AbstractC1600L6t.A1Y(str4, "request_id", mapA00);
            AbstractC1600L6t.A1Y(str5, "prompt_id", mapA00);
            str = "imagine_media_impression";
        } else if (nrg instanceof C6091N1p) {
            c6085N1j = (C6085N1j) this.A02;
            C6085N1j.A00(c6085N1j).put("current_screen", "results");
            str = "tap_prompt_bar";
        } else if (nrg instanceof C6090N1o) {
            c6085N1j = (C6085N1j) this.A02;
            Map mapA01 = C6085N1j.A00(c6085N1j);
            mapA01.put("current_screen", "results");
            mapA01.put("button_name", "hamburger");
            str = "ui_button_tap";
        } else {
            if (!(nrg instanceof C6093N1r)) {
                throw 18k.A1A();
            }
            c6085N1j = (C6085N1j) this.A02;
            Map map = c6085N1j.A04;
            map.clear();
            map.put("content_type", "result_images");
            map.put("current_screen", "results");
            str = "scroll_content";
        }
        C6085N1j.A04(c6085N1j, str, false);
    }

    public final void A07(CharSequence charSequence) {
        csz.A0n(charSequence);
        NTZ ntz = this.A02;
        boolean z = ((C4836McS) this.A0M.getValue()).A08;
        C6085N1j c6085N1j = (C6085N1j) ntz;
        C6085N1j.A01(c6085N1j);
        C6085N1j.A02(c6085N1j, "model_request_sent");
        c6085N1j.A04.put("current_screen", z ? "prompt" : "results");
        A04(this, charSequence.toString());
    }

    public final void A08(boolean z) {
        String str;
        String str2;
        boolean z2;
        NTZ ntz = this.A02;
        C4840McX c4840McX = this.A03;
        if (c4840McX != null) {
            str = c4840McX.A0A;
            str2 = c4840McX.A04;
        } else {
            str = null;
            str2 = null;
        }
        C6085N1j c6085N1j = (C6085N1j) ntz;
        Map mapA00 = C6085N1j.A00(c6085N1j);
        AbstractC1600L6t.A1Y(str, "response_id", mapA00);
        AbstractC1600L6t.A1Y(str2, "media_id", mapA00);
        C6085N1j.A02(c6085N1j, "media_creation_finish");
        if (!z) {
            if (this.A05.A0d) {
                this.A04.A05();
            }
            fum fumVar = this.A0F;
            C4840McX c4840McX2 = this.A03;
            if (c4840McX2 == null) {
                throw 001.A0P();
            }
            fumVar.invoke(Collections.singletonList(c4840McX2), this.A0G);
            return;
        }
        C4778MbV c4778MbV = ((C4836McS) this.A0M.getValue()).A00;
        if (c4778MbV != null) {
            List list = c4778MbV.A01;
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4840McX c4840McX3 = ((C5243MkT) it.next()).A00;
                if (c4840McX3 != null) {
                    arrayListA0z.add(c4840McX3);
                }
            }
            if (arrayListA0z.isEmpty()) {
                return;
            }
            ArrayList arrayListA02 = 39B.A02(arrayListA0z);
            Iterator it2 = arrayListA0z.iterator();
            while (it2.hasNext()) {
                arrayListA02.add(((C4840McX) it2.next()).A04);
            }
            if ((arrayListA0z instanceof Collection) && arrayListA0z.isEmpty()) {
                z2 = false;
            } else {
                Iterator it3 = arrayListA0z.iterator();
                while (it3.hasNext()) {
                    if (((C4840McX) it3.next()).A02 == MCF.VIDEO) {
                        z2 = true;
                    }
                }
                z2 = false;
            }
            1G9.A07(new C6447NHu(arrayListA02, this, arrayListA0z, null, 7, z2), ViewModelKt.getViewModelScope(this));
        }
    }
}
