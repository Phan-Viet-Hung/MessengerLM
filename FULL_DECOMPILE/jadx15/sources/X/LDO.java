package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.presets.ImaginePresetsIntentsArgs;
import com.meta.metaai.imagine.presets.repo.ImaginePresetsIntentsRepository;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDO extends ViewModel {
    public long A00;
    public ImaginePresetsIntentsRepository A01;
    public C5039Mfq A02;
    public MNX A03;
    public String A04;
    public Set A05;
    public 5Jf A06;
    public 4PK A07;
    public Scg A08;
    public Yoq A09;
    public Fuk A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public 5Jf A0E;

    public static final void A00(C4779MbW c4779MbW, LDO ldo) {
        Object value;
        C5242MkQ c5242MkQ;
        ldo.A03 = null;
        Yoq yoq = ldo.A09;
        do {
            value = yoq.getValue();
            c5242MkQ = (C5242MkQ) value;
        } while (!yoq.AYl(value, C5242MkQ.A00(c5242MkQ.A00, c5242MkQ.A02, c5242MkQ.A01, true)));
        C5039Mfq c5039Mfq = ldo.A02;
        String str = c4779MbW.A00;
        boolean zA1Y = ANR.A1Y(c4779MbW.A02);
        NTZ ntz = c5039Mfq.A01;
        String str2 = str != null ? "suggested" : "user_generated";
        C6085N1j c6085N1j = (C6085N1j) ntz;
        java.util.Map mapA00 = C6085N1j.A00(c6085N1j);
        AbstractC1600L6t.A1Z(mapA00);
        if (str != null) {
            mapA00.put("preset_id", str);
            mapA00.put("content_id", str);
        }
        mapA00.put("has_attachment", String.valueOf(zA1Y));
        C6085N1j.A03(c6085N1j, "model_request_sent", str2, false);
        4PK r2 = ldo.A07;
        N4G n4g = new N4G();
        n4g.A00 = c4779MbW;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.G1D(n4g);
    }

    public static final void A01(LDO ldo, boolean z) {
        Object value;
        C5242MkQ c5242MkQ;
        ArrayList arrayListA10;
        5Jf r0 = ldo.A0E;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        5Jf r1 = ldo.A06;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        ldo.A06 = null;
        ldo.A04 = null;
        ldo.A0D = false;
        Yoq yoq = ldo.A09;
        do {
            value = yoq.getValue();
            c5242MkQ = (C5242MkQ) value;
            arrayListA10 = 001.A10(12);
            int i = 0;
            do {
                arrayListA10.add(null);
                i++;
            } while (i < 12);
        } while (!C5242MkQ.A01(c5242MkQ, value, c5242MkQ.A00, EyS.A02(arrayListA10), yoq));
        C5039Mfq c5039Mfq = ldo.A02;
        Integer num = c5039Mfq.A03;
        if (num != null) {
            C5039Mfq.A00(c5039Mfq, "loading", num.intValue(), (short) 4);
        }
        int i2 = c5039Mfq.A00 + 1;
        c5039Mfq.A00 = i2;
        String str = c5039Mfq.A04;
        int iA08 = Dhj.A08(str, i2);
        c5039Mfq.A03 = Integer.valueOf(iA08);
        AbstractC1600L6t.A0Y(c5039Mfq.A05).markerStart(325715839, iA08);
        AbstractC1600L6t.A0Y(c5039Mfq.A05).markerPoint(325715839, iA08, "query_begin");
        ImaginePresetsIntentsArgs imaginePresetsIntentsArgs = c5039Mfq.A02;
        C5039Mfq.A01(c5039Mfq, "entry_point", imaginePresetsIntentsArgs.A02.value, iA08);
        String str2 = imaginePresetsIntentsArgs.A03;
        if (str2 == null) {
            str2 = "";
        }
        C5039Mfq.A01(c5039Mfq, "surface_session_id", str2, iA08);
        C5039Mfq.A01(c5039Mfq, "bottom_sheet_session_id", str, iA08);
        C5039Mfq.A01(c5039Mfq, "intents_version", "4", iA08);
        C5039Mfq.A01(c5039Mfq, "screen", "presets", iA08);
        AbstractC1600L6t.A0Y(c5039Mfq.A05).markerAnnotate(325715839, iA08, 000.A00(80), c5039Mfq.A00);
        ldo.A0E = 1G9.A05(new NHW(ldo, null, 8, z), ViewModelKt.getViewModelScope(ldo));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void onCleared() throws 0Up {
        C5039Mfq c5039Mfq = this.A02;
        Integer num = c5039Mfq.A03;
        if (num != null) {
            C5039Mfq.A00(c5039Mfq, "loading", num.intValue(), (short) 4);
        }
        C6085N1j c6085N1j = (C6085N1j) c5039Mfq.A01;
        InterfaceC6738NTg interfaceC6738NTg = c6085N1j.A02;
        ImagineCanvasParams imagineCanvasParams = c6085N1j.A01;
        interfaceC6738NTg.EBV(EnumC4237MHm.CREATE, AbstractC5295Mlp.A00(imagineCanvasParams.A06), imagineCanvasParams.A0M);
        this.A07.AXm((Throwable) null);
    }
}
