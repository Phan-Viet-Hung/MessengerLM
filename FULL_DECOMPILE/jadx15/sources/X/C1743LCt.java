package X;

import android.graphics.RectF;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.dropin.repository.DropInRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.unifiedintent.MEmuProfileManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LCt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1743LCt extends AndroidViewModel {
    public InterfaceC6707NSb A00;
    public DropInRepository A01;
    public InterfaceC6711NSf A02;
    public NRD A03;
    public C5318MmN A04;
    public ImagineEditCanvasRepository A05;
    public EditCanvasMediaParams A06;
    public ImagineSource A07;
    public C5081Mge A08;
    public MZ0 A09;
    public C5084Mgi A0A;
    public MEmuProfileManager A0B;
    public C5330Mma A0C;
    public MOI A0D;
    public InterfaceC6751NTv A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public Function0 A0I;
    public Scg A0J;
    public Yoq A0K;
    public Yoq A0L;
    public Fuk A0M;
    public Fuk A0N;

    public static C5344Mmo A00(0V3 r0) {
        return (C5344Mmo) ((C1743LCt) r0.getValue()).A0N.getValue();
    }

    public static final void A01(C1743LCt c1743LCt) {
        Object value;
        MC5 mc5;
        MC6 mc6;
        MZ0 mz0 = c1743LCt.A09;
        C5318MmN c5318MmN = mz0.A01;
        if (c5318MmN != null) {
            c5318MmN.A07("add_me");
        }
        mz0.A08.invoke();
        MOI moi = mz0.A05;
        moi.A00 = moi.A01;
        mz0.A07 = null;
        Yoq yoq = mz0.A0C;
        do {
            value = yoq.getValue();
            mc5 = MC5.ADD_ME;
            mc6 = MC6.ADD_ME;
        } while (!yoq.AYl(value, C5344Mmo.A00(null, C3928M4t.A00, null, null, mc5, mc6, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -10485797, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
        mz0.A04.A01();
    }

    public static final void A02(C1743LCt c1743LCt) {
        Object value;
        MC5 mc5;
        C5318MmN c5318MmN = c1743LCt.A04;
        if (c5318MmN != null) {
            c5318MmN.A07("wardrobe");
        }
        MOI moi = c1743LCt.A0D;
        moi.A00 = moi.A01;
        Yoq yoq = c1743LCt.A0L;
        do {
            value = yoq.getValue();
            mc5 = MC5.WARDROBE;
        } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, mc5, MC6.WARDROBE, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -37, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
        C5330Mma c5330Mma = c1743LCt.A0C;
        c5330Mma.A08();
        c5330Mma.A09(mc5);
    }

    public static final void A03(C1743LCt c1743LCt) {
        Object value;
        C5344Mmo c5344Mmo;
        boolean zA0p;
        boolean z;
        boolean zA0p2;
        Yoq yoq = c1743LCt.A0L;
        do {
            value = yoq.getValue();
            c5344Mmo = (C5344Mmo) value;
            MOI moi = c1743LCt.A0D;
            int i = moi.A01;
            zA0p = 002.A0p(i);
            z = i < moi.A02.size() - 1;
            zA0p2 = 002.A0p(moi.A01);
        } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, c5344Mmo, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -12313, 15, zA0p2, zA0p2, false, false, zA0p, z, false, false, false, false, false, false)));
    }

    public static final void A04(C1743LCt c1743LCt, String str, int i, int i2) {
        Object value;
        C5344Mmo c5344Mmo;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Float fValueOf = (i <= 0 || i2 <= 0) ? null : Float.valueOf(i / i2);
        Yoq yoq = c1743LCt.A0L;
        do {
            value = yoq.getValue();
            c5344Mmo = (C5344Mmo) value;
        } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, c5344Mmo, fValueOf == null ? c5344Mmo.A08 : fValueOf, null, str, null, null, null, null, null, null, null, null, null, 0, 0, -525314, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
        MOI moi = c1743LCt.A0D;
        C5145Mhk c5145MhkA00 = moi.A00();
        if (c5145MhkA00 == null || (imagineGeneratedMedia = c5145MhkA00.A00) == null) {
            return;
        }
        moi.A02(C6612NOj.A03(ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, str, null, null, null, 8388606), 2));
    }

    public final void A05() {
        Object value;
        C5344Mmo c5344Mmo;
        MC5 mc5;
        MC5 mc6;
        MC5 mc7;
        C5318MmN c5318MmN = this.A04;
        if (c5318MmN != null) {
            C5318MmN.A02(c5318MmN);
            c5318MmN.A08.put("current_screen", "landing_page");
            C5318MmN.A04(c5318MmN, "nav_button_tap");
        }
        Yoq yoq = this.A0L;
        do {
            value = yoq.getValue();
            c5344Mmo = (C5344Mmo) value;
            mc5 = MC5.LANDING;
            mc6 = c5344Mmo.A06;
            mc7 = MC5.FACE_SWAP;
        } while (!yoq.AYl(value, C5344Mmo.A00(mc6 == mc7 ? null : c5344Mmo.A02, null, null, null, mc5, null, c5344Mmo, null, null, null, null, null, null, null, null, null, null, mc6 == mc7 ? QJa.A00 : c5344Mmo.A0G, null, 0, 0, -50331685, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
        A03(this);
    }

    public final void A06() {
        Object value;
        C3972M6q c3972M6q;
        String str;
        C5145Mhk c5145MhkA00 = this.A0D.A00();
        String str2 = null;
        ImagineGeneratedMedia imagineGeneratedMedia = c5145MhkA00 != null ? c5145MhkA00.A00 : null;
        C5318MmN c5318MmN = this.A04;
        if (c5318MmN != null) {
            if (imagineGeneratedMedia != null) {
                str = imagineGeneratedMedia.A08;
                str2 = imagineGeneratedMedia.A0D;
            } else {
                str = null;
            }
            C5318MmN.A02(c5318MmN);
            java.util.Map map = c5318MmN.A08;
            map.put("current_screen", "landing_page");
            AbstractC1600L6t.A1Y(str, "media_id", map);
            AbstractC1600L6t.A1Y(str2, "response_id", map);
            C5318MmN.A04(c5318MmN, "done_click");
        }
        Yoq yoq = this.A0L;
        String str3 = AbstractC1600L6t.A0n(yoq).A06.ordinal() == 4 ? "wardrobe" : "";
        if (c5318MmN != null) {
            java.util.Map mapA00 = C5318MmN.A00(c5318MmN);
            if (str3.length() > 0) {
                mapA00.put("button_name", str3);
            }
            C5318MmN.A04(c5318MmN, "share_click");
        }
        ImagineEditCanvasRepository imagineEditCanvasRepository = this.A05;
        if (imagineEditCanvasRepository != null && imagineEditCanvasRepository.A06) {
            ((MKY) 1DJ.A06(imagineEditCanvasRepository.A01, 131282)).A01 = (C5106Mh6) imagineEditCanvasRepository.A04.getValue();
        }
        Yoq yoq2 = this.A0K;
        do {
            value = yoq2.getValue();
            String str4 = AbstractC1600L6t.A0n(yoq).A0B;
            String str5 = this.A06.A0B;
            List listA1K = QJb.A1K(7Bs.A0z(this.A0A.A0C));
            csz.A0n(str4);
            csz.A0g(listA1K);
            c3972M6q = new C3972M6q();
            c3972M6q.A02 = str4;
            c3972M6q.A00 = imagineGeneratedMedia;
            c3972M6q.A03 = str5;
            c3972M6q.A04 = listA1K;
            c3972M6q.A01 = str3;
        } while (!AbstractC1600L6t.A1a(value, c3972M6q, yoq2));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public final void A07(C4423MOy c4423MOy) {
        Object value;
        String str;
        boolean z;
        Object value2;
        C3970M6o c3970M6o;
        C5084Mgi c5084Mgi = this.A0A;
        if (!c4423MOy.A03) {
            Yoq yoq = c5084Mgi.A0J;
            do {
                value2 = yoq.getValue();
                c3970M6o = new C3970M6o();
                c3970M6o.A00 = "";
            } while (!AbstractC1600L6t.A1a(value2, c3970M6o, yoq));
            return;
        }
        Yoq yoq2 = c5084Mgi.A0K;
        C5344Mmo c5344MmoA0n = AbstractC1600L6t.A0n(yoq2);
        if (c5344MmoA0n.A0Q) {
            return;
        }
        do {
            value = yoq2.getValue();
            str = c4423MOy.A00;
        } while (!yoq2.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, str, null, null, null, null, null, null, 0, 0, -2097153, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
        C5318MmN c5318MmN = c5084Mgi.A05;
        if (c5318MmN != null) {
            InterfaceC6707NSb interfaceC6707NSb = c5084Mgi.A02;
            String str2 = csz.areEqual(str, interfaceC6707NSb != null ? interfaceC6707NSb.DQF() : null) ? "self" : "other";
            java.util.Map mapA00 = C5318MmN.A00(c5318MmN);
            mapA00.put("button_name", "face_swap");
            mapA00.put("profile_relationship", str2);
            C5318MmN.A04(c5318MmN, "memu_profile_selected");
        }
        RectF rectF = c5344MmoA0n.A02;
        RectF rectF2 = c5084Mgi.A01;
        if (rectF2 == null) {
            z = false;
            if (rectF == null) {
                return;
            }
        } else {
            if (rectF == null) {
                return;
            }
            if (rectF.left == rectF2.left && rectF.top == rectF2.top && rectF.right == rectF2.right) {
                z = true;
                if (rectF.bottom != rectF2.bottom) {
                    z = false;
                    if (rectF == null) {
                        return;
                    }
                }
            } else {
                z = false;
                if (rectF == null) {
                    return;
                }
            }
        }
        if (csz.areEqual(str, c5084Mgi.A0B) && z) {
            return;
        }
        C5084Mgi.A00(rectF, c5084Mgi, str);
    }

    public final void A08(MQ2 mq2, EnumC4208MGa enumC4208MGa, String str) {
        Object value;
        C5318MmN c5318MmN;
        ImagineGeneratedMedia imagineGeneratedMedia;
        csz.A0o(mq2);
        C5330Mma c5330Mma = this.A0C;
        C5145Mhk c5145MhkA00 = c5330Mma.A06.A00();
        Object obj = null;
        String str2 = (c5145MhkA00 == null || (imagineGeneratedMedia = c5145MhkA00.A00) == null) ? "" : imagineGeneratedMedia.A08;
        String str3 = mq2.A07;
        if (str3 != null && (c5318MmN = c5330Mma.A02) != null) {
            c5318MmN.A0C(str3, mq2.A05, str, str2);
        }
        Yoq yoq = c5330Mma.A0H;
        LinkedHashMap linkedHashMapA0A = 4NS.A0A(AbstractC1600L6t.A0n(yoq).A0J);
        Collection collection = (Collection) linkedHashMapA0A.get(enumC4208MGa);
        ArrayList arrayListA11 = collection != null ? 001.A11(collection) : 001.A0z();
        for (Object obj2 : AbstractC1600L6t.A0n(yoq).A0I) {
            if (((C4429MPe) obj2).A01 == enumC4208MGa) {
                obj = obj2;
                break;
            }
        }
        C4429MPe c4429MPe = (C4429MPe) obj;
        int i = c4429MPe != null ? c4429MPe.A00 : 1;
        Iterator it = arrayListA11.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (csz.areEqual(((MQ2) it.next()).A07, str3)) {
                    if (i2 >= 0) {
                        arrayListA11.remove(i2);
                    }
                    linkedHashMapA0A.put(enumC4208MGa, arrayListA11);
                    do {
                        value = yoq.getValue();
                    } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, linkedHashMapA0A, 0, 0, -513, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                    c5330Mma.A0A = str3;
                    c5330Mma.A09 = mq2.A01;
                    c5330Mma.A08.Arz(C6570NMs.A00(mq2, c5330Mma, 115));
                    return;
                }
                i2++;
            }
            if (i > 0 && arrayListA11.size() >= i) {
                arrayListA11.remove(0);
            }
            arrayListA11.add(mq2);
            linkedHashMapA0A.put(enumC4208MGa, arrayListA11);
            do {
                value = yoq.getValue();
            } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, linkedHashMapA0A, 0, 0, -513, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
            c5330Mma.A0A = str3;
            c5330Mma.A09 = mq2.A01;
            c5330Mma.A08.Arz(C6570NMs.A00(mq2, c5330Mma, 115));
            return;
        }
    }

    public final void A09(NRN nrn) {
        C5318MmN c5318MmN;
        ImagineGeneratedMedia imagineGeneratedMedia;
        C5145Mhk c5145MhkA00 = this.A0D.A00();
        String str = (c5145MhkA00 == null || (imagineGeneratedMedia = c5145MhkA00.A00) == null) ? "" : imagineGeneratedMedia.A08;
        if (nrn instanceof N3E) {
            C5318MmN c5318MmN2 = this.A04;
            if (c5318MmN2 != null) {
                N3E n3e = (N3E) nrn;
                c5318MmN2.A0A(n3e.A00, n3e.A02, n3e.A01, str);
                return;
            }
            return;
        }
        if (nrn instanceof N3F) {
            C5318MmN c5318MmN3 = this.A04;
            if (c5318MmN3 != null) {
                N3F n3f = (N3F) nrn;
                c5318MmN3.A0B(n3f.A00, n3f.A01, n3f.A02, str);
                return;
            }
            return;
        }
        if (nrn instanceof N35) {
            C5318MmN c5318MmN4 = this.A04;
            if (c5318MmN4 != null) {
                c5318MmN4.A08(((N35) nrn).A00);
                return;
            }
            return;
        }
        if (nrn instanceof N36) {
            C5318MmN c5318MmN5 = this.A04;
            if (c5318MmN5 != null) {
                c5318MmN5.A09(((N36) nrn).A00);
                return;
            }
            return;
        }
        if (!(nrn instanceof N3M) || (c5318MmN = this.A04) == null) {
            return;
        }
        C5318MmN.A01(c5318MmN);
        C5318MmN.A04(c5318MmN, "edit_modal_impression");
    }

    public final void A0A(EnumC4208MGa enumC4208MGa, String str, String str2, int i) {
        Object value;
        ImagineGeneratedMedia imagineGeneratedMedia;
        4HX.A1O(enumC4208MGa, str, str2);
        C5330Mma c5330Mma = this.A0C;
        ImagineEditCanvasRepository imagineEditCanvasRepository = c5330Mma.A03;
        C5140Mhf c5140MhfA02 = imagineEditCanvasRepository != null ? imagineEditCanvasRepository.A02() : null;
        C5318MmN c5318MmN = c5330Mma.A02;
        if (c5318MmN != null) {
            String strValueOf = String.valueOf(i);
            String str3 = (c5140MhfA02 == null || (imagineGeneratedMedia = c5140MhfA02.A02) == null) ? "" : imagineGeneratedMedia.A08;
            csz.A0n(str);
            csz.A0o(str2);
            C5318MmN.A02(c5318MmN);
            java.util.Map map = c5318MmN.A08;
            AbstractC1601L6u.A1W("suggestion_type", "pill", str, map);
            C5318MmN.A05("title", str2, strValueOf, str3, map);
            C5318MmN.A04(c5318MmN, "suggestion_tile_tap");
        }
        Yoq yoq = c5330Mma.A0H;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, enumC4208MGa, null, null, (C5344Mmo) value, null, null, null, null, str, null, null, null, null, null, null, null, 0, 0, -385, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
    }
}
