package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import app.hushmessenger.extension.TonePalette;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.stopgeneration.data.StopGenerationRepository;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5058MgE {
    public static final C5058MgE A00 = new C5058MgE();

    public final void A00(Context context, InterfaceC6707NSb interfaceC6707NSb, NT7 nt7, C6403NEb c6403NEb, N65 n65) {
        ClipboardManager clipboardManager;
        String str;
        18n.A1B(context, n65, interfaceC6707NSb, c6403NEb);
        csz.A0h(nt7);
        Integer num = n65.A00;
        if (num != null) {
            switch (num.intValue()) {
                case 0:
                    nt7.onSuccess(Unit.INSTANCE);
                    Integer num2 = 0Rv.A00;
                    List list = n65.A04;
                    String strA0f = 18l.A0f();
                    String strA0f2 = 18l.A0f();
                    C4416MOr c4416MOr = new C4416MOr();
                    c4416MOr.A01 = strA0f;
                    c4416MOr.A02 = strA0f2;
                    c4416MOr.A00 = num2;
                    c4416MOr.A03 = list;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC4958MeS.A01(context, null, new N51(6), new M9F(interfaceC6707NSb, c4416MOr, null), 18j.A00(1164), false);
                    return;
                case TonePalette.NEUTRAL /* 1 */:
                    5tF r0 = AbstractC1601L6u.A0N(interfaceC6707NSb);
                    StopGenerationRepository stopGenerationRepository = new StopGenerationRepository();
                    stopGenerationRepository.A01 = interfaceC6707NSb;
                    stopGenerationRepository.A00 = r0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    3CK r1 = 1EX.A00();
                    csz.A0a(r1);
                    1G9.A07(new NI9(c6403NEb, n65, stopGenerationRepository, nt7, null, 19), 1F0.A02(r1));
                    return;
                case 3:
                    nt7.onSuccess(Unit.INSTANCE);
                    String str2 = n65.A02;
                    if (str2 != null && !QJX.A19(str2)) {
                        try {
                            if (FoaLinkLauncher.A00.A00(context, interfaceC6707NSb, 0Rv.A0Y, 0Rv.A02, str2)) {
                                return;
                            }
                        } catch (Exception e) {
                            0sS.A0H("FooterCTAActionHandler", 0SF.A0b("Failed to launch CTA URL: ", str2), e);
                        }
                    }
                    0sS.A0F("FooterCTAActionHandler", "Server URL launch failed, falling back to FXCAL Bloks");
                    try {
                        MUH.A00(context, interfaceC6707NSb);
                        return;
                    } catch (Exception e2) {
                        0sS.A0H("FooterCTAActionHandler", "Failed to launch FXCAL settings", e2);
                        return;
                    }
                case 4:
                case 6:
                case 7:
                    String str3 = n65.A02;
                    if (str3 == null || QJX.A19(str3)) {
                        str = "Footer action needs a CTA URL for the host to resolve, and none was sent";
                    } else {
                        java.util.Map map = (java.util.Map) 195.A02(165740);
                        csz.A0a(map);
                        map.get("IMPLEMENTATION");
                        str = "No MetaAIFooterActionUrlHandler bound for this host";
                    }
                    0sS.A0F("FooterCTAActionHandler", str);
                    break;
                case 5:
                    String str4 = n65.A02;
                    if (str4 != null && !QJX.A19(str4)) {
                        Object systemService = context.getSystemService("clipboard");
                        if ((systemService instanceof ClipboardManager) && (clipboardManager = (ClipboardManager) systemService) != null) {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("Instagram link", str4));
                        }
                        if (Build.VERSION.SDK_INT < 33) {
                            Toast.makeText(context, context.getString(2132029352), 1).show();
                        }
                    }
                    break;
            }
        }
        nt7.onSuccess(Unit.INSTANCE);
    }
}
