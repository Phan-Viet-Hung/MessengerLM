package X;

import androidx.lifecycle.ViewModelStoreOwner;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: renamed from: X.MeR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract /* synthetic */ class AbstractC4957MeR {
    public static LDQ A00(ViewModelStoreOwner viewModelStoreOwner, InterfaceC7006Nbb interfaceC7006Nbb) {
        csz.A0o(viewModelStoreOwner);
        C5088Mgn c5088MgnBjo = interfaceC7006Nbb.Bjo();
        String strCHb = interfaceC7006Nbb.CHb();
        String strCHc = interfaceC7006Nbb.CHc();
        Integer numBje = interfaceC7006Nbb.Bje();
        return c5088MgnBjo.A01(viewModelStoreOwner, new C4667MYp(null, interfaceC7006Nbb.Bjl(), new MetaAILoggingParams(EnumC4229MHe.MISC, null, null, 18l.A0f(), null, null, null, null, null, null, null, null, null, null), null, numBje, strCHb, strCHc, null), true);
    }

    public static void A01(InterfaceC7006Nbb interfaceC7006Nbb, MCP mcp) {
        csz.A0o(mcp);
        interfaceC7006Nbb.Bjn().A05(mcp, interfaceC7006Nbb.CHb(), interfaceC7006Nbb.CHc(), null);
    }
}
