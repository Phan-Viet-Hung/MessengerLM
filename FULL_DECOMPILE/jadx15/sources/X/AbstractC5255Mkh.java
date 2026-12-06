package X;

import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImagineEditParams;
import java.util.Collections;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5255Mkh {
    public static final C6085N1j A00(InterfaceC6707NSb interfaceC6707NSb, ImagineCanvasParams imagineCanvasParams, InterfaceC6738NTg interfaceC6738NTg) {
        C6085N1j c6085N1j = new C6085N1j();
        c6085N1j.A01 = imagineCanvasParams;
        c6085N1j.A02 = interfaceC6738NTg;
        c6085N1j.A00 = 4ac.A00(interfaceC6707NSb);
        c6085N1j.A05 = new 1Vl(Collections.singletonList(18l.A0f()));
        String str = c6085N1j.A01.A0C;
        if (str == null) {
            str = "2";
        }
        c6085N1j.A04 = 4NS.A0D(02y.A01("intents_version", str));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6085N1j;
    }

    public static final C5178MiL A01(InterfaceC6707NSb interfaceC6707NSb, ImagineCreateParams imagineCreateParams, InterfaceC6738NTg interfaceC6738NTg) {
        C5178MiL c5178MiL = new C5178MiL();
        c5178MiL.A01 = imagineCreateParams;
        c5178MiL.A02 = interfaceC6738NTg;
        c5178MiL.A00 = 4ac.A00(interfaceC6707NSb);
        c5178MiL.A04 = new 1Vl(Collections.singletonList(18l.A0f()));
        c5178MiL.A03 = 4NS.A0D(02y.A01("intents_version", "1"));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5178MiL;
    }

    public static final C6086N1k A02(MHN mhn, InterfaceC6707NSb interfaceC6707NSb, ImagineEditParams imagineEditParams) {
        csz.A0n(interfaceC6707NSb);
        csz.A0o(imagineEditParams);
        C6086N1k c6086N1k = new C6086N1k();
        c6086N1k.A02 = imagineEditParams;
        c6086N1k.A01 = mhn;
        c6086N1k.A00 = 4ac.A00(interfaceC6707NSb);
        c6086N1k.A03 = 4NS.A0D(02y.A01("intents_version", "1"));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6086N1k;
    }

    public static final C6087N1l A03(InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0n(interfaceC6707NSb);
        C6087N1l c6087N1l = new C6087N1l();
        c6087N1l.A00 = 4ac.A00(interfaceC6707NSb);
        c6087N1l.A01 = 18l.A0f();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6087N1l;
    }
}
