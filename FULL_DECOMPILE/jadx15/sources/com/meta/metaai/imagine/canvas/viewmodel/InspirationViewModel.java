package com.meta.metaai.imagine.canvas.viewmodel;

import X.001;
import X.002;
import X.02y;
import X.04M;
import X.07q;
import X.09H;
import X.0Rv;
import X.0Up;
import X.0V2;
import X.18k;
import X.19A;
import X.1HI;
import X.1nX;
import X.39B;
import X.4HX;
import X.5Bx;
import X.5zU;
import X.7Bq;
import X.AbstractC1600L6t;
import X.AbstractC4270MIt;
import X.C4447MPw;
import X.C5134MhY;
import X.C5160Mhz;
import X.C5340Mmk;
import X.C6085N1j;
import X.C6232N7k;
import X.C6367NCr;
import X.C6553NMb;
import X.Dhg;
import X.EnumC4081MBb;
import X.EnumC4208MGa;
import X.FdG;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.InterfaceC6751NTv;
import X.M57;
import X.M58;
import X.M5D;
import X.M5E;
import X.M5F;
import X.MB3;
import X.MBT;
import X.MBZ;
import X.MKX;
import X.N29;
import X.N2A;
import X.N2B;
import X.N2C;
import X.N2D;
import X.NGT;
import X.NRI;
import X.NTZ;
import X.QJX;
import X.QJa;
import X.QJb;
import X.Yoq;
import X.csz;
import X.ct0;
import X.fum;
import android.app.Application;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class InspirationViewModel extends AndroidViewModel {
    public int A00;
    public Application A01;
    public InterfaceC6707NSb A02;
    public NTZ A03;
    public ImagineCanvasDataRepository A04;
    public ImagineCanvasParams A05;
    public EnumC4081MBb A06;
    public MB3 A07;
    public InterfaceC6751NTv A08;
    public C6232N7k A09;
    public List A0A;
    public Function1 A0B;
    public fum A0C;
    public 5zU A0D;
    public Yoq A0E;
    public Yoq A0F;
    public Fuk A0G;
    public Fuk A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public String[] A0Q;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    public static final List A00(InspirationViewModel inspirationViewModel) throws 0Up {
        boolean z;
        MBZ[] mbzArrValues = MBZ.values();
        ArrayList arrayListA0z = 001.A0z();
        for (MBZ mbz : mbzArrValues) {
            int iOrdinal = mbz.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                arrayListA0z.add(mbz.name());
            } else {
                if (iOrdinal == 2) {
                    z = inspirationViewModel.A0I;
                } else if (iOrdinal == 3) {
                    z = inspirationViewModel.A0K;
                } else {
                    if (iOrdinal != 4) {
                        throw 18k.A1A();
                    }
                    if (inspirationViewModel.A05.A0U && !C5340Mmk.A05(inspirationViewModel.A02)) {
                        arrayListA0z.add(mbz.name());
                    }
                }
                if (z) {
                    arrayListA0z.add(mbz.name());
                }
            }
        }
        return arrayListA0z;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01ab  */
    public static final 02y A01(InspirationViewModel inspirationViewModel, List list) {
        String str;
        QJa qJaA0z;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4447MPw c4447MPw = (C4447MPw) it.next();
            if (c4447MPw.A01 == MBZ.CAMERA_ROLL_IMAGES) {
                if (!inspirationViewModel.A0I) {
                    qJaA0z = QJa.A00;
                } else if (002.A0o(07q.A00(inspirationViewModel.A01, 7Bq.A00(3)))) {
                    Cursor cursorA01 = 09H.A01(inspirationViewModel.A01.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, (String) null, "datetaken DESC", (String[]) null, (String[]) null, 1282204910);
                    ArrayList arrayListA0z = 001.A0z();
                    if (cursorA01 != null) {
                        try {
                            int columnIndexOrThrow = cursorA01.getColumnIndexOrThrow("_data");
                            while (cursorA01.moveToNext() && arrayListA0z.size() < inspirationViewModel.A00) {
                                String string = cursorA01.getString(columnIndexOrThrow);
                                csz.A0p(string);
                                if (!QJX.A1F(string, "Screenshots")) {
                                    Uri uriFromFile = Uri.fromFile(new File(cursorA01.getString(columnIndexOrThrow)));
                                    csz.A0p(uriFromFile);
                                    arrayListA0z.add(uriFromFile);
                                }
                            }
                            cursorA01.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ct0.A00(cursorA01, th);
                                throw th2;
                            }
                        }
                    }
                    qJaA0z = 001.A0z();
                    qJaA0z.add(new C5160Mhz(null, 0Rv.A0C, "", "", null, null, null, null, null, null));
                    ArrayList arrayListA03 = 39B.A02(arrayListA0z);
                    Iterator it2 = arrayListA0z.iterator();
                    while (it2.hasNext()) {
                        arrayListA03.add(new C5160Mhz((Uri) it2.next(), 0Rv.A01, "", "", null, null, null, null, null, null));
                    }
                    qJaA0z.addAll(arrayListA03);
                } else {
                    qJaA0z = Collections.singletonList(new C5160Mhz(null, 0Rv.A0N, "", "", null, null, null, null, null, null));
                }
                EnumC4208MGa enumC4208MGa = c4447MPw.A02;
                String str2 = c4447MPw.A04;
                String str3 = c4447MPw.A06;
                String str4 = c4447MPw.A05;
                int i = c4447MPw.A00;
                MBZ mbz = c4447MPw.A01;
                Integer num = c4447MPw.A03;
                csz.A0k(qJaA0z);
                csz.A0i(mbz);
                c4447MPw = new C4447MPw();
                c4447MPw.A02 = enumC4208MGa;
                c4447MPw.A04 = str2;
                c4447MPw.A06 = str3;
                c4447MPw.A05 = str4;
                c4447MPw.A00 = i;
                c4447MPw.A01 = mbz;
                c4447MPw.A03 = num;
                c4447MPw.A07 = qJaA0z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            arrayListA02.add(c4447MPw);
        }
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj : arrayListA02) {
            C4447MPw c4447MPw2 = (C4447MPw) obj;
            if (c4447MPw2.A03 == 0Rv.A01 && !c4447MPw2.A07.isEmpty()) {
                arrayListA0z2.add(obj);
            }
        }
        ArrayList<C4447MPw> arrayListA0z3 = 001.A0z();
        for (Object obj2 : arrayListA02) {
            C4447MPw c4447MPw3 = (C4447MPw) obj2;
            if (c4447MPw3.A03 == 0Rv.A00 && !c4447MPw3.A07.isEmpty()) {
                arrayListA0z3.add(obj2);
            }
        }
        C4447MPw c4447MPw4 = (C4447MPw) QJb.A0y(arrayListA0z2);
        String str5 = c4447MPw4 != null ? c4447MPw4.A06 : null;
        1nX r8 = 39B.A05();
        ArrayList arrayListA04 = 39B.A02(arrayListA0z3);
        int iA0B = 0;
        for (C4447MPw c4447MPw5 : arrayListA0z3) {
            int i2 = iA0B + 1;
            if (i2 < arrayListA0z3.size() || str5 == null) {
                str = null;
            } else {
                str = str5;
                if (str5.length() == 0) {
                    str = null;
                }
            }
            csz.A0q(c4447MPw5, 1);
            M58 m58 = new M58();
            ((MKX) m58).A00 = iA0B;
            ((MKX) m58).A01 = true;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            m58.A00 = c4447MPw5;
            m58.A01 = str;
            iA0B = AbstractC1600L6t.A0B(m58, arrayListA04, i2);
        }
        r8.addAll(arrayListA04);
        ArrayList arrayListA05 = 39B.A02(arrayListA0z2);
        Iterator it3 = arrayListA0z2.iterator();
        int iA0B2 = iA0B;
        while (it3.hasNext()) {
            List<C5160Mhz> list2 = ((C4447MPw) it3.next()).A07;
            ArrayList arrayListA06 = 39B.A02(list2);
            for (C5160Mhz c5160Mhz : list2) {
                csz.A0o(c5160Mhz);
                M57 m57 = new M57();
                ((MKX) m57).A00 = iA0B2;
                m57.A01 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                m57.A00 = c5160Mhz;
                iA0B2 = AbstractC1600L6t.A0B(m57, arrayListA06, iA0B2 + 1);
            }
            arrayListA05.add(Boolean.valueOf(r8.addAll(arrayListA06)));
        }
        return 4HX.A0v(39B.A07(r8), iA0B);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static final 1HI A02(InspirationViewModel inspirationViewModel, 5Bx r6) throws 0V2 {
        NGT ngt;
        if (r6 instanceof NGT) {
            ngt = (NGT) r6;
            if (ngt.$t == 7) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(inspirationViewModel, r6, 7);
                }
            } else {
                ngt = new NGT(inspirationViewModel, r6, 7);
            }
        } else {
            ngt = new NGT(inspirationViewModel, r6, 7);
        }
        Object obj = ngt.A01;
        1HI r3 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(obj);
            Fuk fuk = inspirationViewModel.A04.A08;
            C6367NCr c6367NCrA00 = C6367NCr.A00(inspirationViewModel, 69);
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

    public static final void A03(InspirationViewModel inspirationViewModel, EnumC4081MBb enumC4081MBb, String str, boolean z) {
        Object value;
        M5F m5f;
        Yoq yoq = inspirationViewModel.A0E;
        do {
            value = yoq.getValue();
            csz.A0o(enumC4081MBb);
            m5f = new M5F();
            m5f.A01 = str;
            m5f.A00 = enumC4081MBb;
            m5f.A02 = z;
        } while (!AbstractC1600L6t.A1a(value, m5f, yoq));
    }

    public static final void A04(InspirationViewModel inspirationViewModel, String str, boolean z, boolean z2) {
        Object value;
        Object value2;
        M5E m5e;
        csz.A0n(str);
        EnumC4081MBb enumC4081MBb = inspirationViewModel.A06;
        if (inspirationViewModel.A0N) {
            List list = inspirationViewModel.A0A;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((19A) it.next()).A0A(str)) {
                        if (enumC4081MBb == EnumC4081MBb.CREATED) {
                            break;
                        }
                        Yoq yoq = inspirationViewModel.A0E;
                        do {
                            value2 = yoq.getValue();
                            m5e = new M5E();
                            m5e.A00 = str;
                        } while (!AbstractC1600L6t.A1a(value2, m5e, yoq));
                        return;
                    }
                }
            }
        }
        if (!z) {
            inspirationViewModel.A08.Arz(new FdG(enumC4081MBb, inspirationViewModel, str, 8, z2));
            return;
        }
        Yoq yoq2 = inspirationViewModel.A0F;
        do {
            value = yoq2.getValue();
        } while (!C5134MhY.A01((C5134MhY) value, value, yoq2, true));
        inspirationViewModel.A09.A00 = new C6553NMb(enumC4081MBb, inspirationViewModel, str, 15);
    }

    public final void A05(Uri uri, AbstractC4270MIt abstractC4270MIt) {
        MBT mbt;
        Object value;
        M5D m5d;
        if (uri == null) {
            if (this.A0M && this.A0P) {
                mbt = MBT.ImageAndVideo;
            } else {
                mbt = this.A0P ? MBT.VideoOnly : MBT.ImageOnly;
            }
            this.A0C.invoke(mbt, abstractC4270MIt);
            return;
        }
        Yoq yoq = this.A0E;
        do {
            value = yoq.getValue();
            String string = uri.toString();
            m5d = new M5D();
            m5d.A00 = string;
        } while (!AbstractC1600L6t.A1a(value, m5d, yoq));
    }

    public final void A06(NRI nri) {
        C6085N1j c6085N1j;
        String str;
        if (nri.equals(N2C.A00)) {
            c6085N1j = (C6085N1j) this.A03;
            AbstractC1600L6t.A1Z(C6085N1j.A00(c6085N1j));
            str = "screen_impression";
        } else {
            if (nri.equals(N2D.A00)) {
                C6085N1j c6085N1j2 = (C6085N1j) this.A03;
                Map mapA00 = C6085N1j.A00(c6085N1j2);
                mapA00.put("content_type", "suggestion_tray");
                AbstractC1600L6t.A1Z(mapA00);
                C6085N1j.A02(c6085N1j2, "scroll_content");
                return;
            }
            if (!(nri instanceof N29)) {
                if (nri instanceof N2A) {
                    N2A n2a = (N2A) nri;
                    this.A03.ECN(n2a.A02, n2a.A03, n2a.A04, n2a.A01, null, n2a.A00);
                    return;
                }
                if (!(nri instanceof N2B)) {
                    throw 18k.A1A();
                }
                N2B n2b = (N2B) nri;
                this.A03.ECO(n2b.A02, n2b.A03, n2b.A04, n2b.A01, null, n2b.A00);
                return;
            }
            NTZ ntz = this.A03;
            String str2 = ((N29) nri).A00;
            c6085N1j = (C6085N1j) ntz;
            csz.A0q(str2, 0);
            Map mapA01 = C6085N1j.A00(c6085N1j);
            mapA01.put("content_type", "suggestion");
            AbstractC1600L6t.A1Z(mapA01);
            mapA01.put("suggestion_section", str2);
            str = "scroll_content";
        }
        C6085N1j.A04(c6085N1j, str, false);
    }
}
