package X;

import android.content.Context;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTZ {
    public static final void A00(Context context, InterfaceC6707NSb interfaceC6707NSb, String str, Function0 function0) {
        csz.A0n(context);
        csz.A0o(interfaceC6707NSb);
        if (AbstractC4994Mf3.A00(str)) {
            try {
                if (FoaLinkLauncher.A00.A00(context, interfaceC6707NSb, 0Rv.A0Y, 0Rv.A02, str)) {
                    return;
                }
            } catch (Exception e) {
                0sS.A0I("MsgrCalendarEventLinkLauncher", "Calendar event launch failed; falling back to browser", e);
            }
        }
        function0.invoke();
    }
}
