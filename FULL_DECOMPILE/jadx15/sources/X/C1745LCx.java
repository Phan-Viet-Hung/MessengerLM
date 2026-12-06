package X;

import android.webkit.URLUtil;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository$editImage$1;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LCx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1745LCx extends AndroidViewModel {
    public InterfaceC6707NSb A00;
    public NRF A01;
    public C5310MmB A02;
    public ImagineEditRepository A03;
    public C4693Ma0 A04;
    public ImagineEditParams A05;
    public MediaEditParams A06;
    public PopoverParams A07;
    public InterfaceC6751NTv A08;
    public java.util.Map A09;
    public Function1 A0A;
    public Function1 A0B;
    public Scg A0C;
    public Scg A0D;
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

    public static final float A00(C1745LCx c1745LCx) {
        Integer num;
        MediaEditParams mediaEditParams = c1745LCx.A06;
        if (mediaEditParams != null && (num = mediaEditParams.A05) != null) {
            float fIntValue = num.intValue();
            Integer num2 = mediaEditParams.A04;
            if (num2 != null) {
                float fIntValue2 = num2.intValue();
                if (fIntValue != 0.0f && fIntValue2 != 0.0f) {
                    return fIntValue / fIntValue2;
                }
            }
        }
        return c1745LCx.A05.A01.value;
    }

    @NeverInline
    public static final MHN A01(C1745LCx c1745LCx) {
        Integer num;
        MediaEditParams mediaEditParams = c1745LCx.A06;
        if (mediaEditParams != null && (num = mediaEditParams.A02) != 0Rv.A00) {
            if (num == 0Rv.A01) {
                return MHN.GENERATED_MEMU;
            }
            Boolean bool = mediaEditParams.A01;
            if (!18n.A1U(bool) && 18m.A1V(bool, false)) {
                return MHN.UPLOADED;
            }
        }
        return MHN.GENERATED;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    public static final void A02(C1745LCx c1745LCx, Boolean bool, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        Yoq yoq = c1745LCx.A0G;
        PromptParams promptParams = c1745LCx.A05.A07;
        if (promptParams == null || !promptParams.A03) {
            z = bool != null ? bool.booleanValue() : ((C5150Mhp) yoq.getValue()).A03;
        }
        if (promptParams != null) {
            z2 = promptParams.A02;
            z3 = promptParams.A04;
        } else {
            z2 = false;
            z3 = true;
        }
        yoq.G16(new C5150Mhp(str, null, z, false, false, z2, z3, false));
    }

    public static final void A03(C1745LCx c1745LCx, Integer num, String str) {
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object value;
        N2E n2e;
        NRK n2y;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        boolean z;
        boolean z2;
        AbstractC4271MIu abstractC4271MIu;
        float f;
        boolean z3;
        List list;
        if (QJX.A19(str)) {
            return;
        }
        c1745LCx.A0M = true;
        ImagineEditRepository imagineEditRepository = c1745LCx.A03;
        Yoq yoq = imagineEditRepository.A08;
        if (AbstractC1603L6w.A0e(yoq).A01.isEmpty() || (imagineGeneratedMedia = ((C5139Mhe) QJb.A0x(AbstractC1603L6w.A0e(yoq).A01)).A01) == null) {
            return;
        }
        String str2 = imagineGeneratedMedia.A0G;
        boolean zIsFileUrl = URLUtil.isFileUrl(str2);
        Yoq yoq2 = c1745LCx.A0E;
        if (!(yoq2.getValue() instanceof C3937M5c)) {
            while (!yoq2.AYl(yoq2.getValue(), C3937M5c.A00)) {
            }
        }
        Yoq yoq3 = c1745LCx.A0F;
        do {
            value = yoq3.getValue();
            C3944M5j c3944M5j = (C3944M5j) value;
            n2e = N2E.A00;
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                N2I n2i = new N2I();
                n2i.A00 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                n2y = n2i;
            } else {
                if (iIntValue != 1) {
                    throw 18k.A1A();
                }
                n2y = new N2Y(null, str);
            }
            imagineGeneratedMedia2 = c3944M5j.A04;
            z = c3944M5j.A09;
            z2 = c3944M5j.A08;
            abstractC4271MIu = c3944M5j.A02;
            f = c3944M5j.A00;
            z3 = c3944M5j.A0A;
            list = c3944M5j.A06;
            csz.A0h(abstractC4271MIu);
        } while (!yoq3.AYl(value, new C3944M5j(n2e, abstractC4271MIu, n2y, imagineGeneratedMedia2, null, list, f, z, z2, false, z3)));
        1G9.A07(new C6450NHx(imagineEditRepository, str, null, (5Jf) c1745LCx.A09.get(str2), zIsFileUrl), imagineEditRepository.A06);
        A02(c1745LCx, true, null);
    }

    public static final void A04(C1745LCx c1745LCx, String str) {
        Object value;
        N2E n2e;
        N2Y n2y;
        ImagineGeneratedMedia imagineGeneratedMedia;
        boolean z;
        boolean z2;
        AbstractC4271MIu abstractC4271MIu;
        float f;
        boolean z3;
        List list;
        c1745LCx.A0M = true;
        c1745LCx.A0O = true;
        String strA12 = 4HW.A12(str);
        c1745LCx.A02.A05();
        NRF nrf = c1745LCx.A01;
        if (nrf != null) {
            C6086N1k.A00((C6086N1k) nrf, "generate_button_click");
        }
        if (QJX.A19(strA12)) {
            return;
        }
        Yoq yoq = c1745LCx.A0F;
        ImagineGeneratedMedia imagineGeneratedMedia2 = ((C3944M5j) yoq.getValue()).A04;
        if (imagineGeneratedMedia2 == null) {
            return;
        }
        do {
            value = yoq.getValue();
            C3944M5j c3944M5j = (C3944M5j) value;
            n2e = N2E.A00;
            n2y = new N2Y(null, strA12);
            imagineGeneratedMedia = c3944M5j.A04;
            z = c3944M5j.A09;
            z2 = c3944M5j.A08;
            abstractC4271MIu = c3944M5j.A02;
            f = c3944M5j.A00;
            z3 = c3944M5j.A0A;
            list = c3944M5j.A06;
            csz.A0h(abstractC4271MIu);
        } while (!yoq.AYl(value, new C3944M5j(n2e, abstractC4271MIu, n2y, imagineGeneratedMedia, null, list, f, z, z2, false, z3)));
        if (c1745LCx.A05.A03 == ImagineFeature.EDIT_BACKDROP) {
            A03(c1745LCx, 0Rv.A01, strA12);
        } else {
            MediaEditParams mediaEditParams = c1745LCx.A06;
            boolean zA1W = 001.A1W(mediaEditParams != null ? mediaEditParams.A02 : null, 0Rv.A01);
            boolean zA08 = C5340Mmk.A08(c1745LCx.A00);
            ImagineEditRepository imagineEditRepository = c1745LCx.A03;
            1G9.A07(new ImagineEditRepository$editImage$1(imagineEditRepository, imagineGeneratedMedia2, strA12, null, null, zA1W, zA08), imagineEditRepository.A06);
        }
        A02(c1745LCx, true, null);
    }

    public static final void A05(C1745LCx c1745LCx, fum fumVar, Scg scg) {
        1G9.A07(new NIC(fumVar, scg, c1745LCx, null, 55), ViewModelKt.getViewModelScope(c1745LCx));
    }

    @NeverInline
    public static final boolean A06(C1745LCx c1745LCx) {
        return ((C5104Mh4) c1745LCx.A03.A0B.getValue()).A01.size() > 1;
    }

    public final void A07() {
        NRF nrf = this.A01;
        if (nrf != null) {
            C6086N1k.A00((C6086N1k) nrf, "download_button_click");
        }
        ImagineGeneratedMedia imagineGeneratedMediaA01 = ((AbstractC4346MLr) this.A0F.getValue()).A01();
        if (imagineGeneratedMediaA01 != null) {
            ImagineEditRepository imagineEditRepository = this.A03;
            if (imagineEditRepository.A0C) {
                ((C4330MLb) 1DJ.A06(imagineEditRepository.A01, 131281)).A01 = AbstractC1603L6w.A0e(imagineEditRepository.A08);
            }
            NRF nrf2 = this.A01;
            if (nrf2 != null) {
                C6086N1k.A00((C6086N1k) nrf2, "download_button_click");
            }
            this.A0A.invoke(new N2Z(imagineGeneratedMediaA01.A00, imagineGeneratedMediaA01.A01, imagineGeneratedMediaA01.A08, imagineGeneratedMediaA01.A0G, imagineGeneratedMediaA01.A0A, imagineGeneratedMediaA01.A0C, imagineGeneratedMediaA01.A0D, 0, 1, true));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    public final void A08() {
        boolean z;
        String str;
        C3944M5j c3944M5j = (C3944M5j) this.A0F.getValue();
        NRF nrf = this.A01;
        if (nrf != null) {
            ImagineGeneratedMedia imagineGeneratedMediaA01 = c3944M5j.A01();
            String str2 = null;
            if (imagineGeneratedMediaA01 != null) {
                str = imagineGeneratedMediaA01.A08;
                str2 = imagineGeneratedMediaA01.A0D;
            } else {
                str = null;
            }
            C6086N1k c6086N1k = (C6086N1k) nrf;
            java.util.Map map = c6086N1k.A03;
            AbstractC1600L6t.A1Y(str, "media_id", map);
            AbstractC1600L6t.A1Y(str2, "response_id", map);
            C6086N1k.A00(c6086N1k, "done_click");
        }
        ImagineGeneratedMedia imagineGeneratedMediaA02 = c3944M5j.A01();
        if (imagineGeneratedMediaA02 != null) {
            boolean z2 = c3944M5j.A09;
            ImagineEditRepository imagineEditRepository = this.A03;
            if (imagineEditRepository.A0C) {
                ((C4330MLb) 1DJ.A06(imagineEditRepository.A01, 131281)).A01 = AbstractC1603L6w.A0e(imagineEditRepository.A08);
            }
            C5139Mhe c5139MheA04 = imagineEditRepository.A04();
            if (c5139MheA04 != null) {
                z = c5139MheA04.A05;
            }
            Function1 function1 = this.A0A;
            N2U n2u = new N2U();
            n2u.A01 = imagineGeneratedMediaA02;
            n2u.A02 = z2;
            n2u.A00 = 0;
            n2u.A03 = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(n2u);
        }
    }

    public final void A09(NRK nrk) {
        InterfaceC6751NTv interfaceC6751NTv;
        int i;
        C6086N1k c6086N1k;
        String str;
        Function0 function0A00;
        int i2;
        Object value;
        String strA0b;
        C3938M5d c3938M5d;
        ImagineGeneratedMedia imagineGeneratedMedia;
        boolean z;
        boolean z2;
        NRJ nrj;
        NRK nrk2;
        boolean z3;
        float f;
        boolean z4;
        List list;
        if (!(nrk instanceof N2H)) {
            if (!(nrk instanceof C6102N2c)) {
                if (nrk instanceof N2J) {
                    String str2 = ((N2J) nrk).A00;
                    A02(this, null, 0SF.A0b(str2, " "));
                    Yoq yoq = this.A0F;
                    do {
                        value = yoq.getValue();
                        C3944M5j c3944M5j = (C3944M5j) value;
                        strA0b = 0SF.A0b(str2, " ");
                        c3938M5d = C3938M5d.A00;
                        imagineGeneratedMedia = c3944M5j.A04;
                        z = c3944M5j.A09;
                        z2 = c3944M5j.A08;
                        nrj = c3944M5j.A01;
                        nrk2 = c3944M5j.A03;
                        z3 = c3944M5j.A07;
                        f = c3944M5j.A00;
                        z4 = c3944M5j.A0A;
                        list = c3944M5j.A06;
                        csz.A0i(nrj);
                    } while (!yoq.AYl(value, new C3944M5j(nrj, c3938M5d, nrk2, imagineGeneratedMedia, strA0b, list, f, z, z2, z3, z4)));
                    return;
                }
                if (nrk instanceof C6115N2p) {
                    interfaceC6751NTv = this.A08;
                    i2 = 142;
                } else {
                    if (nrk instanceof C6101N2b) {
                        Function1 function1 = this.A0B;
                        C3958M5x c3958M5x = new C3958M5x();
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (18n.A1W(c3958M5x, function1)) {
                            return;
                        }
                        A04(this, "Add me");
                        return;
                    }
                    if (nrk instanceof C6123N2x) {
                        NRF nrf = this.A01;
                        if (nrf != null) {
                            C6086N1k.A00((C6086N1k) nrf, "undo_button_click");
                        }
                        this.A03.A09();
                        return;
                    }
                    if (nrk instanceof C6114N2o) {
                        NRF nrf2 = this.A01;
                        if (nrf2 != null) {
                            C6086N1k.A00((C6086N1k) nrf2, "redo_button_click");
                        }
                        this.A03.A0A();
                        return;
                    }
                    if (nrk instanceof C6106N2g) {
                        NRK nrk3 = ((C3944M5j) this.A0F.getValue()).A03;
                        if (nrk3 != null) {
                            A09(nrk3);
                            return;
                        }
                        return;
                    }
                    if (nrk instanceof N2Y) {
                        interfaceC6751NTv = this.A08;
                        i = 65;
                    } else {
                        if (nrk instanceof N2P) {
                            String.valueOf(((N2P) nrk).A00);
                            if (this.A0O) {
                                NRF nrf3 = this.A01;
                                if (nrf3 != null) {
                                    C6086N1k.A00((C6086N1k) nrf3, "begin_typing");
                                }
                                this.A0O = false;
                                return;
                            }
                            return;
                        }
                        if (nrk instanceof C6113N2n) {
                            NRF nrf4 = this.A01;
                            if (nrf4 == null) {
                                return;
                            }
                            c6086N1k = (C6086N1k) nrf4;
                            str = "open_context_menu_three_dots";
                        } else {
                            if (nrk instanceof C6103N2d) {
                                0V3 r1 = this.A02.A05;
                                AbstractC1600L6t.A0Y(r1).markerPoint(325726718, "rendered");
                                AbstractC1600L6t.A0Y(r1).markerEnd(325726718, (short) 2);
                                return;
                            }
                            if (nrk instanceof C6109N2j) {
                                NRF nrf5 = this.A01;
                                if (nrf5 == null) {
                                    return;
                                }
                                c6086N1k = (C6086N1k) nrf5;
                                str = "add_button_click";
                            } else if (nrk instanceof C6112N2m) {
                                NRF nrf6 = this.A01;
                                if (nrf6 == null) {
                                    return;
                                }
                                c6086N1k = (C6086N1k) nrf6;
                                str = "remove_button_click";
                            } else if (nrk instanceof C6111N2l) {
                                NRF nrf7 = this.A01;
                                if (nrf7 == null) {
                                    return;
                                }
                                c6086N1k = (C6086N1k) nrf7;
                                str = "change_button_click";
                            } else if (nrk instanceof C6110N2k) {
                                NRF nrf8 = this.A01;
                                if (nrf8 == null) {
                                    return;
                                }
                                c6086N1k = (C6086N1k) nrf8;
                                str = "change_background_button_click";
                            } else {
                                if (!(nrk instanceof N2I)) {
                                    this.A0A.invoke(nrk);
                                    return;
                                }
                                NRF nrf9 = this.A01;
                                if (nrf9 != null) {
                                    C6086N1k.A00((C6086N1k) nrf9, "edit_suggestions_button_clicked");
                                }
                                interfaceC6751NTv = this.A08;
                                i = 66;
                            }
                        }
                    }
                    function0A00 = C6570NMs.A00(nrk, this, i);
                }
                interfaceC6751NTv.Arz(function0A00);
                return;
            }
            interfaceC6751NTv = this.A08;
            i2 = 141;
            function0A00 = C6556NMe.A02(this, i2);
            interfaceC6751NTv.Arz(function0A00);
            return;
        }
        C5310MmB c5310MmB = this.A02;
        c5310MmB.A08("rendered");
        C5310MmB.A00(c5310MmB).markerEnd(325724260, (short) 2);
        NRF nrf10 = this.A01;
        if (nrf10 == null) {
            return;
        }
        String str3 = ((N2H) nrk).A00;
        c6086N1k = (C6086N1k) nrf10;
        java.util.Map map = c6086N1k.A03;
        if (str3 == null) {
            str3 = "";
        }
        map.put("request_id", str3);
        str = "imagine_media_impression";
        C6086N1k.A00(c6086N1k, str);
    }

    public void onCleared() {
        java.util.Map map = this.A09;
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            Dhh.A1E(18m.A0f(itA17));
        }
        map.clear();
    }
}
