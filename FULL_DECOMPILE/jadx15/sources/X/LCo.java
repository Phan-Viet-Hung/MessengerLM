package X;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCo extends AndroidViewModel {
    public Application A00;
    public InterfaceC6707NSb A01;
    public NRF A02;
    public C5310MmB A03;
    public ImagineEditRepository A04;
    public ImagineEditParams A05;
    public C5081Mge A06;
    public InterfaceC6751NTv A07;
    public java.util.Map A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public fum A0C;
    public Scg A0D;
    public Yoq A0E;
    public Fuk A0F;

    @NeverInline
    public static final boolean A00(LCo lCo) {
        return ((C5104Mh4) lCo.A04.A0B.getValue()).A01.size() > 1;
    }

    public final void A01(NRK nrk) {
        NRK nrk2;
        Object value;
        InterfaceC6751NTv interfaceC6751NTv;
        int i;
        if (nrk instanceof N2H) {
            C5310MmB c5310MmB = this.A03;
            c5310MmB.A08("rendered");
            C5310MmB.A00(c5310MmB).markerEnd(325724260, (short) 2);
            return;
        }
        if (nrk instanceof C6102N2c) {
            interfaceC6751NTv = (InterfaceC6751NTv) this.A0A.invoke();
            i = 28;
        } else {
            if (!(nrk instanceof C6115N2p)) {
                if (nrk instanceof C6101N2b) {
                    return;
                }
                if (nrk instanceof C6123N2x) {
                    C6086N1k.A00((C6086N1k) this.A02, "undo_button_click");
                    this.A04.A09();
                    return;
                }
                if (nrk instanceof C6114N2o) {
                    C6086N1k.A00((C6086N1k) this.A02, "undo_button_click");
                    this.A04.A0A();
                    return;
                }
                if (nrk instanceof C6113N2n) {
                    C6086N1k.A00((C6086N1k) this.A02, "open_context_menu_three_dots");
                    return;
                }
                if (nrk instanceof C6103N2d) {
                    0V3 r1 = this.A03.A05;
                    AbstractC1600L6t.A0Y(r1).markerPoint(325726718, "rendered");
                    AbstractC1600L6t.A0Y(r1).markerEnd(325726718, (short) 2);
                    return;
                }
                if (nrk instanceof N2I) {
                    String str = ((N2I) nrk).A00;
                    C6086N1k.A00((C6086N1k) this.A02, "edit_suggestions_button_clicked");
                    if (this.A05.A03 != ImagineFeature.EDIT_BACKDROP) {
                        A02(str);
                        return;
                    }
                    return;
                }
                if (nrk instanceof N2J) {
                    String str2 = ((N2J) nrk).A00;
                    Yoq yoq = this.A0E;
                    do {
                        value = yoq.getValue();
                    } while (!yoq.AYl(value, C5169Mi8.A01(null, null, (C5169Mi8) value, null, 0SF.A0b(str2, " "), null, 0SF.A0b(str2, " "), 0.0f, 786427, false, false, false, false, false, false)));
                    return;
                }
                if (!(nrk instanceof N2M)) {
                    if (!(nrk instanceof C6106N2g) || (nrk2 = ((C5169Mi8) this.A0F.getValue()).A02) == null) {
                        return;
                    }
                    A01(nrk2);
                    return;
                }
                ImagineEditRepository imagineEditRepository = this.A04;
                N2M n2m = (N2M) nrk;
                String str3 = n2m.A01;
                Bitmap bitmap = n2m.A00;
                csz.A0q(str3, 0);
                csz.A0o(bitmap);
                imagineEditRepository.A03.A00.put(str3, bitmap);
                return;
            }
            interfaceC6751NTv = this.A07;
            i = 29;
        }
        interfaceC6751NTv.Arz(C6558NMg.A02(this, i));
    }

    public final void A02(CharSequence charSequence) {
        csz.A0n(charSequence);
        this.A07.Arz(new C6516NKq(4HW.A12(charSequence), this, 15));
    }

    public void onCleared() {
        java.util.Map map = this.A08;
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            Dhh.A1E(18m.A0f(itA17));
        }
        map.clear();
    }
}
