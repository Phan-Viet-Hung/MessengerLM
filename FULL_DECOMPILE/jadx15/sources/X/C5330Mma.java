package X;

import android.app.Application;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5330Mma {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5318MmN A02;
    public ImagineEditCanvasRepository A03;
    public EditCanvasMediaParams A04;
    public C5081Mge A05;
    public MOI A06;
    public MC5 A07;
    public InterfaceC6751NTv A08;
    public String A09;
    public String A0A;
    public List A0B;
    public Function0 A0C;
    public 5zU A0D;
    public 5Jf A0E;
    public 5Jf A0F;
    public Yoq A0G;
    public Yoq A0H;
    public boolean A0I;
    public boolean A0J;
    public MPR A0K;
    public MPR A0L;
    public 5Jf A0M;

    public static final String A00(C5330Mma c5330Mma) {
        switch (c5330Mma.A04.A03.intValue()) {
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

    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public static final void A01(ImagineError imagineError, C5330Mma c5330Mma, String str) {
        C6564NMm c6564NMmA05;
        String str2;
        C5081Mge c5081Mge;
        Object value;
        C3970M6o c3970M6o;
        if (imagineError instanceof ImagineError.QuotaExhausted) {
            InterfaceC6751NTv interfaceC6751NTv = c5330Mma.A08;
            if (interfaceC6751NTv != C5006MfF.A00) {
                interfaceC6751NTv.Ez1();
                return;
            }
            str2 = ((ImagineError.QuotaExhausted) imagineError).A00;
            if (str2 == null || (c5081Mge = c5330Mma.A05) == null) {
                return;
            } else {
                c6564NMmA05 = null;
            }
        } else {
            if (imagineError instanceof ImagineError.NoMEmuProfile) {
                if (!AbstractC1600L6t.A0n(c5330Mma.A0H).A0S || str.length() <= 0) {
                    return;
                }
                Yoq yoq = c5330Mma.A0G;
                do {
                    value = yoq.getValue();
                    c3970M6o = new C3970M6o();
                    c3970M6o.A00 = str;
                } while (!AbstractC1600L6t.A1a(value, c3970M6o, yoq));
                return;
            }
            c6564NMmA05 = null;
            if (imagineError instanceof ImagineError.Unknown) {
                ImagineError.Unknown unknown = (ImagineError.Unknown) imagineError;
                str2 = unknown.A00;
                if (unknown.A01) {
                }
                c5081Mge = c5330Mma.A05;
                if (c5081Mge == null) {
                    return;
                }
            } else {
                str2 = null;
            }
            c6564NMmA05 = C6564NMm.A05(65);
            c5081Mge = c5330Mma.A05;
            if (c5081Mge == null) {
                return;
            }
        }
        c5081Mge.A01(new C5108Mh8(str2, c6564NMmA05));
    }

    public static final void A02(C5330Mma c5330Mma) {
        ImagineGeneratedMedia imagineGeneratedMedia;
        ImagineEditCanvasRepository imagineEditCanvasRepository = c5330Mma.A03;
        if (imagineEditCanvasRepository != null) {
            if (!imagineEditCanvasRepository.A07) {
                ((MKY) 1DJ.A06(imagineEditCanvasRepository.A01, 131282)).A01 = null;
            }
            C5145Mhk c5145MhkA00 = c5330Mma.A06.A00();
            if (c5145MhkA00 == null || (imagineGeneratedMedia = c5145MhkA00.A00) == null) {
                return;
            }
            imagineEditCanvasRepository.A07(new C5140Mhf(N4R.A00, null, imagineGeneratedMedia, null, null, false), null);
        }
    }

    public static final void A03(C5330Mma c5330Mma) {
        C5081Mge c5081Mge = c5330Mma.A05;
        if (c5081Mge != null) {
            c5081Mge.A01(new C5108Mh8(AbstractC1601L6u.A11(c5330Mma.A00), null));
        }
    }

    public static final void A04(C5330Mma c5330Mma, String str) {
        ImagineEditCanvasRepository imagineEditCanvasRepository;
        Object value;
        if (QJX.A19(str) || (imagineEditCanvasRepository = c5330Mma.A03) == null) {
            return;
        }
        5Bx r3 = Fv6.A16(c5330Mma.A0E);
        Yoq yoq = c5330Mma.A0H;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -3073, 15, false, false, true, false, false, false, false, false, false, false, false, false)));
        C5318MmN c5318MmN = c5330Mma.A02;
        if (c5318MmN != null) {
            C5318MmN.A01(c5318MmN);
            C5318MmN.A04(c5318MmN, "restyle_edit_start");
        }
        c5330Mma.A0E = 1G9.A05(new SU8(imagineEditCanvasRepository, c5330Mma, str, r3), c5330Mma.A0D);
    }

    public static final void A05(C5330Mma c5330Mma, String str) {
        Object value;
        ImagineEditCanvasRepository imagineEditCanvasRepository = c5330Mma.A03;
        if (imagineEditCanvasRepository != null) {
            5Bx r6 = Fv6.A16(c5330Mma.A0M);
            Yoq yoq = c5330Mma.A0H;
            do {
                value = yoq.getValue();
            } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, 0Rv.A01, null, null, null, null, null, null, null, null, null, null, 0, 0, -131073, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
            c5330Mma.A0M = 1G9.A04(1GE.A00, new C6451NHy(imagineEditCanvasRepository, c5330Mma, str, r6, 5), c5330Mma.A0D);
        }
    }

    public static final void A06(C5330Mma c5330Mma, String str) {
        ImagineEditCanvasRepository imagineEditCanvasRepository = c5330Mma.A03;
        if (imagineEditCanvasRepository != null) {
            1G9.A07(new C6445NHa(imagineEditCanvasRepository, c5330Mma, str, null, 12), c5330Mma.A0D);
        }
    }

    private final void A07(MC5 mc5) {
        C5344Mmo c5344MmoA0n = AbstractC1600L6t.A0n(this.A0H);
        Integer num = c5344MmoA0n.A09;
        if (num == 0Rv.A0C) {
            List list = c5344MmoA0n.A0I;
            String str = c5344MmoA0n.A0E;
            EnumC4208MGa enumC4208MGa = c5344MmoA0n.A05;
            java.util.Map map = c5344MmoA0n.A0J;
            4HX.A1O(list, enumC4208MGa, map);
            MPR mpr = new MPR();
            mpr.A03 = list;
            mpr.A02 = str;
            mpr.A00 = enumC4208MGa;
            mpr.A04 = map;
            mpr.A01 = num;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            int iOrdinal = mc5.ordinal();
            if (iOrdinal == 1) {
                this.A0K = mpr;
            } else if (iOrdinal == 4) {
                this.A0L = mpr;
            }
        }
    }

    public final void A08() {
        if (this.A0I) {
            return;
        }
        this.A0I = true;
        A02(this);
        A05(this, this.A07 == MC5.WARDROBE ? "fb_intent_hub_wardrobe" : null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    public final void A09(MC5 mc5) {
        MC5 mc6;
        MPR mpr;
        String str;
        Object value;
        List list;
        MC5 mc7 = MC5.REMIX;
        if ((mc5 == mc7 || mc5 == MC5.WARDROBE) && (mc6 = this.A07) != mc5) {
            if (mc6 != null) {
                A07(mc6);
            } else {
                A07(mc7);
            }
            this.A07 = mc5;
            int iOrdinal = mc5.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 4) {
                    mpr = this.A0L;
                }
                if (mc5 == MC5.WARDROBE) {
                    str = "fb_intent_hub_wardrobe";
                } else {
                    str = null;
                }
                A05(this, str);
            }
            mpr = this.A0K;
            if (mpr != null) {
                Yoq yoq = this.A0H;
                do {
                    value = yoq.getValue();
                    list = mpr.A03;
                } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, mpr.A00, null, null, (C5344Mmo) value, null, mpr.A01, null, null, mpr.A02, null, null, null, list, null, null, mpr.A04, 0, 0, -132033, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                return;
            }
            if (mc5 == MC5.WARDROBE) {
                str = "fb_intent_hub_wardrobe";
            } else {
                str = null;
            }
            A05(this, str);
        }
    }
}
