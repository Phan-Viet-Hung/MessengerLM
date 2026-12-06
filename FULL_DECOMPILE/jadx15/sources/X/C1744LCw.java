package X;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LCw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1744LCw extends AndroidViewModel {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5318MmN A02;
    public ImagineEditCanvasRepository A03;
    public ImagineEditCanvasParams A04;
    public C5081Mge A05;
    public InterfaceC6751NTv A06;
    public String A07;
    public String A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public fum A0G;
    public fum A0H;
    public 5Jf A0I;
    public 5Jf A0J;
    public Scg A0K;
    public Fuj A0L;
    public Yoq A0M;
    public Yoq A0N;
    public 4HU A0O;
    public Fuk A0P;
    public Fuk A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;

    public static final String A00(C5140Mhf c5140Mhf, C1744LCw c1744LCw) {
        if (c5140Mhf.A03 != null) {
            return "CANVAS_IMAGE";
        }
        switch (c1744LCw.A04.A02.A03.intValue()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                return "CANVAS_IMAGE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            default:
                return "META_AI_SENT_IMAGE";
            case 4:
                return "USER_SENT_IMAGE";
            case 5:
                return "USER_UPLOADED_IMAGE_HANDLE";
        }
    }

    public static final void A01(Bitmap bitmap, C1744LCw c1744LCw) {
        Object value;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object value2;
        int i;
        List list;
        if (bitmap.getHeight() != 0) {
            02y r12 = AbstractC1603L6w.A0s(bitmap.getWidth(), bitmap.getHeight());
            ImagineEditCanvasRepository imagineEditCanvasRepository = c1744LCw.A03;
            C5140Mhf c5140MhfA02 = imagineEditCanvasRepository.A02();
            if (c5140MhfA02 != null && (imagineGeneratedMedia = c5140MhfA02.A02) != null && !imagineGeneratedMedia.A0K.equals(r12)) {
                ImagineGeneratedMedia imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, null, null, r12, 8388479);
                boolean z = c5140MhfA02.A05;
                C5140Mhf c5140Mhf = new C5140Mhf(c5140MhfA02.A00, c5140MhfA02.A01, imagineGeneratedMediaA00, c5140MhfA02.A03, c5140MhfA02.A04, z);
                Yoq yoq = imagineEditCanvasRepository.A04;
                do {
                    value2 = yoq.getValue();
                    C5106Mh6 c5106Mh6 = (C5106Mh6) value2;
                    i = c5106Mh6.A00;
                    list = c5106Mh6.A01;
                    list.set(i, c5140Mhf);
                } while (!yoq.AYl(value2, new C5106Mh6(list, i)));
            }
            float fA0E = AbstractC1602L6v.A0E(r12) / 18k.A02(r12.second);
            Yoq yoq2 = c1744LCw.A0N;
            do {
                value = yoq2.getValue();
            } while (!yoq2.AYl(value, C5317MmK.A01(null, null, (C5317MmK) value, null, null, null, null, null, null, null, fA0E, 4193791, false, false, false, false, false, false, false)));
        }
    }

    public static final void A02(C5140Mhf c5140Mhf, C1744LCw c1744LCw, String str) {
        String str2;
        ImagineGeneratedMedia imagineGeneratedMedia;
        MediaEditE2eeParams mediaEditE2eeParams = null;
        c1744LCw.A03.A07(c5140Mhf, null);
        String strA00 = A00(c5140Mhf, c1744LCw);
        if ("USER_UPLOADED_IMAGE_HANDLE".equals(strA00) && (imagineGeneratedMedia = c5140Mhf.A02) != null && imagineGeneratedMedia.A08.length() == 0) {
            c1744LCw.A0I = 1G9.A04(1GE.A00, new NI3(c1744LCw.A00, c1744LCw, imagineGeneratedMedia.A0G, null, 6), ViewModelKt.getViewModelScope(c1744LCw));
        } else {
            ImagineGeneratedMedia imagineGeneratedMedia2 = c5140Mhf.A02;
            if ((imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A00 : null) == MCF.IMAGE) {
                if (imagineGeneratedMedia2 != null) {
                    str2 = imagineGeneratedMedia2.A08;
                    mediaEditE2eeParams = imagineGeneratedMedia2.A03;
                } else {
                    str2 = null;
                }
                A03(c1744LCw, mediaEditE2eeParams, str2, strA00);
            } else {
                if ((imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A00 : null) == MCF.VIDEO) {
                    1G9.A07(new NI9(c5140Mhf, c1744LCw, null, 23), ViewModelKt.getViewModelScope(c1744LCw));
                }
            }
        }
        if (str == null || QJX.A19(str)) {
            return;
        }
        A05(c1744LCw, str);
    }

    public static final void A03(C1744LCw c1744LCw, MediaEditE2eeParams mediaEditE2eeParams, String str, String str2) {
        1G9.A07(new NHe(mediaEditE2eeParams, c1744LCw, str, str2, null, 6), ViewModelKt.getViewModelScope(c1744LCw));
    }

    public static final void A04(C1744LCw c1744LCw, ImagineError imagineError, ImagineGeneratedMedia imagineGeneratedMedia, String str, boolean z) {
        Object value;
        Object value2;
        M60 m60;
        Object value3;
        if (imagineError instanceof ImagineError.QuotaExhausted) {
            Yoq yoq = c1744LCw.A0N;
            do {
                value3 = yoq.getValue();
            } while (!yoq.AYl(value3, C5317MmK.A01(N2F.A00, null, (C5317MmK) value3, null, null, null, null, null, null, null, 0.0f, 3792891, false, false, false, true, false, false, true)));
            InterfaceC6751NTv interfaceC6751NTv = z ? (InterfaceC6751NTv) c1744LCw.A0C.invoke() : c1744LCw.A06;
            if (interfaceC6751NTv != C5006MfF.A00) {
                interfaceC6751NTv.Ez1();
                return;
            }
            String str2 = ((ImagineError.QuotaExhausted) imagineError).A00;
            if (str2 != null) {
                c1744LCw.A05.A01(new C5108Mh8(str2, null));
                return;
            }
            return;
        }
        boolean z2 = imagineError instanceof ImagineError.NoMEmuProfile;
        if (!z2 || !c1744LCw.A0S || str == null) {
            ImagineError imagineError2 = null;
            if (!z2) {
                imagineError2 = imagineError;
            }
            A02(new C5140Mhf(N4R.A00, imagineError2, imagineGeneratedMedia, null, null, false), c1744LCw, null);
            return;
        }
        Yoq yoq2 = c1744LCw.A0N;
        do {
            value = yoq2.getValue();
        } while (!yoq2.AYl(value, C5317MmK.A01(N2F.A00, null, (C5317MmK) value, null, null, null, null, null, null, null, 0.0f, 3792891, false, false, false, true, false, false, true)));
        Yoq yoq3 = c1744LCw.A0M;
        do {
            value2 = yoq3.getValue();
            m60 = new M60();
            m60.A00 = str;
        } while (!AbstractC1600L6t.A1a(value2, m60, yoq3));
    }

    public static final void A05(C1744LCw c1744LCw, CharSequence charSequence) {
        csz.A0n(charSequence);
        C5318MmN c5318MmN = c1744LCw.A02;
        C5318MmN.A02(c5318MmN);
        C5318MmN.A04(c5318MmN, "submit_edit_prompt");
        String strA12 = 4HW.A12(charSequence);
        if (c1744LCw.A04.A0Q) {
            c1744LCw.A06.Arz(new C6516NKq(strA12, c1744LCw, 14));
        } else {
            c1744LCw.A07();
        }
        c1744LCw.A0T = true;
    }

    public static final void A06(C1744LCw c1744LCw, 5Jf r3) {
        5Jf r0 = c1744LCw.A0J;
        if (r0 != null && r0.Dta()) {
            Dhh.A1Q(c1744LCw.A0J);
        }
        c1744LCw.A0J = r3;
    }

    public final void A07() {
        C5318MmN c5318MmN = this.A02;
        Fuk fuk = this.A0Q;
        ImagineGeneratedMedia imagineGeneratedMedia = ((C5317MmK) fuk.getValue()).A03;
        String str = imagineGeneratedMedia != null ? imagineGeneratedMedia.A08 : null;
        ImagineGeneratedMedia imagineGeneratedMedia2 = ((C5317MmK) fuk.getValue()).A03;
        String str2 = imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A0D : null;
        boolean z = this.A0R;
        C5318MmN.A02(c5318MmN);
        java.util.Map map = c5318MmN.A08;
        map.put("current_screen", z ? "prompt" : "landing_page");
        AbstractC1600L6t.A1Y(str, "media_id", map);
        AbstractC1600L6t.A1Y(str2, "response_id", map);
        C5318MmN.A04(c5318MmN, "done_click");
        NIE.A07(this, ViewModelKt.getViewModelScope(this), 70);
    }

    public final void A08(NRN nrn) {
        Function0 function0;
        Object value;
        C5318MmN c5318MmN;
        String str;
        Object value2;
        Object objA1E;
        Object value3;
        C5318MmN c5318MmN2;
        String str2;
        boolean z;
        String str3;
        InterfaceC6751NTv interfaceC6751NTv;
        int i;
        Yoq yoq;
        C5106Mh6 c5106Mh6;
        int i2;
        if (nrn instanceof N3Q) {
            C5318MmN c5318MmN3 = this.A02;
            C5318MmN.A01(c5318MmN3);
            C5318MmN.A04(c5318MmN3, "undo_button_click");
            ImagineEditCanvasRepository imagineEditCanvasRepository = this.A03;
            imagineEditCanvasRepository.A06();
            yoq = imagineEditCanvasRepository.A04;
            int i3 = ((C5106Mh6) yoq.getValue()).A00;
            if (i3 <= 0) {
                return;
            }
            c5106Mh6 = (C5106Mh6) yoq.getValue();
            i2 = i3 - 1;
        } else {
            if (!(nrn instanceof N3O)) {
                if (nrn instanceof N3P) {
                    interfaceC6751NTv = this.A06;
                    i = 25;
                } else {
                    if (!(nrn instanceof N3I)) {
                        if (nrn instanceof N3B) {
                            ImagineEditCanvasRepository imagineEditCanvasRepository2 = this.A03;
                            N3B n3b = (N3B) nrn;
                            String str4 = n3b.A01;
                            Bitmap bitmap = n3b.A00;
                            csz.A0q(str4, 0);
                            csz.A0o(bitmap);
                            imagineEditCanvasRepository2.A02.A00.put(str4, bitmap);
                            return;
                        }
                        if (nrn instanceof N3C) {
                            c5318MmN2 = this.A02;
                            N3C n3c = (N3C) nrn;
                            str2 = n3c.A00;
                            z = this.A0R;
                            str3 = n3c.A01;
                        } else {
                            if (!(nrn instanceof N3D)) {
                                if (nrn instanceof N3K) {
                                    return;
                                }
                                if (!(nrn instanceof N3L)) {
                                    if (nrn instanceof N37) {
                                        ImagineGeneratedMedia imagineGeneratedMedia = ((N37) nrn).A00;
                                        C5318MmN c5318MmN4 = this.A02;
                                        InterfaceC6738NTg interfaceC6738NTg = c5318MmN4.A04;
                                        ImagineEditCanvasParams imagineEditCanvasParams = c5318MmN4.A03;
                                        interfaceC6738NTg.ECy(EnumC4237MHm.EDIT, AbstractC5295Mlp.A00(imagineEditCanvasParams.A03), imagineEditCanvasParams.A0E);
                                        NIA.A02(imagineGeneratedMedia, this, ViewModelKt.getViewModelScope(this), 70);
                                        this.A0G.invoke(imagineGeneratedMedia, Float.valueOf(((C5317MmK) this.A0Q.getValue()).A00));
                                        return;
                                    }
                                    if (nrn instanceof N38) {
                                        ImagineGeneratedMedia imagineGeneratedMedia2 = ((N38) nrn).A00;
                                        C5318MmN c5318MmN5 = this.A02;
                                        InterfaceC6738NTg interfaceC6738NTg2 = c5318MmN5.A04;
                                        ImagineEditCanvasParams imagineEditCanvasParams2 = c5318MmN5.A03;
                                        interfaceC6738NTg2.EDQ(EnumC4237MHm.EDIT, AbstractC5295Mlp.A00(imagineEditCanvasParams2.A03), imagineEditCanvasParams2.A0E);
                                        NIA.A02(imagineGeneratedMedia2, this, ViewModelKt.getViewModelScope(this), 71);
                                        function0 = this.A0A;
                                    } else {
                                        if (nrn instanceof N3A) {
                                            ImagineGeneratedMedia imagineGeneratedMedia3 = ((N3A) nrn).A00;
                                            this.A02.A06();
                                            String str5 = imagineGeneratedMedia3.A08;
                                            AbstractC1603L6w.A0y(this.A00, MgP.A00, imagineGeneratedMedia3, AbstractC1603L6w.A0o(str5, str5));
                                            return;
                                        }
                                        if (nrn instanceof N3G) {
                                            N3G n3g = (N3G) nrn;
                                            EnumC4208MGa enumC4208MGa = n3g.A01;
                                            MQ2 mq2 = n3g.A00;
                                            String str6 = n3g.A02;
                                            C5318MmN c5318MmN6 = this.A02;
                                            String str7 = mq2.A07;
                                            String strValueOf = String.valueOf(str7);
                                            String str8 = mq2.A05;
                                            Fuk fuk = this.A0Q;
                                            ImagineGeneratedMedia imagineGeneratedMedia4 = ((C5317MmK) fuk.getValue()).A03;
                                            Object obj = null;
                                            c5318MmN6.A0C(strValueOf, str8, str6, String.valueOf(imagineGeneratedMedia4 != null ? imagineGeneratedMedia4.A08 : null));
                                            QJa qJaA11 = ANR.A11(enumC4208MGa, ((C5317MmK) fuk.getValue()).A09);
                                            if (qJaA11 == null) {
                                                qJaA11 = QJa.A00;
                                            }
                                            for (Object obj2 : ((C5317MmK) fuk.getValue()).A08) {
                                                if (((C4429MPe) obj2).A01 == enumC4208MGa) {
                                                    obj = obj2;
                                                    break;
                                                }
                                            }
                                            C4429MPe c4429MPe = (C4429MPe) obj;
                                            int i4 = c4429MPe != null ? c4429MPe.A00 : 0;
                                            if (qJaA11.contains(mq2)) {
                                                objA1E = QJb.A1U(qJaA11, mq2);
                                            } else {
                                                if (qJaA11.size() >= i4) {
                                                    qJaA11 = QJb.A1R(qJaA11, 1);
                                                }
                                                objA1E = QJb.A1E(mq2, qJaA11);
                                            }
                                            java.util.Map map = ((C5317MmK) fuk.getValue()).A09;
                                            LinkedHashMap linkedHashMapA14 = 7Bt.A14(map);
                                            Iterator itA17 = 001.A17(map);
                                            while (itA17.hasNext()) {
                                                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                                                Object key = entryA1A.getKey();
                                                Object key2 = entryA1A.getKey();
                                                Object value4 = entryA1A.getValue();
                                                if (key2 == enumC4208MGa) {
                                                    value4 = objA1E;
                                                }
                                                linkedHashMapA14.put(key, value4);
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap(linkedHashMapA14);
                                            if (!linkedHashMap.containsKey(enumC4208MGa)) {
                                                linkedHashMap.put(enumC4208MGa, objA1E);
                                            }
                                            Yoq yoq2 = this.A0N;
                                            do {
                                                value3 = yoq2.getValue();
                                            } while (!yoq2.AYl(value3, C5317MmK.A01(null, null, (C5317MmK) value3, null, null, null, null, null, null, linkedHashMap, 0.0f, 4194047, false, false, false, false, false, false, false)));
                                            this.A0F.invoke(linkedHashMap);
                                            this.A08 = str7;
                                            this.A07 = mq2.A01;
                                            A05(this, str8);
                                            return;
                                        }
                                        if (nrn instanceof N3H) {
                                            N3H n3h = (N3H) nrn;
                                            String str9 = n3h.A02;
                                            String str10 = n3h.A03;
                                            EnumC4208MGa enumC4208MGa2 = n3h.A01;
                                            int i5 = n3h.A00;
                                            C5318MmN c5318MmN7 = this.A02;
                                            String strValueOf2 = String.valueOf(i5);
                                            ImagineGeneratedMedia imagineGeneratedMedia5 = ((C5317MmK) this.A0Q.getValue()).A03;
                                            String strValueOf3 = String.valueOf(imagineGeneratedMedia5 != null ? imagineGeneratedMedia5.A08 : null);
                                            csz.A0n(str9);
                                            csz.A0o(str10);
                                            C5318MmN.A02(c5318MmN7);
                                            java.util.Map map2 = c5318MmN7.A08;
                                            AbstractC1601L6u.A1W("suggestion_type", "pill", str9, map2);
                                            C5318MmN.A05("title", str10, strValueOf2, strValueOf3, map2);
                                            C5318MmN.A04(c5318MmN7, "suggestion_tile_tap");
                                            Yoq yoq3 = this.A0N;
                                            do {
                                                value2 = yoq3.getValue();
                                            } while (!yoq3.AYl(value2, C5317MmK.A01(null, null, (C5317MmK) value2, null, null, enumC4208MGa2, null, str9, null, null, 0.0f, 4194111, false, false, false, false, false, false, false)));
                                            return;
                                        }
                                        if (nrn instanceof N34) {
                                            return;
                                        }
                                        if (nrn instanceof N3M) {
                                            c5318MmN = this.A02;
                                            C5318MmN.A01(c5318MmN);
                                            str = "edit_modal_impression";
                                        } else {
                                            if (nrn instanceof N3E) {
                                                C5318MmN c5318MmN8 = this.A02;
                                                N3E n3e = (N3E) nrn;
                                                String str11 = n3e.A00;
                                                String str12 = n3e.A02;
                                                String str13 = n3e.A01;
                                                ImagineGeneratedMedia imagineGeneratedMedia6 = ((C5317MmK) this.A0Q.getValue()).A03;
                                                c5318MmN8.A0A(str11, str12, str13, String.valueOf(imagineGeneratedMedia6 != null ? imagineGeneratedMedia6.A08 : null));
                                                return;
                                            }
                                            if (nrn instanceof N3F) {
                                                C5318MmN c5318MmN9 = this.A02;
                                                N3F n3f = (N3F) nrn;
                                                String str14 = n3f.A00;
                                                String str15 = n3f.A01;
                                                String str16 = n3f.A02;
                                                ImagineGeneratedMedia imagineGeneratedMedia7 = ((C5317MmK) this.A0Q.getValue()).A03;
                                                c5318MmN9.A0B(str14, str15, str16, String.valueOf(imagineGeneratedMedia7 != null ? imagineGeneratedMedia7.A08 : null));
                                                return;
                                            }
                                            if (nrn instanceof N3N) {
                                                c5318MmN = this.A02;
                                                C5318MmN.A02(c5318MmN);
                                                str = "ask_for_edit_click";
                                            } else {
                                                if (nrn instanceof N35) {
                                                    this.A02.A08(((N35) nrn).A00);
                                                    return;
                                                }
                                                if (nrn instanceof N36) {
                                                    this.A02.A09(((N36) nrn).A00);
                                                    return;
                                                }
                                                if (nrn instanceof N39) {
                                                    String str17 = ((N39) nrn).A00;
                                                    if (this.A0T && 4HW.A12(str17).length() > 0) {
                                                        C5318MmN c5318MmN10 = this.A02;
                                                        C5318MmN.A02(c5318MmN10);
                                                        C5318MmN.A04(c5318MmN10, "begin_typing");
                                                        this.A0T = false;
                                                    }
                                                    if (4HW.A12(str17).length() == 0) {
                                                        this.A0T = true;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (nrn.equals(N3J.A00)) {
                                                    Yoq yoq4 = this.A0N;
                                                    do {
                                                        value = yoq4.getValue();
                                                    } while (!yoq4.AYl(value, C5317MmK.A01(null, null, (C5317MmK) value, null, null, null, null, null, null, null, 0.0f, 4194295, true, false, false, false, false, false, false)));
                                                    this.A0L.G16(C5098Mgy.A00);
                                                    return;
                                                }
                                                if (!nrn.equals(N3R.A00)) {
                                                    throw 18k.A1A();
                                                }
                                                function0 = this.A0B;
                                            }
                                        }
                                    }
                                    function0.invoke();
                                    return;
                                }
                                c5318MmN = this.A02;
                                C5318MmN.A01(c5318MmN);
                                str = "open_context_menu_three_dots";
                                C5318MmN.A04(c5318MmN, str);
                                return;
                            }
                            c5318MmN2 = this.A02;
                            N3D n3d = (N3D) nrn;
                            str2 = n3d.A00;
                            z = this.A0R;
                            str3 = n3d.A01;
                        }
                        c5318MmN2.A0F(str2, z, str3);
                        return;
                    }
                    interfaceC6751NTv = (InterfaceC6751NTv) this.A0C.invoke();
                    i = 26;
                }
                interfaceC6751NTv.Arz(C6558NMg.A02(this, i));
                return;
            }
            C5318MmN c5318MmN11 = this.A02;
            C5318MmN.A01(c5318MmN11);
            C5318MmN.A04(c5318MmN11, "redo_button_click");
            yoq = this.A03.A04;
            int i6 = ((C5106Mh6) yoq.getValue()).A00;
            if (i6 >= ((C5106Mh6) yoq.getValue()).A01.size()) {
                return;
            }
            c5106Mh6 = (C5106Mh6) yoq.getValue();
            i2 = i6 + 1;
        }
        List list = c5106Mh6.A01;
        csz.A0q(list, 0);
        Dhh.A1I(yoq, new C5106Mh6(list, i2));
    }

    public void onCleared() {
        5Jf r0 = this.A0J;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        5Jf r1 = this.A0I;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
    }
}
