package X;

import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MAG extends AbstractC3868M1a {
    public final M7U A00;
    public final /* synthetic */ RichResponseCitationInlineEntitySpanHandler A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MAG(RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler, M7U m7u, String str) {
        super(str, richResponseCitationInlineEntitySpanHandler.A0D ? "button" : null);
        csz.A0o(m7u);
        this.A01 = richResponseCitationInlineEntitySpanHandler;
        this.A00 = m7u;
    }
}
