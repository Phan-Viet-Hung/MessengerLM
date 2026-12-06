package com.meta.metaai.imagine.canvas.viewmodel;

import X.04M;
import X.04P;
import X.072;
import X.0V2;
import X.18k;
import X.18n;
import X.18r;
import X.19A;
import X.1HI;
import X.1bk;
import X.1dx;
import X.1nX;
import X.1wa;
import X.39B;
import X.3CK;
import X.5Bx;
import X.5Jf;
import X.6Ca;
import X.7Br;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.AbstractC5342Mmm;
import X.C3916M4g;
import X.C3932M4x;
import X.C3933M4y;
import X.C3934M4z;
import X.C4809Mc1;
import X.C5691Mtz;
import X.C6085N1j;
import X.C6094N1t;
import X.C6095N1u;
import X.C6096N1v;
import X.C6097N1w;
import X.C6098N1x;
import X.C6099N1y;
import X.C6351NCa;
import X.C6367NCr;
import X.Dhg;
import X.EnumC4081MBb;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.M50;
import X.MB3;
import X.MBT;
import X.MTO;
import X.MU1;
import X.N1s;
import X.N1z;
import X.N20;
import X.N21;
import X.N22;
import X.N23;
import X.N24;
import X.N25;
import X.N26;
import X.N27;
import X.N28;
import X.N4O;
import X.NGT;
import X.NIA;
import X.NRH;
import X.NRW;
import X.NTZ;
import X.QJa;
import X.QJb;
import X.Yoq;
import X.b9B;
import X.csz;
import X.fum;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CanvasIcebreakersViewModel extends AndroidViewModel {
    public Application A00;
    public InterfaceC6707NSb A01;
    public NTZ A02;
    public ImagineCanvasDataRepository A03;
    public ImagineCanvasParams A04;
    public EnumC4081MBb A05;
    public MB3 A06;
    public b9B A07;
    public List A08;
    public Function1 A09;
    public fum A0A;
    public 3CK A0B;
    public 5Jf A0C;
    public 5Jf A0D;
    public Yoq A0E;
    public Yoq A0F;
    public Yoq A0G;
    public Fuk A0H;
    public Fuk A0I;
    public Fuk A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public String[] A0R;
    public boolean A0S;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static final 1HI A00(CanvasIcebreakersViewModel canvasIcebreakersViewModel, 5Bx r6) throws 0V2 {
        NGT ngt;
        if (r6 instanceof NGT) {
            ngt = (NGT) r6;
            if (ngt.$t == 6) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(canvasIcebreakersViewModel, r6, 6);
                }
            } else {
                ngt = new NGT(canvasIcebreakersViewModel, r6, 6);
            }
        } else {
            ngt = new NGT(canvasIcebreakersViewModel, r6, 6);
        }
        Object obj = ngt.A01;
        1HI r3 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(obj);
            Fuk fuk = canvasIcebreakersViewModel.A03.A08;
            C6367NCr c6367NCrA00 = C6367NCr.A00(canvasIcebreakersViewModel, 67);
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

    /* JADX WARN: Code duplicated, block: B:30:0x00df  */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public static final void A01(CanvasIcebreakersViewModel canvasIcebreakersViewModel) throws Exception {
        boolean z;
        1nX r2;
        String str;
        canvasIcebreakersViewModel.A0D.AUe((CancellationException) null);
        if (canvasIcebreakersViewModel.A0N) {
            z = canvasIcebreakersViewModel.A0K ? false : true;
        }
        ImagineCanvasDataRepository imagineCanvasDataRepository = canvasIcebreakersViewModel.A03;
        boolean z2 = !canvasIcebreakersViewModel.A04.A0T;
        C3916M4g c3916M4g = C3916M4g.A00;
        Yoq yoq = imagineCanvasDataRepository.A06;
        while (!yoq.AYl(yoq.getValue(), N4O.A00)) {
        }
        ImagineCanvasNetworkService imagineCanvasNetworkService = imagineCanvasDataRepository.A04;
        ImageAspectRatio imageAspectRatio = imagineCanvasDataRepository.A03;
        04P r1 = GraphQlCallInput.A02;
        String str2 = imagineCanvasNetworkService.A04;
        csz.A0n(str2);
        072 r10 = 7Br.A0K(r1, str2, "surface");
        String str3 = imagineCanvasNetworkService.A05;
        if (str3 != null) {
            072.A00(r10, str3, "surface_string_override");
        }
        1nX r3 = 39B.A05();
        r3.add("ICEBREAKER");
        if (!imagineCanvasNetworkService.A07) {
            r3.add("IMAGINE_SPOTLIGHT");
        }
        if (z) {
            r3.add("MEMU_SPOTLIGHT_NOT_ONBOARDED");
            r3.add("MEMU_SPOTLIGHT_ONBOARDED");
        }
        1nX r12 = 39B.A07(r3);
        1bk r4 = AbstractC1604L6x.A0A(imagineCanvasNetworkService);
        r4.A0F("surface", "CANVAS");
        boolean z3 = imagineCanvasNetworkService.A08;
        csz.A0n(imagineCanvasNetworkService.A02);
        List listA0L = 18r.A0L(new String[]{z3 ? "IMAGE_MODELS_3P_ENABLED" : null, null, null});
        if (listA0L.isEmpty()) {
            listA0L = null;
        }
        r4.A0G("wa_client_capabilities", listA0L);
        C5691Mtz c5691MtzA00 = MTO.A00();
        GraphQlQueryParamSet graphQlQueryParamSet = c5691MtzA00.A01;
        GraphQlQueryParamSet.A00(r10, graphQlQueryParamSet, "surface");
        graphQlQueryParamSet.A07("supported_unit_types", ImmutableList.copyOf(r12));
        graphQlQueryParamSet.A05("num_icebreakers", 4);
        graphQlQueryParamSet.A06("icebreaker_orientation", AbstractC5342Mmm.A07(imageAspectRatio));
        graphQlQueryParamSet.A01(r4, "entrypoint_params");
        graphQlQueryParamSet.A04("wa_user_is_memu_eligible", Boolean.valueOf(z));
        if (z) {
            str = z2 ? "IMAGINE" : "MEMU";
            r2 = 39B.A07(39B.A05());
            if (!r2.isEmpty()) {
                graphQlQueryParamSet.A01(new 1bk(r2, 227), "wa_intents_experiment_params");
            }
            1dx r5 = C5691Mtz.A00(c5691MtzA00);
            r5.A06(0L);
            r5.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
            canvasIcebreakersViewModel.A0D = 1wa.A03(imagineCanvasDataRepository.A05, new 6Ca(new NIA(imagineCanvasDataRepository, null, 31), new C6351NCa(MU1.A00(imagineCanvasNetworkService.A03.A00, r5), 3), 4));
        }
        graphQlQueryParamSet.A06("icebreaker_intent_filter", str);
        r2 = 39B.A07(39B.A05());
        if (!r2.isEmpty()) {
            graphQlQueryParamSet.A01(new 1bk(r2, 227), "wa_intents_experiment_params");
        }
        1dx r6 = C5691Mtz.A00(c5691MtzA00);
        r6.A06(0L);
        r6.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
        canvasIcebreakersViewModel.A0D = 1wa.A03(imagineCanvasDataRepository.A05, new 6Ca(new NIA(imagineCanvasDataRepository, null, 31), new C6351NCa(MU1.A00(imagineCanvasNetworkService.A03.A00, r6), 3), 4));
    }

    public static final void A02(CanvasIcebreakersViewModel canvasIcebreakersViewModel, EnumC4081MBb enumC4081MBb, String str, String str2) {
        Yoq yoq = canvasIcebreakersViewModel.A0E;
        while (!yoq.AYl(yoq.getValue(), new C3934M4z(enumC4081MBb, str, null, str2, QJa.A00))) {
        }
    }

    public static void A03(Object obj, Map map, int i) {
        map.put("content_type", obj);
        map.put("current_screen", "icebreakers");
        map.put("tile_index", String.valueOf(i));
    }

    public static final boolean A04(CanvasIcebreakersViewModel canvasIcebreakersViewModel, String str) {
        List list = canvasIcebreakersViewModel.A08;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((19A) it.next()).A0A(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void A05(NRH nrh) {
        Object value;
        C4809Mc1 c4809Mc1A00;
        NTZ ntz;
        String str;
        Object value2;
        C4809Mc1 c4809Mc1A01;
        Object c3934M4z;
        MBT mbt;
        boolean z;
        int i;
        String str2;
        C6085N1j c6085N1j;
        Map mapA00;
        String str3;
        C6085N1j c6085N1j2;
        Map mapA01;
        String str4;
        String str5;
        String str6;
        if (!(nrh instanceof N26)) {
            if (!(nrh instanceof N21)) {
                if (nrh.equals(N25.A00)) {
                    A01(this);
                    return;
                }
                if (nrh instanceof N1s) {
                    NTZ ntz2 = this.A02;
                    N1s n1s = (N1s) nrh;
                    z = n1s.A01;
                    i = n1s.A00;
                    str2 = "suggested";
                    c6085N1j = (C6085N1j) ntz2;
                    mapA00 = C6085N1j.A00(c6085N1j);
                    str3 = "spotlight";
                } else {
                    if (nrh.equals(N27.A00)) {
                        c6085N1j2 = (C6085N1j) this.A02;
                        mapA01 = C6085N1j.A00(c6085N1j2);
                        str4 = "spotlight";
                    } else if (nrh instanceof C6095N1u) {
                        C6095N1u c6095N1u = (C6095N1u) nrh;
                        boolean z2 = c6095N1u.A02;
                        C6085N1j c6085N1j3 = (C6085N1j) this.A02;
                        A03("suggestion", C6085N1j.A00(c6085N1j3), c6095N1u.A00);
                        C6085N1j.A03(c6085N1j3, "suggestion_tile_tap", "suggested", z2);
                        str5 = c6095N1u.A01.A09;
                    } else if (nrh.equals(N28.A00)) {
                        c6085N1j2 = (C6085N1j) this.A02;
                        mapA01 = C6085N1j.A00(c6085N1j2);
                        str4 = "suggestion";
                    } else {
                        if (!(nrh instanceof C6094N1t)) {
                            if (nrh instanceof C6096N1v) {
                                this.A02.EEn(((C6096N1v) nrh).A00);
                                A02(this, this.A05, null, "create_image");
                                return;
                            }
                            if (nrh instanceof C6098N1x) {
                                this.A02.EEn(((C6098N1x) nrh).A00);
                                c3934M4z = new C3932M4x();
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                if (!(nrh instanceof N1z)) {
                                    if (nrh instanceof C6097N1w) {
                                        ntz = this.A02;
                                        str = ((C6097N1w) nrh).A00;
                                    } else if (nrh instanceof C6099N1y) {
                                        ntz = this.A02;
                                        str = ((C6099N1y) nrh).A00;
                                    } else if (nrh instanceof N20) {
                                        ntz = this.A02;
                                        str = ((N20) nrh).A00;
                                    } else {
                                        if (nrh instanceof N22) {
                                            Yoq yoq = this.A0G;
                                            do {
                                                value2 = yoq.getValue();
                                                C4809Mc1 c4809Mc1 = (C4809Mc1) value2;
                                                NRW nrw = c4809Mc1.A01;
                                                ImageAspectRatio imageAspectRatio = c4809Mc1.A00;
                                                String str7 = c4809Mc1.A02;
                                                String str8 = c4809Mc1.A03;
                                                boolean z3 = c4809Mc1.A04;
                                                18n.A1B(nrw, imageAspectRatio, str7, str8);
                                                c4809Mc1A01 = C4809Mc1.A00(imageAspectRatio, nrw, str7, str8, z3);
                                                c4809Mc1A01.A05 = false;
                                            } while (!AbstractC1600L6t.A1a(value2, c4809Mc1A01, yoq));
                                            if (this.A06 == MB3.CANONICAL_CHAT) {
                                                this.A02.EEn("imagine_intents_meta_ai_chat_promotion_close");
                                                return;
                                            }
                                            return;
                                        }
                                        if (!nrh.equals(N24.A00)) {
                                            if (!nrh.equals(N23.A00)) {
                                                throw 18k.A1A();
                                            }
                                            Yoq yoq2 = this.A0G;
                                            do {
                                                value = yoq2.getValue();
                                                C4809Mc1 c4809Mc2 = (C4809Mc1) value;
                                                NRW nrw2 = c4809Mc2.A01;
                                                ImageAspectRatio imageAspectRatio2 = c4809Mc2.A00;
                                                String str9 = c4809Mc2.A02;
                                                String str10 = c4809Mc2.A03;
                                                boolean z4 = c4809Mc2.A04;
                                                18n.A1B(nrw2, imageAspectRatio2, str9, str10);
                                                c4809Mc1A00 = C4809Mc1.A00(imageAspectRatio2, nrw2, str9, str10, z4);
                                                c4809Mc1A00.A05 = false;
                                            } while (!AbstractC1600L6t.A1a(value, c4809Mc1A00, yoq2));
                                            this.A02.EEn("imagine_intents_meta_ai_chat_promotion_cta");
                                            Yoq yoq3 = this.A0E;
                                            while (!yoq3.AYl(yoq3.getValue(), M50.A00)) {
                                            }
                                            return;
                                        }
                                        if (this.A0S) {
                                            return;
                                        }
                                        this.A0S = true;
                                        ntz = this.A02;
                                        str = "imagine_intents_meta_ai_chat_promotion";
                                    }
                                    ntz.EEm(str);
                                    return;
                                }
                                this.A02.EEn(((N1z) nrh).A00);
                                c3934M4z = new C3934M4z(this.A05, null, null, "create_image", QJa.A00);
                            }
                            if (this.A0M && this.A0P) {
                                mbt = MBT.ImageAndVideo;
                            } else {
                                mbt = this.A0P ? MBT.VideoOnly : MBT.ImageOnly;
                            }
                            this.A0A.invoke(mbt, c3934M4z);
                            return;
                        }
                        NTZ ntz3 = this.A02;
                        C6094N1t c6094N1t = (C6094N1t) nrh;
                        z = c6094N1t.A01;
                        i = c6094N1t.A00;
                        str2 = "suggested";
                        c6085N1j = (C6085N1j) ntz3;
                        mapA00 = C6085N1j.A00(c6085N1j);
                        str3 = "suggestion";
                    }
                    mapA01.put("content_type", str4);
                    mapA01.put("current_screen", "icebreakers");
                    str6 = "scroll_content";
                }
                A03(str3, mapA00, i);
                C6085N1j.A03(c6085N1j, "suggestion_tile_impression", str2, z);
                return;
            }
            N21 n21 = (N21) nrh;
            SpotlightItem spotlightItem = n21.A02;
            int i2 = n21.A00;
            boolean z5 = n21.A03;
            C6085N1j c6085N1j4 = (C6085N1j) this.A02;
            A03("spotlight", C6085N1j.A00(c6085N1j4), i2);
            C6085N1j.A03(c6085N1j4, "suggestion_tile_tap", "suggested", z5);
            ImagineSuggestion imagineSuggestion = (ImagineSuggestion) QJb.A0y(spotlightItem.A02);
            if (imagineSuggestion == null || (str5 = imagineSuggestion.A09) == null) {
                return;
            }
            A06(str5, "presets");
            return;
        }
        c6085N1j2 = (C6085N1j) this.A02;
        C6085N1j.A00(c6085N1j2).put("current_screen", "icebreakers");
        str6 = "screen_impression";
        C6085N1j.A04(c6085N1j2, str6, false);
    }

    public final void A06(String str, String str2) {
        Object value;
        C3933M4y c3933M4y;
        csz.A0n(str);
        EnumC4081MBb enumC4081MBb = this.A05;
        if (!((this.A0N && A04(this, str)) || this.A04.A0T) || enumC4081MBb == EnumC4081MBb.CREATED) {
            A02(this, enumC4081MBb, str, str2);
            return;
        }
        Yoq yoq = this.A0E;
        do {
            value = yoq.getValue();
            c3933M4y = new C3933M4y();
            c3933M4y.A00 = str;
            c3933M4y.A01 = str2;
        } while (!AbstractC1600L6t.A1a(value, c3933M4y, yoq));
    }

    public void onCleared() {
        this.A0C = AbstractC1602L6v.A18(this.A0C);
        b9B b9b = this.A07;
        if (b9b != null) {
            b9b.A00();
        }
    }
}
