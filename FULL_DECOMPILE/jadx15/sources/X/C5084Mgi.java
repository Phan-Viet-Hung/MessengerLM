package X;

import android.app.Application;
import android.graphics.RectF;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.unifiedintent.FaceSwapManager$detectFaces$2;
import com.meta.metaai.imagine.unifiedintent.MEmuProfileManager;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mgi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5084Mgi {
    public Application A00;
    public RectF A01;
    public InterfaceC6707NSb A02;
    public InterfaceC6711NSf A03;
    public NRD A04;
    public C5318MmN A05;
    public ImagineEditCanvasRepository A06;
    public EditCanvasMediaParams A07;
    public C5081Mge A08;
    public MEmuProfileManager A09;
    public MOI A0A;
    public String A0B;
    public ConcurrentHashMap A0C;
    public Function0 A0D;
    public Function0 A0E;
    public Function0 A0F;
    public 5zU A0G;
    public 5Jf A0H;
    public 5Jf A0I;
    public Yoq A0J;
    public Yoq A0K;
    public boolean A0L;
    public 5Jf A0M;

    public static final void A00(RectF rectF, C5084Mgi c5084Mgi, String str) {
        C5081Mge c5081Mge;
        Function0 function0;
        String str2;
        Object value;
        Yoq yoq = c5084Mgi.A0K;
        C5344Mmo c5344Mmo = (C5344Mmo) yoq.getValue();
        NRD nrd = c5084Mgi.A04;
        if (nrd != null) {
            String str3 = c5344Mmo.A0D;
            if (str3 == null || str3.length() == 0) {
                c5081Mge = c5084Mgi.A08;
                if (c5081Mge == null) {
                    return;
                }
                function0 = null;
                str2 = "Image not ready. Please try again.";
            } else {
                if (c5344Mmo.A01 > 0 && c5344Mmo.A00 > 0) {
                    do {
                        value = yoq.getValue();
                    } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -402653185, 15, false, false, false, false, false, false, false, false, false, false, true, false)));
                    C5318MmN c5318MmN = c5084Mgi.A05;
                    if (c5318MmN != null) {
                        C5318MmN.A01(c5318MmN);
                        C5318MmN.A04(c5318MmN, "face_swap_generation_start");
                    }
                    5Jf r0 = c5084Mgi.A0H;
                    if (r0 != null) {
                        r0.AUe((CancellationException) null);
                    }
                    5zU r2 = c5084Mgi.A0G;
                    3CK r1 = 1GE.A00;
                    c5084Mgi.A0H = 1G9.A04(7Mr.A01, new NHi(rectF, nrd, c5084Mgi, c5344Mmo, str3, str, null, 4), r2);
                    return;
                }
                c5081Mge = c5084Mgi.A08;
                if (c5081Mge == null) {
                    return;
                }
                function0 = null;
                str2 = "Could not determine image size";
            }
            c5081Mge.A01(new C5108Mh8(str2, function0));
        }
    }

    public static final void A01(C5084Mgi c5084Mgi, boolean z) {
        Object value;
        InterfaceC6711NSf interfaceC6711NSf = c5084Mgi.A03;
        if (interfaceC6711NSf != null) {
            ImagineEditCanvasRepository imagineEditCanvasRepository = c5084Mgi.A06;
            Yoq yoq = c5084Mgi.A0K;
            do {
                value = yoq.getValue();
            } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -67108865, 15, false, false, false, false, false, false, false, false, false, true, false, false)));
            5Jf r0 = c5084Mgi.A0M;
            if (r0 != null) {
                r0.AUe((CancellationException) null);
            }
            5zU r2 = c5084Mgi.A0G;
            3CK r1 = 1GE.A00;
            c5084Mgi.A0M = 1G9.A04(7Mr.A01, new FaceSwapManager$detectFaces$2(interfaceC6711NSf, imagineEditCanvasRepository, c5084Mgi, null, z), r2);
        }
    }

    public final void A02() {
        Object value;
        C5344Mmo c5344Mmo;
        MC5 mc5;
        MC6 mc6;
        boolean z;
        InterfaceC6707NSb interfaceC6707NSb = this.A02;
        boolean zA0l = interfaceC6707NSb != null ? 1Y8.A0l(interfaceC6707NSb, "face_swap_has_seen_nux") : false;
        C5318MmN c5318MmN = this.A05;
        if (!zA0l) {
            if (c5318MmN != null) {
                C5318MmN.A01(c5318MmN);
                C5318MmN.A04(c5318MmN, "face_swap_nux_shown");
            }
            Yoq yoq = this.A0J;
            while (!yoq.AYl(yoq.getValue(), C3973M6r.A00)) {
            }
            return;
        }
        if (c5318MmN != null) {
            c5318MmN.A07("face_swap");
        }
        this.A0E.invoke();
        MOI moi = this.A0A;
        moi.A00 = moi.A01;
        Yoq yoq2 = this.A0K;
        do {
            value = yoq2.getValue();
            c5344Mmo = (C5344Mmo) value;
            mc5 = MC5.FACE_SWAP;
            mc6 = MC6.FACE_SWAP;
            z = this.A0L;
        } while (!yoq2.AYl(value, C5344Mmo.A00(z ? c5344Mmo.A02 : null, null, null, null, mc5, mc6, c5344Mmo, null, null, null, null, null, null, null, null, null, null, z ? c5344Mmo.A0G : QJa.A00, null, 0, 0, -455082021, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
        this.A09.A01();
        if (AbstractC1600L6t.A0n(yoq2).A0G.isEmpty()) {
            A01(this, false);
        }
        this.A0L = false;
    }
}
